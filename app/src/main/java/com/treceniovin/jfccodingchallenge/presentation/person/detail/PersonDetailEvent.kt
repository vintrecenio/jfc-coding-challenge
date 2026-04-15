package com.treceniovin.jfccodingchallenge.presentation.person.detail

import com.treceniovin.jfccodingchallenge.domain.model.Tag

sealed class PersonDetailEvent {
    data class EnteredFirstName(val value: String) : PersonDetailEvent()
    data class EnteredLastName(val value: String) : PersonDetailEvent()
    data class EnteredEmail(val value: String) : PersonDetailEvent()
    data class EnteredPhoneNumber(val value: String) : PersonDetailEvent()
    data class SelectedBusiness(val businessId: Long?) : PersonDetailEvent()
    data class ToggleTag(val tag: Tag) : PersonDetailEvent()
    object SavePerson : PersonDetailEvent()
}
