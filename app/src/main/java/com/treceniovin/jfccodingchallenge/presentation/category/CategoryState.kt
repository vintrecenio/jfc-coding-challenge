package com.treceniovin.jfccodingchallenge.presentation.category

import com.treceniovin.jfccodingchallenge.domain.model.Category

data class CategoryState(
    val categories: List<Category> = emptyList(),
    val newCategoryName: String = "",
    val isLoading: Boolean = false,
    val error: String? = null
)
