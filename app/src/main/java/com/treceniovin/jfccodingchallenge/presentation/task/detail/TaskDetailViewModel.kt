package com.treceniovin.jfccodingchallenge.presentation.task.detail

import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.treceniovin.jfccodingchallenge.di.BusinessUseCases
import com.treceniovin.jfccodingchallenge.di.PersonUseCases
import com.treceniovin.jfccodingchallenge.di.TaskUseCases
import com.treceniovin.jfccodingchallenge.domain.model.Task
import com.treceniovin.jfccodingchallenge.domain.repository.JFCRepository
import com.treceniovin.jfccodingchallenge.presentation.util.UiEvent
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class TaskDetailViewModel @Inject constructor(
    private val taskUseCases: TaskUseCases,
    private val repository: JFCRepository,
    savedStateHandle: SavedStateHandle
) : ViewModel() {

    private val _state = mutableStateOf(TaskDetailState())
    val state: State<TaskDetailState> = _state

    private val _eventFlow = MutableSharedFlow<UiEvent>()
    val eventFlow = _eventFlow.asSharedFlow()

    private var currentTaskId: Long? = null

    init {
        savedStateHandle.get<Long>("taskId")?.let { taskId ->
            if (taskId != -1L) {
                currentTaskId = taskId
                loadTask(taskId)
            }
        }
        // Pre-fill businessId/personId if passed (e.g., from specific entity list)
        savedStateHandle.get<Long>("businessId")?.let { id ->
            if (id != -1L) _state.value = state.value.copy(businessId = id)
        }
        savedStateHandle.get<Long>("personId")?.let { id ->
            if (id != -1L) _state.value = state.value.copy(personId = id)
        }

        loadAllData()
    }

    private fun loadTask(id: Long) {
        taskUseCases.getTaskById(id)
            .onEach { task ->
                task?.let {
                    _state.value = state.value.copy(
                        title = it.title,
                        description = it.description,
                        dueDate = it.dueDate,
                        isCompleted = it.isCompleted,
                        businessId = it.businessId,
                        personId = it.personId,
                        selectedTags = it.tags,
                        isEditing = true
                    )
                }
            }
            .launchIn(viewModelScope)
    }

    private fun loadAllData() {
        repository.getBusinesses()
            .onEach { businesses ->
                _state.value = state.value.copy(businesses = businesses)
            }
            .launchIn(viewModelScope)

        repository.getPeople()
            .onEach { people ->
                _state.value = state.value.copy(people = people)
            }
            .launchIn(viewModelScope)

        repository.getTags()
            .onEach { tags ->
                _state.value = state.value.copy(allTags = tags)
            }
            .launchIn(viewModelScope)
    }

    fun onEvent(event: TaskDetailEvent) {
        when (event) {
            is TaskDetailEvent.EnteredTitle -> {
                _state.value = state.value.copy(title = event.value)
            }
            is TaskDetailEvent.EnteredDescription -> {
                _state.value = state.value.copy(description = event.value)
            }
            is TaskDetailEvent.SelectedDueDate -> {
                _state.value = state.value.copy(dueDate = event.date)
            }
            is TaskDetailEvent.SelectedBusiness -> {
                _state.value = state.value.copy(businessId = event.businessId)
            }
            is TaskDetailEvent.SelectedPerson -> {
                _state.value = state.value.copy(personId = event.personId)
            }
            is TaskDetailEvent.ToggleTag -> {
                val currentTags = state.value.selectedTags.toMutableList()
                if (currentTags.any { it.id == event.tag.id }) {
                    currentTags.removeAll { it.id == event.tag.id }
                } else {
                    currentTags.add(event.tag)
                }
                _state.value = state.value.copy(selectedTags = currentTags)
            }
            TaskDetailEvent.ToggleCompletion -> {
                _state.value = state.value.copy(isCompleted = !state.value.isCompleted)
            }
            TaskDetailEvent.SaveTask -> {
                viewModelScope.launch {
                    try {
                        val task = Task(
                            id = currentTaskId ?: 0,
                            title = state.value.title,
                            description = state.value.description,
                            dueDate = state.value.dueDate,
                            isCompleted = state.value.isCompleted,
                            businessId = state.value.businessId,
                            personId = state.value.personId,
                            tags = state.value.selectedTags
                        )
                        if (currentTaskId != null) {
                            taskUseCases.updateTask(task)
                        } else {
                            taskUseCases.insertTask(task)
                        }
                        _eventFlow.emit(UiEvent.PopBackStack)
                    } catch (e: Exception) {
                        _eventFlow.emit(UiEvent.ShowSnackbar(e.message ?: "Could not save task"))
                    }
                }
            }
        }
    }
}
