package com.treceniovin.jfccodingchallenge.presentation.person.list

import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.treceniovin.jfccodingchallenge.di.PersonUseCases
import com.treceniovin.jfccodingchallenge.presentation.util.UiEvent
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class PersonListViewModel @Inject constructor(
    private val personUseCases: PersonUseCases
) : ViewModel() {

    private val _state = mutableStateOf(PersonListState())
    val state: State<PersonListState> = _state

    private val _eventFlow = MutableSharedFlow<UiEvent>()
    val eventFlow = _eventFlow.asSharedFlow()

    private var getPeopleJob: Job? = null

    init {
        getPeople()
    }

    fun onEvent(event: PersonListEvent) {
        when (event) {
            is PersonListEvent.DeletePerson -> {
                viewModelScope.launch {
                    try {
                        personUseCases.deletePerson(event.person)
                        _eventFlow.emit(UiEvent.ShowSnackbar("Person deleted"))
                    } catch (e: Exception) {
                        _eventFlow.emit(UiEvent.ShowSnackbar("Error deleting person"))
                    }
                }
            }
            PersonListEvent.Refresh -> {
                getPeople()
            }
        }
    }

    private fun getPeople() {
        getPeopleJob?.cancel()
        getPeopleJob = personUseCases.getPeople()
            .onEach { people ->
                _state.value = state.value.copy(
                    people = people,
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
}
