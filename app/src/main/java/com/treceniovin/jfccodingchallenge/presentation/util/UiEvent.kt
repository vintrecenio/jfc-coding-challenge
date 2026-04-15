package com.treceniovin.jfccodingchallenge.presentation.util

sealed class UiEvent {
    data class ShowSnackbar(val message: String) : UiEvent()
    object PopBackStack : UiEvent()
}
