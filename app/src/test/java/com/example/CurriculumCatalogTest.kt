package com.example

import com.example.data.curriculum.CurriculumCatalog
import com.example.data.curriculum.SeniorLevel
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class CurriculumCatalogTest {

    @Test
    fun catalogHasAll11CompulsorySubjectsWithS1ToS4Coverage() {
        val subjects = CurriculumCatalog.subjects
        assertEquals(11, subjects.size)

        val allTopics = CurriculumCatalog.allTopics
        assertEquals(132, allTopics.size)

        val uniqueTopicIds = allTopics.map { it.id }.toSet()
        assertEquals("Topic IDs must be unique", allTopics.size, uniqueTopicIds.size)

        for (subject in subjects) {
            for (level in SeniorLevel.entries) {
                val topics = CurriculumCatalog.getTopicsForSubject(subject.id, level)
                assertEquals(
                    "Expected 3 topics for ${subject.id} ${level.shortLabel}",
                    3,
                    topics.size
                )
            }
        }
    }

    @Test
    fun everyTopicHasSummariesKeyTermsAndValidQuizzes() {
        val allQuestionIds = mutableSetOf<String>()

        for (topic in CurriculumCatalog.allTopics) {
            assertTrue("Missing title for ${topic.id}", topic.title.isNotBlank())
            assertTrue("Missing competency for ${topic.id}", topic.competency.isNotBlank())
            assertTrue("Missing textbookSource for ${topic.id}", topic.textbookSource.isNotBlank())
            assertTrue("Expected >= 2 summary sections for ${topic.id}", topic.summarySections.size >= 2)
            for (section in topic.summarySections) {
                assertTrue("Missing section heading in ${topic.id}", section.heading.isNotBlank())
                assertTrue("Missing overview in '${section.heading}' of ${topic.id}", section.overview.isNotBlank())
                assertTrue(
                    "Expected >= 3 keyPoints in '${section.heading}' of ${topic.id}",
                    section.keyPoints.size >= 3
                )
                assertTrue("Missing Uganda context in '${section.heading}' of ${topic.id}", section.ugandaContext.isNotBlank())
                assertTrue(
                    "Missing workedExample in '${section.heading}' of ${topic.id}",
                    section.workedExample.isNotBlank()
                )
            }
            assertTrue("Expected >= 3 key terms for ${topic.id}", topic.keyTerms.size >= 3)
            assertEquals("Expected 5 quiz questions for ${topic.id}", 5, topic.quizQuestions.size)

            val questionIds = topic.quizQuestions.map { it.id }.toSet()
            assertEquals("Question IDs must be unique in ${topic.id}", 5, questionIds.size)
            allQuestionIds.addAll(questionIds)

            for (question in topic.quizQuestions) {
                assertTrue("Missing UCE scenario in ${question.id}", question.scenario.isNotBlank())
                assertTrue("Blank question in ${question.id}", question.question.isNotBlank())
                assertEquals("Expected 4 options in ${question.id}", 4, question.options.size)
                assertTrue(
                    "Invalid correctIndex ${question.correctIndex} in ${question.id}",
                    question.correctIndex in question.options.indices
                )
                assertTrue("Blank explanation in ${question.id}", question.explanation.isNotBlank())
            }
        }

        assertEquals("Expected 660 total unique quiz questions", 660, allQuestionIds.size)
    }
}
