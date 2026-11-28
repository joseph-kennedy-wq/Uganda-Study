package com.example.data

import com.example.data.curriculum.CurriculumCatalog
import com.example.data.curriculum.SeniorLevel
import com.example.data.curriculum.StudyTopic
import com.example.data.curriculum.SubjectInfo
import com.example.data.local.QuizAttemptEntity
import com.example.data.local.StudyDao
import com.example.data.local.TopicProgressEntity
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.map

data class TopicWithProgress(
    val topic: StudyTopic,
    val subject: SubjectInfo,
    val isBookmarked: Boolean,
    val isCompleted: Boolean,
    val bestScore: Int,
    val totalQuestions: Int
) {
    val hasQuizAttempt: Boolean get() = totalQuestions > 0
    val bestPercentage: Int
        get() = if (totalQuestions > 0) ((bestScore * 100f) / totalQuestions).toInt() else 0
}

data class SubjectProgressSummary(
    val subject: SubjectInfo,
    val totalTopics: Int,
    val completedTopics: Int,
    val passedQuizzes: Int,
    val averageQuizPercent: Int
) {
    val completionFraction: Float
        get() = if (totalTopics > 0) completedTopics.toFloat() / totalTopics else 0f
}

data class QuizAttemptSummary(
    val attempt: QuizAttemptEntity,
    val topicTitle: String,
    val subject: SubjectInfo
) {
    val percentage: Int
        get() = if (attempt.totalQuestions > 0) ((attempt.score * 100f) / attempt.totalQuestions).toInt() else 0
}

data class OverallProgressSummary(
    val totalTopics: Int,
    val completedTopics: Int,
    val quizzesAttempted: Int,
    val quizzesPassed: Int,
    val averageScorePercent: Int,
    val subjectSummaries: List<SubjectProgressSummary>,
    val recentAttempts: List<QuizAttemptSummary>
) {
    val masteryFraction: Float
        get() = if (totalTopics > 0) completedTopics.toFloat() / totalTopics else 0f
}

class StudyRepository(private val studyDao: StudyDao) {

    val allSubjects: List<SubjectInfo> = CurriculumCatalog.subjects

    fun observeTopicProgressMap(): Flow<Map<String, TopicProgressEntity>> =
        studyDao.observeAllTopicProgress().map { list -> list.associateBy { it.topicId } }

    fun observeSubjectSummaries(seniorFilter: SeniorLevel? = null): Flow<List<SubjectProgressSummary>> =
        observeTopicProgressMap().map { progressMap ->
            CurriculumCatalog.subjects.map { subject ->
                val topics = CurriculumCatalog.getTopicsForSubject(subject.id, seniorFilter)
                val completed = topics.count { progressMap[it.id]?.isCompleted == true }
                val attempted = topics.mapNotNull { topic ->
                    progressMap[topic.id]?.takeIf { it.totalQuestions > 0 }
                }
                val passed = attempted.count { it.bestScore * 2 >= it.totalQuestions }
                val avgPercent = if (attempted.isNotEmpty()) {
                    attempted.map { (it.bestScore * 100) / it.totalQuestions }.average().toInt()
                } else 0
                SubjectProgressSummary(
                    subject = subject,
                    totalTopics = topics.size,
                    completedTopics = completed,
                    passedQuizzes = passed,
                    averageQuizPercent = avgPercent
                )
            }
        }

    fun observeTopicsForSubject(
        subjectId: String,
        seniorLevel: SeniorLevel? = null
    ): Flow<List<TopicWithProgress>> =
        observeTopicProgressMap().map { progressMap ->
            val subject = CurriculumCatalog.getSubjectById(subjectId) ?: return@map emptyList()
            CurriculumCatalog.getTopicsForSubject(subjectId, seniorLevel).map { topic ->
                val progress = progressMap[topic.id]
                TopicWithProgress(
                    topic = topic,
                    subject = subject,
                    isBookmarked = progress?.isBookmarked == true,
                    isCompleted = progress?.isCompleted == true,
                    bestScore = progress?.bestScore ?: 0,
                    totalQuestions = progress?.totalQuestions ?: 0
                )
            }
        }

    fun observeTopicDetail(topicId: String): Flow<TopicWithProgress?> =
        studyDao.observeTopicProgress(topicId).map { progress ->
            val topic = CurriculumCatalog.getTopicById(topicId) ?: return@map null
            val subject = CurriculumCatalog.getSubjectById(topic.subjectId) ?: return@map null
            TopicWithProgress(
                topic = topic,
                subject = subject,
                isBookmarked = progress?.isBookmarked == true,
                isCompleted = progress?.isCompleted == true,
                bestScore = progress?.bestScore ?: 0,
                totalQuestions = progress?.totalQuestions ?: 0
            )
        }

    fun observeBookmarkedTopics(): Flow<List<TopicWithProgress>> =
        observeTopicProgressMap().map { progressMap ->
            CurriculumCatalog.allTopics.mapNotNull { topic ->
                val progress = progressMap[topic.id]
                if (progress?.isBookmarked == true) {
                    val subject = CurriculumCatalog.getSubjectById(topic.subjectId) ?: return@mapNotNull null
                    TopicWithProgress(
                        topic = topic,
                        subject = subject,
                        isBookmarked = true,
                        isCompleted = progress.isCompleted,
                        bestScore = progress.bestScore,
                        totalQuestions = progress.totalQuestions
                    )
                } else null
            }
        }

    fun observeSearchResults(query: String, seniorLevel: SeniorLevel?): Flow<List<TopicWithProgress>> =
        observeTopicProgressMap().map { progressMap ->
            CurriculumCatalog.searchTopics(query, seniorLevel).mapNotNull { topic ->
                val subject = CurriculumCatalog.getSubjectById(topic.subjectId) ?: return@mapNotNull null
                val progress = progressMap[topic.id]
                TopicWithProgress(
                    topic = topic,
                    subject = subject,
                    isBookmarked = progress?.isBookmarked == true,
                    isCompleted = progress?.isCompleted == true,
                    bestScore = progress?.bestScore ?: 0,
                    totalQuestions = progress?.totalQuestions ?: 0
                )
            }
        }

    fun observeOverallProgress(): Flow<OverallProgressSummary> =
        combine(
            observeTopicProgressMap(),
            studyDao.observeAllQuizAttempts()
        ) { progressMap, attempts ->
            val allTopics = CurriculumCatalog.allTopics
            val completedCount = allTopics.count { progressMap[it.id]?.isCompleted == true }
            val attemptedTopics = progressMap.values.filter { it.totalQuestions > 0 }
            val passedCount = attemptedTopics.count { it.bestScore * 2 >= it.totalQuestions }
            val avgScore = if (attemptedTopics.isNotEmpty()) {
                attemptedTopics.map { (it.bestScore * 100) / it.totalQuestions }.average().toInt()
            } else 0

            val subjectSummaries = CurriculumCatalog.subjects.map { subject ->
                val topics = CurriculumCatalog.getTopicsForSubject(subject.id)
                val completed = topics.count { progressMap[it.id]?.isCompleted == true }
                val subAttempted = topics.mapNotNull { progressMap[it.id]?.takeIf { p -> p.totalQuestions > 0 } }
                val subPassed = subAttempted.count { it.bestScore * 2 >= it.totalQuestions }
                val subAvg = if (subAttempted.isNotEmpty()) {
                    subAttempted.map { (it.bestScore * 100) / it.totalQuestions }.average().toInt()
                } else 0
                SubjectProgressSummary(
                    subject = subject,
                    totalTopics = topics.size,
                    completedTopics = completed,
                    passedQuizzes = subPassed,
                    averageQuizPercent = subAvg
                )
            }

            val recent = attempts.take(25).mapNotNull { attempt ->
                val topic = CurriculumCatalog.getTopicById(attempt.topicId) ?: return@mapNotNull null
                val subject = CurriculumCatalog.getSubjectById(attempt.subjectId) ?: return@mapNotNull null
                QuizAttemptSummary(
                    attempt = attempt,
                    topicTitle = topic.title,
                    subject = subject
                )
            }

            OverallProgressSummary(
                totalTopics = allTopics.size,
                completedTopics = completedCount,
                quizzesAttempted = attemptedTopics.size,
                quizzesPassed = passedCount,
                averageScorePercent = avgScore,
                subjectSummaries = subjectSummaries,
                recentAttempts = recent
            )
        }

    suspend fun toggleBookmark(topicId: String) {
        val current = studyDao.getTopicProgressOnce(topicId)
        val updated = (current ?: TopicProgressEntity(topicId = topicId)).copy(
            isBookmarked = !(current?.isBookmarked ?: false)
        )
        studyDao.upsertTopicProgress(updated)
    }

    suspend fun toggleCompleted(topicId: String) {
        val current = studyDao.getTopicProgressOnce(topicId)
        val updated = (current ?: TopicProgressEntity(topicId = topicId)).copy(
            isCompleted = !(current?.isCompleted ?: false)
        )
        studyDao.upsertTopicProgress(updated)
    }

    suspend fun recordQuizResult(topicId: String, score: Int, totalQuestions: Int) {
        val topic = CurriculumCatalog.getTopicById(topicId) ?: return
        val now = System.currentTimeMillis()
        studyDao.insertQuizAttempt(
            QuizAttemptEntity(
                topicId = topicId,
                subjectId = topic.subjectId,
                seniorLevel = topic.seniorLevel.level,
                score = score,
                totalQuestions = totalQuestions,
                timestamp = now
            )
        )
        val current = studyDao.getTopicProgressOnce(topicId)
        val previousBest = current?.bestScore ?: 0
        val passed = score * 2 >= totalQuestions
        val updated = (current ?: TopicProgressEntity(topicId = topicId)).copy(
            isCompleted = (current?.isCompleted == true) || passed,
            bestScore = maxOf(previousBest, score),
            totalQuestions = totalQuestions,
            lastAttemptTimestamp = now
        )
        studyDao.upsertTopicProgress(updated)
    }
}
