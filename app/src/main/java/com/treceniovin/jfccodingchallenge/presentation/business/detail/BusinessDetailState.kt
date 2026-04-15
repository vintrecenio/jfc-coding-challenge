package com.treceniovin.jfccodingchallenge.presentation.business.detail

import com.treceniovin.jfccodingchallenge.domain.model.Category
import com.treceniovin.jfccodingchallenge.domain.model.Tag

data class BusinessDetailState(
    val name: String = "",
    val description: String = "",
    val selectedCategories: List<Category> = emptyList(),
    val selectedTags: List<Tag> = emptyList(),
    val categories: List<Category> = emptyList(),
    val allTags: List<Tag> = emptyList(),
    val isLoading: Boolean = false,
    val error: String? = null,
    val isEditing: Boolean = false,
    val id: Long = -1L
)
