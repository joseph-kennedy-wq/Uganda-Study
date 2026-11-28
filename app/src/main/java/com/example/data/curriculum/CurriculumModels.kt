package com.example.data.curriculum

import androidx.compose.ui.graphics.Color
import com.example.ui.theme.SubjectBiologyColor
import com.example.ui.theme.SubjectChemistryColor
import com.example.ui.theme.SubjectEnglishColor
import com.example.ui.theme.SubjectEntrepreneurshipColor
import com.example.ui.theme.SubjectGeographyColor
import com.example.ui.theme.SubjectHistoryColor
import com.example.ui.theme.SubjectKiswahiliColor
import com.example.ui.theme.SubjectMathColor
import com.example.ui.theme.SubjectPeColor
import com.example.ui.theme.SubjectPhysicsColor
import com.example.ui.theme.SubjectReligionColor

enum class SeniorLevel(val level: Int, val label: String, val shortLabel: String) {
    S1(1, "Senior 1", "S1"),
    S2(2, "Senior 2", "S2"),
    S3(3, "Senior 3", "S3"),
    S4(4, "Senior 4", "S4");

    companion object {
        fun fromInt(value: Int): SeniorLevel = entries.firstOrNull { it.level == value } ?: S1
    }
}

enum class SubjectCategory(val label: String) {
    LANGUAGES("Languages"),
    SCIENCES("Sciences & Math"),
    HUMANITIES("Humanities"),
    CORE_APPLIED("Values & Enterprise")
}

enum class SubjectIconType {
    ENGLISH,
    MATH,
    PHYSICS,
    CHEMISTRY,
    BIOLOGY,
    HISTORY,
    GEOGRAPHY,
    KISWAHILI,
    RELIGION,
    ENTREPRENEURSHIP,
    PE
}

data class SubjectInfo(
    val id: String,
    val name: String,
    val shortName: String,
    val compulsoryStatus: String,
    val description: String,
    val category: SubjectCategory,
    val iconType: SubjectIconType
) {
    val accentColor: Color
        get() = when (iconType) {
            SubjectIconType.ENGLISH -> SubjectEnglishColor
            SubjectIconType.MATH -> SubjectMathColor
            SubjectIconType.PHYSICS -> SubjectPhysicsColor
            SubjectIconType.CHEMISTRY -> SubjectChemistryColor
            SubjectIconType.BIOLOGY -> SubjectBiologyColor
            SubjectIconType.HISTORY -> SubjectHistoryColor
            SubjectIconType.GEOGRAPHY -> SubjectGeographyColor
            SubjectIconType.KISWAHILI -> SubjectKiswahiliColor
            SubjectIconType.RELIGION -> SubjectReligionColor
            SubjectIconType.ENTREPRENEURSHIP -> SubjectEntrepreneurshipColor
            SubjectIconType.PE -> SubjectPeColor
        }
}

data class SummarySection(
    val heading: String,
    val overview: String,
    val keyPoints: List<String>,
    val ugandaContext: String,
    val workedExample: String = ""
)

data class KeyTerm(
    val term: String,
    val definition: String
)

data class QuizQuestion(
    val id: String,
    val question: String,
    val options: List<String>,
    val correctIndex: Int,
    val explanation: String,
    val scenario: String = ""
)

data class StudyTopic(
    val id: String,
    val subjectId: String,
    val seniorLevel: SeniorLevel,
    val term: Int,
    val title: String,
    val competency: String,
    val summarySections: List<SummarySection>,
    val keyTerms: List<KeyTerm>,
    val quizQuestions: List<QuizQuestion>,
    val textbookSource: String = ""
)
