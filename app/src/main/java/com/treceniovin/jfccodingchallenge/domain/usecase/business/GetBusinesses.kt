package com.treceniovin.jfccodingchallenge.domain.usecase.business

import com.treceniovin.jfccodingchallenge.domain.model.Business
import com.treceniovin.jfccodingchallenge.domain.repository.JFCRepository
import kotlinx.coroutines.flow.Flow

class GetBusinesses(private val repository: JFCRepository) {
    operator fun invoke(): Flow<List<Business>> = repository.getBusinesses()
}
