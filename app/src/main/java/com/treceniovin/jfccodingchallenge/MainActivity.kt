package com.treceniovin.jfccodingchallenge

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.core.view.WindowCompat
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.compose.foundation.layout.calculateEndPadding
import androidx.compose.foundation.layout.calculateStartPadding
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.unit.dp
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.treceniovin.jfccodingchallenge.domain.repository.JFCRepository
import com.treceniovin.jfccodingchallenge.presentation.business.detail.BusinessDetailScreen
import com.treceniovin.jfccodingchallenge.presentation.business.list.BusinessListScreen
import com.treceniovin.jfccodingchallenge.presentation.category.CategoryScreen
import com.treceniovin.jfccodingchallenge.presentation.navigation.Screen
import com.treceniovin.jfccodingchallenge.presentation.person.detail.PersonDetailScreen
import com.treceniovin.jfccodingchallenge.presentation.person.list.PersonListScreen
import com.treceniovin.jfccodingchallenge.presentation.tag.TagScreen
import com.treceniovin.jfccodingchallenge.presentation.task.detail.TaskDetailScreen
import com.treceniovin.jfccodingchallenge.presentation.task.list.TaskListScreen
import com.treceniovin.jfccodingchallenge.ui.theme.JFCCodingChallengeTheme
import dagger.hilt.android.AndroidEntryPoint
import javax.inject.Inject

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    @Inject
    lateinit var repository: JFCRepository

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        WindowCompat.setDecorFitsSystemWindows(window, false)
        enableEdgeToEdge()
        setContent {
            JFCCodingChallengeTheme {
                val navController = rememberNavController()
                val navBackStackEntry by navController.currentBackStackEntryAsState()
                val currentDestination = navBackStackEntry?.destination

                val showBottomBar = Screen.bottomNavItems.any { it.route == currentDestination?.route }

                LaunchedEffect(Unit) {
                    repository.cleanupData()
                }

                Scaffold(
                    bottomBar = {
                        if (showBottomBar) {
                            NavigationBar(
                                windowInsets = WindowInsets.navigationBars,
                                containerColor = MaterialTheme.colorScheme.surfaceVariant,
                                contentColor = MaterialTheme.colorScheme.onSurfaceVariant
                            ) {
                                Screen.bottomNavItems.forEach { screen ->
                                    val selected = currentDestination?.hierarchy?.any { it.route == screen.route } == true
                                    NavigationBarItem(
                                        icon = { screen.icon?.let { Icon(it, contentDescription = screen.title) } },
                                        label = { screen.title?.let { Text(it) } },
                                        selected = selected,
                                        onClick = {
                                            navController.navigate(screen.route) {
                                                popUpTo(navController.graph.findStartDestination().id) {
                                                    saveState = true
                                                }
                                                launchSingleTop = true
                                                restoreState = true
                                            }
                                        },
                                        colors = NavigationBarItemDefaults.colors(
                                            selectedIconColor = MaterialTheme.colorScheme.primary,
                                            selectedTextColor = MaterialTheme.colorScheme.primary,
                                            indicatorColor = Color.Transparent,
                                            unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
                                            unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant
                                        )
                                    )
                                }
                            }
                        }
                    }
                ) { innerPadding ->
                    NavHost(
                        navController = navController,
                        startDestination = Screen.BusinessList.route,
                        modifier = Modifier.padding(
                            start = innerPadding.calculateStartPadding(LocalLayoutDirection.current),
                            end = innerPadding.calculateEndPadding(LocalLayoutDirection.current),
                            bottom = innerPadding.calculateBottomPadding()
                        )
                    ) {
                        composable(route = Screen.BusinessList.route) {
                            BusinessListScreen(
                                onNavigateToDetail = { businessId ->
                                    navController.navigate(Screen.BusinessDetail.passId(businessId))
                                },
                                onNavigateToPeople = {
                                    navController.navigate(Screen.PersonList.route)
                                },
                                onNavigateToTasks = {
                                    navController.navigate(Screen.TaskList.route)
                                },
                                onNavigateToCategories = {
                                    navController.navigate(Screen.CategoryManage.route)
                                },
                                onNavigateToTags = {
                                    navController.navigate(Screen.TagManage.route)
                                }
                            )
                        }
                        composable(
                            route = Screen.BusinessDetail.route,
                            arguments = listOf(
                                navArgument(name = "businessId") {
                                    type = NavType.LongType
                                    defaultValue = -1L
                                }
                            )
                        ) {
                            BusinessDetailScreen(
                                onPopBackStack = {
                                    navController.popBackStack()
                                },
                                onNavigateToTasks = { businessId ->
                                    navController.navigate(Screen.TaskList.passParams(businessId = businessId))
                                }
                            )
                        }
                        composable(route = Screen.PersonList.route) {
                            PersonListScreen(
                                onNavigateToDetail = { personId ->
                                    navController.navigate(Screen.PersonDetail.passId(personId))
                                },
                                onPopBackStack = {
                                    navController.popBackStack()
                                }
                            )
                        }
                        composable(
                            route = Screen.PersonDetail.route,
                            arguments = listOf(
                                navArgument(name = "personId") {
                                    type = NavType.LongType
                                    defaultValue = -1L
                                }
                            )
                        ) {
                            PersonDetailScreen(
                                onPopBackStack = {
                                    navController.popBackStack()
                                },
                                onNavigateToTasks = { personId ->
                                    navController.navigate(Screen.TaskList.passParams(personId = personId))
                                }
                            )
                        }
                        composable(
                            route = Screen.TaskList.route,
                            arguments = listOf(
                                navArgument(name = "businessId") {
                                    type = NavType.LongType
                                    defaultValue = -1L
                                },
                                navArgument(name = "personId") {
                                    type = NavType.LongType
                                    defaultValue = -1L
                                }
                            )
                        ) { backStackEntry ->
                            val bId = backStackEntry.arguments?.getLong("businessId") ?: -1L
                            val pId = backStackEntry.arguments?.getLong("personId") ?: -1L
                            val title = when {
                                bId != -1L -> "Business Tasks"
                                pId != -1L -> "Person Tasks"
                                else -> "Task"
                            }
                            TaskListScreen(
                                onNavigateToDetail = { taskId ->
                                    navController.navigate(Screen.TaskDetail.passParams(taskId = taskId, businessId = bId, personId = pId))
                                },
                                onPopBackStack = {
                                    navController.popBackStack()
                                },
                                title = title
                            )
                        }
                        composable(
                            route = Screen.TaskDetail.route,
                            arguments = listOf(
                                navArgument(name = "taskId") {
                                    type = NavType.LongType
                                    defaultValue = -1L
                                },
                                navArgument(name = "businessId") {
                                    type = NavType.LongType
                                    defaultValue = -1L
                                },
                                navArgument(name = "personId") {
                                    type = NavType.LongType
                                    defaultValue = -1L
                                }
                            )
                        ) {
                            TaskDetailScreen(
                                onPopBackStack = {
                                    navController.popBackStack()
                                }
                            )
                        }
                        composable(route = Screen.CategoryManage.route) {
                            CategoryScreen(
                                onPopBackStack = { navController.popBackStack() }
                            )
                        }
                        composable(route = Screen.TagManage.route) {
                            TagScreen(
                                onPopBackStack = { navController.popBackStack() }
                            )
                        }
                    }
                }
            }
        }
    }
}
