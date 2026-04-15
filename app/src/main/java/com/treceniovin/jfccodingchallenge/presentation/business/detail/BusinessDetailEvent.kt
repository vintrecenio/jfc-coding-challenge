package com.treceniovin.jfccodingchallenge.presentation.business.detail

import com.treceniovin.jfccodingchallenge.domain.model.Category
import com.treceniovin.jfccodingchallenge.domain.model.Tag

sealed class BusinessDetailEvent {
    data class EnteredName(val value: String) : BusinessDetailEvent()
    data class EnteredDescription(val value: String) : BusinessDetailEvent()
    data class ToggleCategory(val category: Category) : BusinessDetailEvent()
    data class ToggleTag(val tag: Tag) : BusinessDetailEvent()
    object SaveBusiness : BusinessDetailEvent()
}
