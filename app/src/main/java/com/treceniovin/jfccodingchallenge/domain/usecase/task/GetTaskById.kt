package com.treceniovin.jfccodingchallenge.domain.usecase.task

import com.treceniovin.jfccodingchallenge.domain.model.Task
import com.treceniovin.jfccodingchallenge.domain.repository.JFCRepository
import kotlinx.coroutines.flow.Flow

class GetTaskById(private val repository: JFCRepository) {
    operator fun invoke(id: Long): Flow<Task?> = repository.getTaskById(id)
}
