package com.treceniovin.jfccodingchallenge.domain.usecase.tag

import com.treceniovin.jfccodingchallenge.domain.model.Tag
import com.treceniovin.jfccodingchallenge.domain.repository.JFCRepository
import kotlinx.coroutines.flow.Flow

class GetTags(private val repository: JFCRepository) {
    operator fun invoke(): Flow<List<Tag>> = repository.getTags()
}
