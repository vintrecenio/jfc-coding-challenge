package com.treceniovin.jfccodingchallenge.domain.usecase.category

import com.treceniovin.jfccodingchallenge.domain.model.Category
import com.treceniovin.jfccodingchallenge.domain.repository.JFCRepository
import kotlinx.coroutines.flow.Flow

class GetCategories(private val repository: JFCRepository) {
    operator fun invoke(): Flow<List<Category>> = repository.getCategories()
}
