package com.treceniovin.jfccodingchallenge.presentation.business.list

import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.treceniovin.jfccodingchallenge.di.BusinessUseCases
import com.treceniovin.jfccodingchallenge.presentation.util.UiEvent
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class BusinessListViewModel @Inject constructor(
    private val businessUseCases: BusinessUseCases
) : ViewModel() {

    private val _state = mutableStateOf(BusinessListState())
    val state: State<BusinessListState> = _state

    private val _eventFlow = MutableSharedFlow<UiEvent>()
    val eventFlow = _eventFlow.asSharedFlow()

    private var getBusinessesJob: Job? = null

    init {
        getBusinesses()
    }

    fun onEvent(event: BusinessListEvent) {
        when (event) {
            is BusinessListEvent.DeleteBusiness -> {
                viewModelScope.launch {
                    try {
                        businessUseCases.deleteBusiness(event.business)
                        _eventFlow.emit(UiEvent.ShowSnackbar("Business deleted"))
                    } catch (e: Exception) {
                        _eventFlow.emit(UiEvent.ShowSnackbar("Error deleting business"))
                    }
                }
            }
            BusinessListEvent.Refresh -> {
                getBusinesses()
            }
        }
    }

    private fun getBusinesses() {
        getBusinessesJob?.cancel()
        getBusinessesJob = businessUseCases.getBusinesses()
            .onEach { businesses ->
                _state.value = state.value.copy(
                    businesses = businesses,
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
