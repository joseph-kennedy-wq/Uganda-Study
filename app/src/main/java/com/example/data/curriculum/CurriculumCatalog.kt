package com.example.data.curriculum

object CurriculumCatalog {

    val subjects: List<SubjectInfo> = listOf(
        SubjectInfo(
            id = "english",
            name = "English Language",
            shortName = "English",
            compulsoryStatus = "Compulsory S1–S4",
            description = "Reading comprehension, grammar mastery, oral & written communication, summary, and UCE functional writing.",
            category = SubjectCategory.LANGUAGES,
            iconType = SubjectIconType.ENGLISH
        ),
        SubjectInfo(
            id = "math",
            name = "Mathematics",
            shortName = "Math",
            compulsoryStatus = "Compulsory S1–S4",
            description = "Numbers, algebra, geometry, trigonometry, vectors, matrices, statistics, probability, and linear programming.",
            category = SubjectCategory.SCIENCES,
            iconType = SubjectIconType.MATH
        ),
        SubjectInfo(
            id = "physics",
            name = "Physics",
            shortName = "Physics",
            compulsoryStatus = "Compulsory S1–S4",
            description = "Measurements, mechanics, heat, optics, waves, electricity, electromagnetism, and modern atomic physics.",
            category = SubjectCategory.SCIENCES,
            iconType = SubjectIconType.PHYSICS
        ),
        SubjectInfo(
            id = "chemistry",
            name = "Chemistry",
            shortName = "Chemistry",
            compulsoryStatus = "Compulsory S1–S4",
            description = "Matter, air & water, atomic structure, acids & salts, mole stoichiometry, electrolysis, organic chemistry, and qualitative analysis.",
            category = SubjectCategory.SCIENCES,
            iconType = SubjectIconType.CHEMISTRY
        ),
        SubjectInfo(
            id = "biology",
            subjectIdSafeName(),
            shortName = "Biology",
            compulsoryStatus = "Compulsory S1–S4",
            description = "Cells, classification, nutrition, transport, respiration, coordination, ecology, genetics, evolution, and immunity.",
            category = SubjectCategory.SCIENCES,
            iconType = SubjectIconType.BIOLOGY
        ),
        SubjectInfo(
            id = "history",
            name = "History & Political Education",
            shortName = "History",
            compulsoryStatus = "Compulsory S1–S4",
            description = "East African origins, kingdoms, colonialism, nationalism, Uganda's constitution, governance, EAC/AU, and peacebuilding.",
            category = SubjectCategory.HUMANITIES,
            iconType = SubjectIconType.HISTORY
        ),
        SubjectInfo(
            id = "geography",
            name = "Geography",
            shortName = "Geography",
            compulsoryStatus = "Compulsory S1–S4",
            description = "Map & photo reading, Uganda's relief & drainage, agriculture, population, regional comparative geography, and climate resilience.",
            category = SubjectCategory.HUMANITIES,
            iconType = SubjectIconType.GEOGRAPHY
        ),
        SubjectInfo(
            id = "kiswahili",
            name = "Kiswahili",
            shortName = "Kiswahili",
            compulsoryStatus = "Compulsory S1–S2 • EAC Core",
            description = "Maamkizi, ngeli za nomino, nyakati, ukanusho, insha, fasihi simulizi, ufahamu, and East African communication.",
            category = SubjectCategory.LANGUAGES,
            iconType = SubjectIconType.KISWAHILI
        ),
        SubjectInfo(
            id = "religion",
            name = "Religious Education (CRE / IRE)",
            shortName = "CRE / IRE",
            compulsoryStatus = "Compulsory S1–S2 • Core",
            description = "Worship, environmental stewardship, Uganda Martyrs, family & marriage ethics, justice, interfaith dialogue, and bioethics.",
            category = SubjectCategory.CORE_APPLIED,
            iconType = SubjectIconType.RELIGION
        ),
        SubjectInfo(
            id = "entrepreneurship",
            name = "Entrepreneurship Education",
            shortName = "Enterprise",
            compulsoryStatus = "Compulsory S1–S2 • Core",
            description = "Idea generation, business registration, 4Ps marketing, business plans, financial statements, URA taxation, and social enterprise.",
            category = SubjectCategory.CORE_APPLIED,
            iconType = SubjectIconType.ENTREPRENEURSHIP
        ),
        SubjectInfo(
            id = "pe",
            name = "Physical Education",
            shortName = "P.E.",
            compulsoryStatus = "Compulsory S1–S4",
            description = "Fitness principles, athletics, team & racquet sports, exercise physiology, sports nutrition, biomechanics, and first aid.",
            category = SubjectCategory.CORE_APPLIED,
            iconType = SubjectIconType.PE
        )
    )

    private fun subjectIdSafeName(): String = "Biology"

    val allTopics: List<StudyTopic> by lazy {
        EnglishData.topics +
            MathematicsData.topics +
            PhysicsData.topics +
            ChemistryData.topics +
            BiologyData.topics +
            HistoryData.topics +
            GeographyData.topics +
            KiswahiliData.topics +
            ReligionData.topics +
            EntrepreneurshipData.topics +
            PhysicalEducationData.topics
    }

    private val subjectMap: Map<String, SubjectInfo> by lazy {
        subjects.associateBy { it.id }
    }

    private val topicMap: Map<String, StudyTopic> by lazy {
        allTopics.associateBy { it.id }
    }

    fun getSubjectById(subjectId: String): SubjectInfo? = subjectMap[subjectId]

    fun getTopicById(topicId: String): StudyTopic? = topicMap[topicId]

    fun getTopicsForSubject(subjectId: String, seniorLevel: SeniorLevel? = null): List<StudyTopic> =
        allTopics.filter { topic ->
            topic.subjectId == subjectId && (seniorLevel == null || topic.seniorLevel == seniorLevel)
        }.sortedWith(compareBy({ it.seniorLevel.level }, { it.term }))

    fun searchTopics(query: String, seniorLevel: SeniorLevel? = null): List<StudyTopic> {
        val trimmed = query.trim().lowercase()
        return allTopics.filter { topic ->
            val matchesSenior = seniorLevel == null || topic.seniorLevel == seniorLevel
            if (!matchesSenior) return@filter false
            if (trimmed.isEmpty()) return@filter true
            val subjectName = subjectMap[topic.subjectId]?.name?.lowercase().orEmpty()
            topic.title.lowercase().contains(trimmed) ||
                subjectName.contains(trimmed) ||
                topic.competency.lowercase().contains(trimmed) ||
                topic.textbookSource.lowercase().contains(trimmed) ||
                topic.keyTerms.any { it.term.lowercase().contains(trimmed) } ||
                topic.summarySections.any {
                    it.heading.lowercase().contains(trimmed) ||
                        it.overview.lowercase().contains(trimmed) ||
                        it.workedExample.lowercase().contains(trimmed) ||
                        it.ugandaContext.lowercase().contains(trimmed)
                }
        }
    }
}
