package com.treceniovin.jfccodingchallenge.presentation.task.list

import com.treceniovin.jfccodingchallenge.domain.model.Task
import com.treceniovin.jfccodingchallenge.domain.model.Tag

sealed class TaskListEvent {
    data class ToggleTaskCompletion(val task: Task) : TaskListEvent()
    data class DeleteTask(val task: Task) : TaskListEvent()
    data class ToggleTagFilter(val tag: Tag) : TaskListEvent()
    object Refresh : TaskListEvent()
}
