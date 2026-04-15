package com.treceniovin.jfccodingchallenge.presentation.task.list

import com.treceniovin.jfccodingchallenge.domain.model.Task
import com.treceniovin.jfccodingchallenge.domain.model.Tag

data class TaskListState(
    val tasks: List<Task> = emptyList(),
    val isLoading: Boolean = false,
    val error: String? = null,
    val selectedTags: List<Tag> = emptyList(),
    val allTags: List<Tag> = emptyList()
)
