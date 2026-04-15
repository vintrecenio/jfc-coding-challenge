package com.treceniovin.jfccodingchallenge.presentation.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Assignment
import androidx.compose.material.icons.filled.Business
import androidx.compose.material.icons.filled.Category
import androidx.compose.material.icons.filled.LocalOffer
import androidx.compose.material.icons.filled.People
import androidx.compose.ui.graphics.vector.ImageVector

sealed class Screen(val route: String, val title: String? = null, val icon: ImageVector? = null) {
    object BusinessList : Screen("business_list", "Businesses", Icons.Default.Business)
    object BusinessDetail : Screen("business_detail?businessId={businessId}") {
        fun passId(id: Long = -1L): String {
            return "business_detail?businessId=$id"
        }
    }
    object PersonList : Screen("person_list", "People", Icons.Default.People)
    object PersonDetail : Screen("person_detail?personId={personId}") {
        fun passId(id: Long = -1L): String {
            return "person_detail?personId=$id"
        }
    }
    object TaskList : Screen("task_list?businessId={businessId}&personId={personId}", "Tasks", Icons.AutoMirrored.Filled.Assignment) {
        fun passParams(businessId: Long = -1L, personId: Long = -1L): String {
            return "task_list?businessId=$businessId&personId=$personId"
        }
    }
    object TaskDetail : Screen("task_detail?taskId={taskId}&businessId={businessId}&personId={personId}") {
        fun passParams(taskId: Long = -1L, businessId: Long = -1L, personId: Long = -1L): String {
            return "task_detail?taskId=$taskId&businessId=$businessId&personId=$personId"
        }
    }
    object CategoryManage : Screen("category_manage", "Categories", Icons.Default.Category)
    object TagManage : Screen("tag_manage", "Tags", Icons.Default.LocalOffer)

    companion object {
        val bottomNavItems = listOf(
            BusinessList,
            PersonList,
            TaskList,
            CategoryManage,
            TagManage
        )
    }
}
