package com.treceniovin.jfccodingchallenge.presentation.tag

import com.treceniovin.jfccodingchallenge.domain.model.Tag

sealed class TagEvent {
    data class EnteredName(val name: String) : TagEvent()
    object AddTag : TagEvent()
    data class DeleteTag(val tag: Tag) : TagEvent()
}
