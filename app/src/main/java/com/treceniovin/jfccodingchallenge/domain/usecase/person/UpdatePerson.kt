package com.treceniovin.jfccodingchallenge.domain.usecase.person

import com.treceniovin.jfccodingchallenge.domain.model.Person
import com.treceniovin.jfccodingchallenge.domain.repository.JFCRepository

class UpdatePerson(private val repository: JFCRepository) {
    suspend operator fun invoke(person: Person) = repository.updatePerson(person)
}
