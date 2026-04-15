package com.treceniovin.jfccodingchallenge.presentation.task.detail

import com.treceniovin.jfccodingchallenge.domain.model.Business
import com.treceniovin.jfccodingchallenge.domain.model.Person
import com.treceniovin.jfccodingchallenge.domain.model.Tag
import java.time.LocalDateTime

data class TaskDetailState(
    val title: String = "",
    val description: String = "",
    val dueDate: LocalDateTime? = null,
    val isCompleted: Boolean = false,
    val businessId: Long? = null,
    val personId: Long? = null,
    val selectedTags: List<Tag> = emptyList(),
    val allTags: List<Tag> = emptyList(),
    val businesses: List<Business> = emptyList(),
    val people: List<Person> = emptyList(),
    val isLoading: Boolean = false,
    val error: String? = null,
    val isEditing: Boolean = false
)
