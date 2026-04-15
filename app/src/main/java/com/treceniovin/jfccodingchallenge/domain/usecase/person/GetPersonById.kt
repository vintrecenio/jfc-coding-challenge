package com.treceniovin.jfccodingchallenge.domain.usecase.person

import com.treceniovin.jfccodingchallenge.domain.model.Person
import com.treceniovin.jfccodingchallenge.domain.repository.JFCRepository
import kotlinx.coroutines.flow.Flow

class GetPersonById(private val repository: JFCRepository) {
    operator fun invoke(id: Long): Flow<Person?> = repository.getPersonById(id)
}
