package com.treceniovin.jfccodingchallenge.domain.usecase.task

import com.treceniovin.jfccodingchallenge.domain.model.Task
import com.treceniovin.jfccodingchallenge.domain.repository.JFCRepository
import kotlinx.coroutines.flow.Flow

class GetTasksByPerson(private val repository: JFCRepository) {
    operator fun invoke(personId: Long): Flow<List<Task>> = repository.getTasksByPerson(personId)
}
