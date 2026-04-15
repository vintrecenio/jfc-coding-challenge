package com.treceniovin.jfccodingchallenge.presentation.task.detail

import com.treceniovin.jfccodingchallenge.domain.model.Tag
import java.time.LocalDateTime

sealed class TaskDetailEvent {
    data class EnteredTitle(val value: String) : TaskDetailEvent()
    data class EnteredDescription(val value: String) : TaskDetailEvent()
    data class SelectedDueDate(val date: LocalDateTime?) : TaskDetailEvent()
    data class SelectedBusiness(val businessId: Long?) : TaskDetailEvent()
    data class SelectedPerson(val personId: Long?) : TaskDetailEvent()
    data class ToggleTag(val tag: Tag) : TaskDetailEvent()
    object ToggleCompletion : TaskDetailEvent()
    object SaveTask : TaskDetailEvent()
}
