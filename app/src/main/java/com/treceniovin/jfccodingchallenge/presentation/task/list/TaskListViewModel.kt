package com.treceniovin.jfccodingchallenge.presentation.task.list

import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.treceniovin.jfccodingchallenge.di.TaskUseCases
import com.treceniovin.jfccodingchallenge.domain.model.Tag
import com.treceniovin.jfccodingchallenge.domain.model.Task
import com.treceniovin.jfccodingchallenge.domain.repository.JFCRepository
import com.treceniovin.jfccodingchallenge.presentation.util.UiEvent
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class TaskListViewModel @Inject constructor(
    private val taskUseCases: TaskUseCases,
    private val repository: JFCRepository,
    savedStateHandle: SavedStateHandle
) : ViewModel() {

    private val _state = mutableStateOf(TaskListState())
    val state: State<TaskListState> = _state

    private val _eventFlow = MutableSharedFlow<UiEvent>()
    val eventFlow = _eventFlow.asSharedFlow()

    private var getTasksJob: Job? = null
    private val businessId: Long = savedStateHandle.get<Long>("businessId") ?: -1L
    private val personId: Long = savedStateHandle.get<Long>("personId") ?: -1L

    init {
        getTasks()
        loadTags()
    }

    fun onEvent(event: TaskListEvent) {
        when (event) {
            is TaskListEvent.DeleteTask -> {
                viewModelScope.launch {
                    try {
                        taskUseCases.deleteTask(event.task)
                        _eventFlow.emit(UiEvent.ShowSnackbar("Task deleted"))
                    } catch (e: Exception) {
                        _eventFlow.emit(UiEvent.ShowSnackbar("Error deleting task"))
                    }
                }
            }
            is TaskListEvent.ToggleTaskCompletion -> {
                viewModelScope.launch {
                    try {
                        taskUseCases.updateTask(event.task.copy(isCompleted = !event.task.isCompleted))
                    } catch (e: Exception) {
                        _eventFlow.emit(UiEvent.ShowSnackbar("Error updating task"))
                    }
                }
            }
            TaskListEvent.Refresh -> {
                getTasks()
            }
            is TaskListEvent.ToggleTagFilter -> {
                val currentTags = state.value.selectedTags.toMutableList()
                if (currentTags.any { it.id == event.tag.id }) {
                    currentTags.removeAll { it.id == event.tag.id }
                } else {
                    currentTags.add(event.tag)
                }
                _state.value = state.value.copy(selectedTags = currentTags)
                getTasks() // Re-filter or refetch if server-side, here we refetch and can filter in flow
            }
        }
    }

    private fun loadTags() {
        repository.getTags()
            .onEach { tags ->
                _state.value = state.value.copy(allTags = tags)
            }
            .launchIn(viewModelScope)
    }

    private fun getTasks() {
        getTasksJob?.cancel()
        val flow = when {
            businessId != -1L -> taskUseCases.getTasksByBusiness(businessId)
            personId != -1L -> taskUseCases.getTasksByPerson(personId)
            else -> taskUseCases.getTasks()
        }

        getTasksJob = flow
            .onEach { tasks ->
                val filteredTasks = if (state.value.selectedTags.isEmpty()) {
                    tasks
                } else {
                    tasks.filter { task ->
                        state.value.selectedTags.all { selectedTag ->
                            task.tags.any { it.id == selectedTag.id }
                        }
                    }
                }
                _state.value = state.value.copy(
                    tasks = filteredTasks,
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
