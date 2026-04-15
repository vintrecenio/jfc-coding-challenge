package com.treceniovin.jfccodingchallenge.domain.usecase.task

import com.treceniovin.jfccodingchallenge.domain.model.Task
import com.treceniovin.jfccodingchallenge.domain.repository.JFCRepository
import kotlinx.coroutines.flow.Flow

class GetTasks(private val repository: JFCRepository) {
    operator fun invoke(): Flow<List<Task>> = repository.getTasks()
}
