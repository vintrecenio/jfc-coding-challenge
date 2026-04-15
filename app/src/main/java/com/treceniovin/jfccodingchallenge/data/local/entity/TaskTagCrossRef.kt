package com.treceniovin.jfccodingchallenge.data.local.entity

import androidx.room.Entity

@Entity(primaryKeys = ["taskId", "tagId"])
data class TaskTagCrossRef(
    val taskId: Long,
    val tagId: Long
)
