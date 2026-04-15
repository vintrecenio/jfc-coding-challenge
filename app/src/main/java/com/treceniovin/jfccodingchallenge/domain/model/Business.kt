package com.treceniovin.jfccodingchallenge.domain.model

data class Business(
    val id: Long = 0,
    val name: String,
    val description: String,
    val categories: List<Category> = emptyList(),
    val tags: List<Tag> = emptyList()
)
