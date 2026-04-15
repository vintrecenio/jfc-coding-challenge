package com.treceniovin.jfccodingchallenge.presentation.person.detail

import com.treceniovin.jfccodingchallenge.domain.model.Business
import com.treceniovin.jfccodingchallenge.domain.model.Tag

data class PersonDetailState(
    val firstName: String = "",
    val lastName: String = "",
    val email: String = "",
    val phoneNumber: String = "",
    val businessId: Long? = null,
    val selectedTags: List<Tag> = emptyList(),
    val businesses: List<Business> = emptyList(),
    val allTags: List<Tag> = emptyList(),
    val isLoading: Boolean = false,
    val error: String? = null,
    val isEditing: Boolean = false,
    val id: Long = -1L
)
