package com.example.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.data.OverallProgressSummary
import com.example.data.StudyRepository
import com.example.data.SubjectProgressSummary
import com.example.data.TopicWithProgress
import com.example.data.curriculum.CurriculumCatalog
import com.example.data.curriculum.QuizQuestion
import com.example.data.curriculum.SeniorLevel
import com.example.data.curriculum.StudyTopic
import com.example.data.curriculum.SubjectCategory
import com.example.data.curriculum.SubjectInfo
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class HomeUiState(
    val searchQuery: String = "",
    val selectedSeniorFilter: SeniorLevel? = null,
    val selectedCategoryFilter: SubjectCategory? = null,
    val subjectSummaries: List<SubjectProgressSummary> = emptyList(),
    val searchResults: List<TopicWithProgress> = emptyList(),
    val overallProgress: OverallProgressSummary = OverallProgressSummary(
        totalTopics = CurriculumCatalog.allTopics.size,
        completedTopics = 0,
        quizzesAttempted = 0,
        quizzesPassed = 0,
        averageScorePercent = 0,
        subjectSummaries = emptyList(),
        recentAttempts = emptyList()
    )
) {
    val isSearchActive: Boolean get() = searchQuery.isNotBlank()
    val filteredSubjectSummaries: List<SubjectProgressSummary>
        get() = if (selectedCategoryFilter == null) {
            subjectSummaries
        } else {
            subjectSummaries.filter { it.subject.category == selectedCategoryFilter }
        }
}

data class QuizAnswerRecord(
    val question: QuizQuestion,
    val selectedIndex: Int,
    val isCorrect: Boolean
)

data class QuizSessionState(
    val topic: StudyTopic? = null,
    val subject: SubjectInfo? = null,
    val currentQuestionIndex: Int = 0,
    val selectedOptionIndex: Int? = null,
    val isAnswerChecked: Boolean = false,
    val score: Int = 0,
    val isFinished: Boolean = false,
    val answers: List<QuizAnswerRecord> = emptyList()
) {
    val totalQuestions: Int get() = topic?.quizQuestions?.size ?: 0
    val currentQuestion: QuizQuestion?
        get() = topic?.quizQuestions?.getOrNull(currentQuestionIndex)
    val percentage: Int
        get() = if (totalQuestions > 0) ((score * 100f) / totalQuestions).toInt() else 0
    val passed: Boolean
        get() = totalQuestions > 0 && score * 2 >= totalQuestions
}

@OptIn(ExperimentalCoroutinesApi::class)
class StudyViewModel(
    private val repository: StudyRepository
) : ViewModel() {

    private val searchQuery = MutableStateFlow("")
    private val selectedSeniorFilter = MutableStateFlow<SeniorLevel?>(null)
    private val selectedCategoryFilter = MutableStateFlow<SubjectCategory?>(null)

    private val subjectSummariesFlow: Flow<List<SubjectProgressSummary>> =
        selectedSeniorFilter.flatMapLatest { senior ->
            repository.observeSubjectSummaries(senior)
        }

    private val searchResultsFlow: Flow<List<TopicWithProgress>> =
        combine(searchQuery, selectedSeniorFilter) { query, senior ->
            query to senior
        }.flatMapLatest { (query, senior) ->
            if (query.isBlank()) {
                MutableStateFlow(emptyList())
            } else {
                repository.observeSearchResults(query, senior)
            }
        }

    val homeUiState: StateFlow<HomeUiState> = combine(
        searchQuery,
        selectedSeniorFilter,
        selectedCategoryFilter,
        subjectSummariesFlow,
        searchResultsFlow,
        repository.observeOverallProgress()
    ) { values ->
        val query = values[0] as String
        val senior = values[1] as SeniorLevel?
        val category = values[2] as SubjectCategory?
        @Suppress("UNCHECKED_CAST")
        val summaries = values[3] as List<SubjectProgressSummary>
        @Suppress("UNCHECKED_CAST")
        val results = values[4] as List<TopicWithProgress>
        val overall = values[5] as OverallProgressSummary
        HomeUiState(
            searchQuery = query,
            selectedSeniorFilter = senior,
            selectedCategoryFilter = category,
            subjectSummaries = summaries,
            searchResults = results,
            overallProgress = overall
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = HomeUiState()
    )

    val bookmarkedTopics: StateFlow<List<TopicWithProgress>> =
        repository.observeBookmarkedTopics().stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = emptyList()
        )

    val overallProgress: StateFlow<OverallProgressSummary> =
        repository.observeOverallProgress().stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = HomeUiState().overallProgress
        )

    private val _quizState = MutableStateFlow(QuizSessionState())
    val quizState: StateFlow<QuizSessionState> = _quizState.asStateFlow()

    fun updateSearchQuery(query: String) {
        searchQuery.value = query
    }

    fun setSeniorFilter(level: SeniorLevel?) {
        selectedSeniorFilter.value = level
    }

    fun setCategoryFilter(category: SubjectCategory?) {
        selectedCategoryFilter.value = category
    }

    fun topicsForSubject(subjectId: String, seniorLevel: SeniorLevel?): Flow<List<TopicWithProgress>> =
        repository.observeTopicsForSubject(subjectId, seniorLevel)

    fun topicDetail(topicId: String): Flow<TopicWithProgress?> =
        repository.observeTopicDetail(topicId)

    fun toggleBookmark(topicId: String) {
        viewModelScope.launch {
            repository.toggleBookmark(topicId)
        }
    }

    fun toggleCompleted(topicId: String) {
        viewModelScope.launch {
            repository.toggleCompleted(topicId)
        }
    }

    fun startQuiz(topicId: String) {
        val topic = CurriculumCatalog.getTopicById(topicId) ?: return
        val subject = CurriculumCatalog.getSubjectById(topic.subjectId)
        _quizState.value = QuizSessionState(
            topic = topic,
            subject = subject,
            currentQuestionIndex = 0,
            selectedOptionIndex = null,
            isAnswerChecked = false,
            score = 0,
            isFinished = false,
            answers = emptyList()
        )
    }

    fun selectQuizOption(index: Int) {
        _quizState.update { state ->
            if (state.isAnswerChecked || state.isFinished) state
            else state.copy(selectedOptionIndex = index)
        }
    }

    fun submitCurrentAnswer() {
        val current = _quizState.value
        val question = current.currentQuestion ?: return
        val selected = current.selectedOptionIndex ?: return
        if (current.isAnswerChecked) return

        val isCorrect = selected == question.correctIndex
        val updatedScore = if (isCorrect) current.score + 1 else current.score
        val updatedAnswers = current.answers + QuizAnswerRecord(
            question = question,
            selectedIndex = selected,
            isCorrect = isCorrect
        )

        _quizState.value = current.copy(
            isAnswerChecked = true,
            score = updatedScore,
            answers = updatedAnswers
        )
    }

    fun nextQuizQuestion() {
        val current = _quizState.value
        val topic = current.topic ?: return
        val nextIndex = current.currentQuestionIndex + 1
        if (nextIndex < topic.quizQuestions.size) {
            _quizState.value = current.copy(
                currentQuestionIndex = nextIndex,
                selectedOptionIndex = null,
                isAnswerChecked = false
            )
        } else {
            _quizState.value = current.copy(isFinished = true)
            viewModelScope.launch {
                repository.recordQuizResult(
                    topicId = topic.id,
                    score = current.score,
                    totalQuestions = topic.quizQuestions.size
                )
            }
        }
    }

    fun retakeQuiz() {
        val topicId = _quizState.value.topic?.id ?: return
        startQuiz(topicId)
    }

    class Factory(private val repository: StudyRepository) : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            if (modelClass.isAssignableFrom(StudyViewModel::class.java)) {
                return StudyViewModel(repository) as T
            }
            throw IllegalArgumentException("Unknown ViewModel class: ${modelClass.name}")
        }
    }
}
