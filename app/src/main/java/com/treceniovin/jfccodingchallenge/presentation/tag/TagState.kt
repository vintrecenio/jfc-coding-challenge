package com.treceniovin.jfccodingchallenge.presentation.tag

import com.treceniovin.jfccodingchallenge.domain.model.Tag

data class TagState(
    val tags: List<Tag> = emptyList(),
    val newTagName: String = "",
    val isLoading: Boolean = false,
    val error: String? = null
)
