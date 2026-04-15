package com.treceniovin.jfccodingchallenge.presentation.business.list

import com.treceniovin.jfccodingchallenge.domain.model.Business

data class BusinessListState(
    val businesses: List<Business> = emptyList(),
    val isLoading: Boolean = false,
    val error: String? = null
)
