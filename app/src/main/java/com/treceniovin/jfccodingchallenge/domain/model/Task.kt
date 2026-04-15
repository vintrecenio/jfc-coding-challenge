package com.treceniovin.jfccodingchallenge.domain.model

import java.time.LocalDateTime

data class Task(
    val id: Long = 0,
    val title: String,
    val description: String,
    val dueDate: LocalDateTime?,
    val isCompleted: Boolean = false,
    val businessId: Long? = null,
    val personId: Long? = null,
    val tags: List<Tag> = emptyList()
)
