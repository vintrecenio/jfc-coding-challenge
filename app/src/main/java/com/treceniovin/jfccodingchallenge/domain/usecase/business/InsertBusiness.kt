package com.treceniovin.jfccodingchallenge.domain.usecase.business

import com.treceniovin.jfccodingchallenge.domain.model.Business
import com.treceniovin.jfccodingchallenge.domain.repository.JFCRepository

class InsertBusiness(private val repository: JFCRepository) {
    suspend operator fun invoke(business: Business): Long = repository.insertBusiness(business)
}
