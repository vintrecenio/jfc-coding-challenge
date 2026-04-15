package com.treceniovin.jfccodingchallenge.domain.usecase.business

import com.treceniovin.jfccodingchallenge.domain.model.Business
import com.treceniovin.jfccodingchallenge.domain.repository.JFCRepository

class UpdateBusiness(private val repository: JFCRepository) {
    suspend operator fun invoke(business: Business) = repository.updateBusiness(business)
}
