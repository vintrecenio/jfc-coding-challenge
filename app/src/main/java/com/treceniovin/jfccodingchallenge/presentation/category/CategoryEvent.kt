package com.treceniovin.jfccodingchallenge.presentation.category

import com.treceniovin.jfccodingchallenge.domain.model.Category

sealed class CategoryEvent {
    data class EnteredName(val name: String) : CategoryEvent()
    object AddCategory : CategoryEvent()
    data class DeleteCategory(val category: Category) : CategoryEvent()
}
