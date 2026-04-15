package com.treceniovin.jfccodingchallenge.presentation.tag

import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.treceniovin.jfccodingchallenge.domain.model.Tag
import com.treceniovin.jfccodingchallenge.domain.repository.JFCRepository
import com.treceniovin.jfccodingchallenge.presentation.util.UiEvent
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class TagViewModel @Inject constructor(
    private val repository: JFCRepository
) : ViewModel() {

    private val _state = mutableStateOf(TagState())
    val state: State<TagState> = _state

    private val _eventFlow = MutableSharedFlow<UiEvent>()
    val eventFlow = _eventFlow.asSharedFlow()

    init {
        getTags()
    }

    private fun getTags() {
        repository.getTags()
            .onEach { tags ->
                _state.value = state.value.copy(
                    tags = tags,
                    isLoading = false
                )
            }
            .catch { e ->
                _state.value = state.value.copy(
                    isLoading = false,
                    error = e.message ?: "Unknown error"
                )
            }
            .onStart {
                _state.value = state.value.copy(isLoading = true)
            }
            .launchIn(viewModelScope)
    }

    fun onEvent(event: TagEvent) {
        when (event) {
            is TagEvent.EnteredName -> {
                _state.value = state.value.copy(newTagName = event.name)
            }
            TagEvent.AddTag -> {
                if (state.value.newTagName.isBlank()) return
                viewModelScope.launch {
                    try {
                        repository.insertTag(Tag(name = state.value.newTagName))
                        _state.value = state.value.copy(newTagName = "")
                    } catch (e: Exception) {
                        _eventFlow.emit(UiEvent.ShowSnackbar(e.message ?: "Could not add tag"))
                    }
                }
            }
            is TagEvent.DeleteTag -> {
                viewModelScope.launch {
                    try {
                        repository.deleteTag(event.tag)
                    } catch (e: Exception) {
                        _eventFlow.emit(UiEvent.ShowSnackbar(e.message ?: "Could not delete tag"))
                    }
                }
            }
        }
    }
}
