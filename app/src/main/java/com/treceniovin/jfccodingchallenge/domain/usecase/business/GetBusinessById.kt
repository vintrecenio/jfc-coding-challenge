package com.treceniovin.jfccodingchallenge.domain.usecase.business

import com.treceniovin.jfccodingchallenge.domain.model.Business
import com.treceniovin.jfccodingchallenge.domain.repository.JFCRepository
import kotlinx.coroutines.flow.Flow

class GetBusinessById(private val repository: JFCRepository) {
    operator fun invoke(id: Long): Flow<Business?> = repository.getBusinessById(id)
}
