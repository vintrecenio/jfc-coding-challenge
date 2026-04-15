package com.treceniovin.jfccodingchallenge.domain.usecase.task

import com.treceniovin.jfccodingchallenge.domain.model.Task
import com.treceniovin.jfccodingchallenge.domain.repository.JFCRepository

class DeleteTask(private val repository: JFCRepository) {
    suspend operator fun invoke(task: Task) = repository.deleteTask(task)
}
