package com.example

import android.os.Bundle
import android.view.ViewGroup
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.Insights
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument

import com.google.android.gms.ads.AdRequest
import com.google.android.gms.ads.AdSize
import com.google.android.gms.ads.AdView
import com.google.android.gms.ads.MobileAds

import com.example.data.StudyRepository
import com.example.data.curriculum.CurriculumCatalog
import com.example.data.local.StudyDatabase
import com.example.ui.StudyViewModel
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.ProgressScreen
import com.example.ui.screens.QuizScreen
import com.example.ui.screens.SavedTopicsScreen
import com.example.ui.screens.SubjectDetailScreen
import com.example.ui.screens.TopicDetailScreen
import com.example.ui.theme.UgandaStudyTheme

private object StudyRoutes {
    const val HOME = "home"
    const val SAVED = "saved"
    const val PROGRESS = "progress"
    const val SUBJECT = "subject/{subjectId}"
    const val TOPIC = "topic/{topicId}"
    const val QUIZ = "quiz/{topicId}"

    fun subject(subjectId: String) = "subject/$subjectId"
    fun topic(topicId: String) = "topic/$topicId"
    fun quiz(topicId: String) = "quiz/$topicId"
}

private data class TopLevelDestination(
    val route: String,
    val labelRes: Int,
    val icon: ImageVector,
    val testTag: String
)

private val topLevelDestinations = listOf(
    TopLevelDestination(
        StudyRoutes.HOME,
        R.string.nav_subjects,
        Icons.Filled.MenuBook,
        "nav_subjects"
    ),
    TopLevelDestination(
        StudyRoutes.SAVED,
        R.string.nav_bookmarks,
        Icons.Filled.Bookmark,
        "nav_saved"
    ),
    TopLevelDestination(
        StudyRoutes.PROGRESS,
        R.string.nav_progress,
        Icons.Filled.Insights,
        "nav_progress"
    )
)

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        MobileAds.initialize(this)

        enableEdgeToEdge()

        val database = StudyDatabase.getInstance(applicationContext)
        val repository = StudyRepository(database.studyDao())
        val factory = StudyViewModel.Factory(repository)

        setContent {
            UgandaStudyTheme {
                val viewModel: StudyViewModel = viewModel(
                    factory = factory
                )

                UgandaStudyApp(viewModel = viewModel)
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun UgandaStudyApp(viewModel: StudyViewModel) {

    val navController = rememberNavController()

    val navBackStackEntry by
        navController.currentBackStackEntryAsState()

    val currentRoute = navBackStackEntry?.destination?.route

    val homeUiState by
        viewModel.homeUiState.collectAsStateWithLifecycle()

    val bookmarkedTopics by
        viewModel.bookmarkedTopics.collectAsStateWithLifecycle()

    val overallProgress by
        viewModel.overallProgress.collectAsStateWithLifecycle()

    val quizState by
        viewModel.quizState.collectAsStateWithLifecycle()

    val isTopLevel = currentRoute in setOf(
        StudyRoutes.HOME,
        StudyRoutes.SAVED,
        StudyRoutes.PROGRESS
    )

    fun navigateTopLevel(route: String) {
        navController.navigate(route) {
            popUpTo(navController.graph.findStartDestination().id) {
                saveState = true
            }

            launchSingleTop = true
            restoreState = true
        }
    }

    BoxWithConstraints(
        modifier = Modifier.fillMaxSize()
    ) {

        val useNavRail = maxWidth >= 600.dp

        Row(
            modifier = Modifier.fillMaxSize()
        ) {

            if (isTopLevel && useNavRail) {

                NavigationRail(
                    modifier = Modifier.fillMaxHeight(),
                    containerColor =
                        MaterialTheme.colorScheme.surfaceContainerLow
                ) {

                    topLevelDestinations.forEach { dest ->

                        val label = stringResource(dest.labelRes)

                        NavigationRailItem(
                            selected = currentRoute == dest.route,
                            onClick = {
                                navigateTopLevel(dest.route)
                            },
                            icon = {
                                Icon(
                                    imageVector = dest.icon,
                                    contentDescription = label
                                )
                            },
                            label = {
                                Text(label)
                            },
                            modifier = Modifier.testTag(dest.testTag)
                        )
                    }
                }
            }

            Scaffold(

                modifier = Modifier.fillMaxSize(),

                contentWindowInsets = WindowInsets.safeDrawing,

                topBar = {

                    if (isTopLevel) {

                        CenterAlignedTopAppBar(

                            title = {
                                Text(
                                    text = stringResource(R.string.app_name),
                                    style = MaterialTheme.typography.titleLarge
                                )
                            },

                            colors =
                                TopAppBarDefaults.centerAlignedTopAppBarColors(
                                    containerColor =
                                        MaterialTheme.colorScheme.background
                                )
                        )
                    }
                },

                bottomBar = {

                    Column {

                        // GOOGLE ADMOB BANNER
                        AdMobBanner()

                        // EXISTING NAVIGATION BAR
                        if (isTopLevel && !useNavRail) {

                            NavigationBar(
                                containerColor =
                                    MaterialTheme.colorScheme.surfaceContainerLow
                            ) {

                                topLevelDestinations.forEach { dest ->

                                    val label =
                                        stringResource(dest.labelRes)

                                    NavigationBarItem(

                                        selected =
                                            currentRoute == dest.route,

                                        onClick = {
                                            navigateTopLevel(dest.route)
                                        },

                                        icon = {
                                            Icon(
                                                imageVector = dest.icon,
                                                contentDescription = label
                                            )
                                        },

                                        label = {
                                            Text(label)
                                        },

                                        modifier =
                                            Modifier.testTag(dest.testTag)
                                    )
                                }
                            }
                        }
                    }
                }

            ) { innerPadding ->

                NavHost(

                    navController = navController,

                    startDestination = StudyRoutes.HOME,

                    modifier = Modifier
                        .fillMaxSize()
                        .padding(innerPadding)

                ) {

                    composable(StudyRoutes.HOME) {

                        HomeScreen(
                            uiState = homeUiState,

                            onSearchQueryChange =
                                viewModel::updateSearchQuery,

                            onSelectSeniorFilter =
                                viewModel::setSeniorFilter,

                            onSelectCategoryFilter =
                                viewModel::setCategoryFilter,

                            onOpenSubject = { subjectId ->
                                navController.navigate(
                                    StudyRoutes.subject(subjectId)
                                )
                            },

                            onOpenTopic = { topicId ->
                                navController.navigate(
                                    StudyRoutes.topic(topicId)
                                )
                            },

                            onToggleBookmark =
                                viewModel::toggleBookmark
                        )
                    }

                    composable(StudyRoutes.SAVED) {

                        SavedTopicsScreen(
                            bookmarkedTopics = bookmarkedTopics,

                            onOpenTopic = { topicId ->
                                navController.navigate(
                                    StudyRoutes.topic(topicId)
                                )
                            },

                            onToggleBookmark =
                                viewModel::toggleBookmark
                        )
                    }

                    composable(StudyRoutes.PROGRESS) {

                        ProgressScreen(
                            progress = overallProgress,

                            onOpenSubject = { subjectId ->
                                navController.navigate(
                                    StudyRoutes.subject(subjectId)
                                )
                            },

                            onOpenTopic = { topicId ->
                                navController.navigate(
                                    StudyRoutes.topic(topicId)
                                )
                            }
                        )
                    }

                    composable(
                        route = StudyRoutes.SUBJECT,
                        arguments = listOf(
                            navArgument("subjectId") {
                                type = NavType.StringType
                            }
                        )
                    ) { backStackEntry ->

                        val subjectId =
                            backStackEntry.arguments
                                ?.getString("subjectId")
                                ?: return@composable

                        val subject =
                            CurriculumCatalog.getSubjectById(subjectId)
                                ?: return@composable

                        val topics by
                            viewModel.topicsForSubject(subjectId, null)
                                .collectAsStateWithLifecycle(
                                    initialValue = emptyList()
                                )

                        SubjectDetailScreen(
                            subject = subject,

                            allSubjectTopics = topics,

                            initialSeniorLevel =
                                homeUiState.selectedSeniorFilter,

                            onBack = {
                                navController.popBackStack()
                            },

                            onOpenTopic = { topicId ->
                                navController.navigate(
                                    StudyRoutes.topic(topicId)
                                )
                            },

                            onToggleBookmark =
                                viewModel::toggleBookmark
                        )
                    }

                    composable(
                        route = StudyRoutes.TOPIC,
                        arguments = listOf(
                            navArgument("topicId") {
                                type = NavType.StringType
                            }
                        )
                    ) { backStackEntry ->

                        val topicId =
                            backStackEntry.arguments
                                ?.getString("topicId")
                                ?: return@composable

                        val topicWithProgress by
                            viewModel.topicDetail(topicId)
                                .collectAsStateWithLifecycle(
                                    initialValue = null
                                )

                        topicWithProgress?.let { item ->

                            TopicDetailScreen(

                                topicWithProgress = item,

                                onBack = {
                                    navController.popBackStack()
                                },

                                onToggleBookmark = {
                                    viewModel.toggleBookmark(topicId)
                                },

                                onToggleCompleted = {
                                    viewModel.toggleCompleted(topicId)
                                },

                                onStartQuiz = {
                                    viewModel.startQuiz(topicId)

                                    navController.navigate(
                                        StudyRoutes.quiz(topicId)
                                    )
                                }
                            )
                        }
                    }

                    composable(
                        route = StudyRoutes.QUIZ,
                        arguments = listOf(
                            navArgument("topicId") {
                                type = NavType.StringType
                            }
                        )
                    ) { backStackEntry ->

                        val topicId =
                            backStackEntry.arguments
                                ?.getString("topicId")
                                ?: return@composable

                        LaunchedEffect(topicId) {

                            if (quizState.topic?.id != topicId) {
                                viewModel.startQuiz(topicId)
                            }
                        }

                        QuizScreen(

                            quizState = quizState,

                            onSelectOption =
                                viewModel::selectQuizOption,

                            onCheckAnswer =
                                viewModel::submitCurrentAnswer,

                            onNextQuestion =
                                viewModel::nextQuizQuestion,

                            onRetakeQuiz =
                                viewModel::retakeQuiz,

                            onBackToTopic = {
                                navController.popBackStack()
                            }
                        )
                    }
                }
            }
        }
    }
}

// GOOGLE ADMOB BANNER COMPONENT

@Composable
fun AdMobBanner() {

    AndroidView(

        modifier = Modifier.fillMaxWidth(),

        factory = { context ->

            AdView(context).apply {

                setAdSize(AdSize.BANNER)

                // GOOGLE OFFICIAL TEST BANNER ID
                adUnitId =
                    "ca-app-pub-3940256099942544/9214589741"

                layoutParams = ViewGroup.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT,
                    ViewGroup.LayoutParams.WRAP_CONTENT
                )

                loadAd(
                    AdRequest.Builder().build()
                )
            }
        }
    )
}
