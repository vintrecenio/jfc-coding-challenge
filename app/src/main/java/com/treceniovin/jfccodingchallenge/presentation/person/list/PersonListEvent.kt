package com.treceniovin.jfccodingchallenge.presentation.person.list

import com.treceniovin.jfccodingchallenge.domain.model.Person

sealed class PersonListEvent {
    data class DeletePerson(val person: Person) : PersonListEvent()
    object Refresh : PersonListEvent()
}
