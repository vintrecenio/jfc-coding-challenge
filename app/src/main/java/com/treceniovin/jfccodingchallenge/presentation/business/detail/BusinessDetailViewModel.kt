package com.treceniovin.jfccodingchallenge.presentation.business.detail

import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.treceniovin.jfccodingchallenge.di.BusinessUseCases
import com.treceniovin.jfccodingchallenge.domain.model.Business
import com.treceniovin.jfccodingchallenge.domain.repository.JFCRepository
import com.treceniovin.jfccodingchallenge.presentation.util.UiEvent
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class BusinessDetailViewModel @Inject constructor(
    private val businessUseCases: BusinessUseCases,
    private val repository: JFCRepository,
    savedStateHandle: SavedStateHandle
) : ViewModel() {

    private val _state = mutableStateOf(BusinessDetailState())
    val state: State<BusinessDetailState> = _state

    private val _eventFlow = MutableSharedFlow<UiEvent>()
    val eventFlow = _eventFlow.asSharedFlow()

    private var currentBusinessId: Long? = null

    init {
        savedStateHandle.get<Long>("businessId")?.let { businessId ->
            if (businessId != -1L) {
                currentBusinessId = businessId
                loadBusiness(businessId)
            }
        }
        loadCategoriesAndTags()
    }

    private fun loadBusiness(id: Long) {
        businessUseCases.getBusinessById(id)
            .onEach { business ->
                business?.let {
                    _state.value = state.value.copy(
                        name = it.name,
                        description = it.description,
                        selectedCategories = it.categories,
                        selectedTags = it.tags,
                        isEditing = true,
                        id = it.id
                    )
                }
            }
            .launchIn(viewModelScope)
    }

    private fun loadCategoriesAndTags() {
        repository.getCategories()
            .onEach { categories ->
                _state.value = state.value.copy(categories = categories)
            }
            .launchIn(viewModelScope)

        repository.getTags()
            .onEach { tags ->
                _state.value = state.value.copy(allTags = tags)
            }
            .launchIn(viewModelScope)
    }

    fun onEvent(event: BusinessDetailEvent) {
        when (event) {
            is BusinessDetailEvent.EnteredName -> {
                _state.value = state.value.copy(name = event.value)
            }
            is BusinessDetailEvent.EnteredDescription -> {
                _state.value = state.value.copy(description = event.value)
            }
            is BusinessDetailEvent.ToggleCategory -> {
                val currentCategories = state.value.selectedCategories.toMutableList()
                if (currentCategories.any { it.id == event.category.id }) {
                    currentCategories.removeAll { it.id == event.category.id }
                } else {
                    currentCategories.add(event.category)
                }
                _state.value = state.value.copy(selectedCategories = currentCategories)
            }
            is BusinessDetailEvent.ToggleTag -> {
                val currentTags = state.value.selectedTags.toMutableList()
                if (currentTags.any { it.id == event.tag.id }) {
                    currentTags.removeAll { it.id == event.tag.id }
                } else {
                    currentTags.add(event.tag)
                }
                _state.value = state.value.copy(selectedTags = currentTags)
            }
            BusinessDetailEvent.SaveBusiness -> {
                viewModelScope.launch {
                    try {
                        val business = Business(
                            id = currentBusinessId ?: 0,
                            name = state.value.name.trim(),
                            description = state.value.description.trim(),
                            categories = state.value.selectedCategories,
                            tags = state.value.selectedTags
                        )
                        if (currentBusinessId != null) {
                            businessUseCases.updateBusiness(business)
                        } else {
                            businessUseCases.insertBusiness(business)
                        }
                        _eventFlow.emit(UiEvent.PopBackStack)
                    } catch (e: Exception) {
                        _eventFlow.emit(UiEvent.ShowSnackbar(e.message ?: "Could not save business"))
                    }
                }
            }
        }
    }
}
