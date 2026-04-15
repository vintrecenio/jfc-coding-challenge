package com.treceniovin.jfccodingchallenge.presentation.person.list

import com.treceniovin.jfccodingchallenge.domain.model.Person

data class PersonListState(
    val people: List<Person> = emptyList(),
    val isLoading: Boolean = false,
    val error: String? = null
)
