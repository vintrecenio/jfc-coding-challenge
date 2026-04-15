package com.treceniovin.jfccodingchallenge.presentation.business.list

import com.treceniovin.jfccodingchallenge.domain.model.Business

sealed class BusinessListEvent {
    data class DeleteBusiness(val business: Business) : BusinessListEvent()
    object Refresh : BusinessListEvent()
}
