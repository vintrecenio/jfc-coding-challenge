package com.treceniovin.jfccodingchallenge.domain.usecase.person

import com.treceniovin.jfccodingchallenge.domain.model.Person
import com.treceniovin.jfccodingchallenge.domain.repository.JFCRepository
import kotlinx.coroutines.flow.Flow

class GetPeopleByBusiness(private val repository: JFCRepository) {
    operator fun invoke(businessId: Long): Flow<List<Person>> = repository.getPeopleByBusiness(businessId)
}
