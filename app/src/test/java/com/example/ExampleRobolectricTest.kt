package com.example

import android.content.Context
import androidx.room.Room
import androidx.test.core.app.ApplicationProvider
import com.example.data.StudyRepository
import com.example.data.curriculum.CurriculumCatalog
import com.example.data.local.StudyDatabase
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36])
class ExampleRobolectricTest {

  @Test
  fun `read string from context`() {
    val context = ApplicationProvider.getApplicationContext<Context>()
    val appName = context.getString(R.string.app_name)
    assertEquals("Uganda Study", appName)
  }

  @Test
  fun `repository persists bookmarks and quiz results`() = runBlocking {
    val context = ApplicationProvider.getApplicationContext<Context>()
    val db = Room.inMemoryDatabaseBuilder(context, StudyDatabase::class.java)
      .allowMainThreadQueries()
      .build()
    try {
      val repo = StudyRepository(db.studyDao())
      val firstTopic = CurriculumCatalog.allTopics.first()

      repo.toggleBookmark(firstTopic.id)
      val bookmarked = repo.observeBookmarkedTopics().first()
      assertEquals(1, bookmarked.size)
      assertEquals(firstTopic.id, bookmarked.first().topic.id)

      repo.recordQuizResult(firstTopic.id, score = 4, totalQuestions = 5)
      val detail = repo.observeTopicDetail(firstTopic.id).first()!!
      assertTrue(detail.isCompleted)
      assertEquals(4, detail.bestScore)
      assertEquals(80, detail.bestPercentage)
    } finally {
      db.close()
    }
  }
}
