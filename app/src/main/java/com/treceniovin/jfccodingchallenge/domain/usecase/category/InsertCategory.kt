package com.treceniovin.jfccodingchallenge.domain.usecase.category

import com.treceniovin.jfccodingchallenge.domain.model.Category
import com.treceniovin.jfccodingchallenge.domain.repository.JFCRepository

class InsertCategory(private val repository: JFCRepository) {
    suspend operator fun invoke(category: Category): Long = repository.insertCategory(category)
}
