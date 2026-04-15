package com.treceniovin.jfccodingchallenge.domain.usecase.task

import com.treceniovin.jfccodingchallenge.domain.model.Task
import com.treceniovin.jfccodingchallenge.domain.repository.JFCRepository

class UpdateTask(private val repository: JFCRepository) {
    suspend operator fun invoke(task: Task) = repository.updateTask(task)
}
