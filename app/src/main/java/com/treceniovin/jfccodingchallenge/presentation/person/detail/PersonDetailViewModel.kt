package com.treceniovin.jfccodingchallenge.presentation.person.detail

import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.treceniovin.jfccodingchallenge.di.PersonUseCases
import com.treceniovin.jfccodingchallenge.domain.model.Person
import com.treceniovin.jfccodingchallenge.domain.repository.JFCRepository
import com.treceniovin.jfccodingchallenge.presentation.util.UiEvent
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class PersonDetailViewModel @Inject constructor(
    private val personUseCases: PersonUseCases,
    private val repository: JFCRepository,
    savedStateHandle: SavedStateHandle
) : ViewModel() {

    private val _state = mutableStateOf(PersonDetailState())
    val state: State<PersonDetailState> = _state

    private val _eventFlow = MutableSharedFlow<UiEvent>()
    val eventFlow = _eventFlow.asSharedFlow()

    private var currentPersonId: Long? = null

    init {
        savedStateHandle.get<Long>("personId")?.let { personId ->
            if (personId != -1L) {
                currentPersonId = personId
                loadPerson(personId)
            }
        }
        loadBusinessesAndTags()
    }

    private fun loadPerson(id: Long) {
        personUseCases.getPersonById(id)
            .onEach { person ->
                person?.let {
                    _state.value = state.value.copy(
                        firstName = it.firstName.removePrefix("text "),
                        lastName = it.lastName.removePrefix("text "),
                        email = it.email,
                        phoneNumber = it.phoneNumber,
                        businessId = it.businessId,
                        selectedTags = it.tags,
                        isEditing = true,
                        id = it.id
                    )
                }
            }
            .launchIn(viewModelScope)
    }

    private fun loadBusinessesAndTags() {
        repository.getBusinesses()
            .onEach { businesses ->
                _state.value = state.value.copy(businesses = businesses)
            }
            .launchIn(viewModelScope)

        repository.getTags()
            .onEach { tags ->
                _state.value = state.value.copy(allTags = tags)
            }
            .launchIn(viewModelScope)
    }

    fun onEvent(event: PersonDetailEvent) {
        when (event) {
            is PersonDetailEvent.EnteredFirstName -> {
                _state.value = state.value.copy(firstName = event.value)
            }
            is PersonDetailEvent.EnteredLastName -> {
                _state.value = state.value.copy(lastName = event.value)
            }
            is PersonDetailEvent.EnteredEmail -> {
                _state.value = state.value.copy(email = event.value)
            }
            is PersonDetailEvent.EnteredPhoneNumber -> {
                _state.value = state.value.copy(phoneNumber = event.value)
            }
            is PersonDetailEvent.SelectedBusiness -> {
                _state.value = state.value.copy(businessId = event.businessId)
            }
            is PersonDetailEvent.ToggleTag -> {
                val currentTags = state.value.selectedTags.toMutableList()
                if (currentTags.any { it.id == event.tag.id }) {
                    currentTags.removeAll { it.id == event.tag.id }
                } else {
                    currentTags.add(event.tag)
                }
                _state.value = state.value.copy(selectedTags = currentTags)
            }
            PersonDetailEvent.SavePerson -> {
                viewModelScope.launch {
                    try {
                        val person = Person(
                            id = currentPersonId ?: 0,
                            firstName = state.value.firstName.trim().removePrefix("text "),
                            lastName = state.value.lastName.trim().removePrefix("text "),
                            email = state.value.email.trim(),
                            phoneNumber = state.value.phoneNumber.trim(),
                            businessId = state.value.businessId,
                            tags = state.value.selectedTags
                        )
                        if (currentPersonId != null) {
                            personUseCases.updatePerson(person)
                        } else {
                            personUseCases.insertPerson(person)
                        }
                        _eventFlow.emit(UiEvent.PopBackStack)
                    } catch (e: Exception) {
                        _eventFlow.emit(UiEvent.ShowSnackbar(e.message ?: "Could not save person"))
                    }
                }
            }
        }
    }
}
