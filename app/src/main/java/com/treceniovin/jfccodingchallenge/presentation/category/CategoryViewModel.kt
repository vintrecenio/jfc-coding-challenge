package com.treceniovin.jfccodingchallenge.presentation.category

import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.treceniovin.jfccodingchallenge.domain.model.Category
import com.treceniovin.jfccodingchallenge.domain.repository.JFCRepository
import com.treceniovin.jfccodingchallenge.presentation.util.UiEvent
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class CategoryViewModel @Inject constructor(
    private val repository: JFCRepository
) : ViewModel() {

    private val _state = mutableStateOf(CategoryState())
    val state: State<CategoryState> = _state

    private val _eventFlow = MutableSharedFlow<UiEvent>()
    val eventFlow = _eventFlow.asSharedFlow()

    init {
        getCategories()
    }

    private fun getCategories() {
        repository.getCategories()
            .onEach { categories ->
                _state.value = state.value.copy(
                    categories = categories,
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

    fun onEvent(event: CategoryEvent) {
        when (event) {
            is CategoryEvent.EnteredName -> {
                _state.value = state.value.copy(newCategoryName = event.name)
            }
            CategoryEvent.AddCategory -> {
                if (state.value.newCategoryName.isBlank()) return
                viewModelScope.launch {
                    try {
                        repository.insertCategory(Category(name = state.value.newCategoryName))
                        _state.value = state.value.copy(newCategoryName = "")
                    } catch (e: Exception) {
                        _eventFlow.emit(UiEvent.ShowSnackbar(e.message ?: "Could not add category"))
                    }
                }
            }
            is CategoryEvent.DeleteCategory -> {
                viewModelScope.launch {
                    try {
                        repository.deleteCategory(event.category)
                    } catch (e: Exception) {
                        _eventFlow.emit(UiEvent.ShowSnackbar(e.message ?: "Could not delete category"))
                    }
                }
            }
        }
    }
}
