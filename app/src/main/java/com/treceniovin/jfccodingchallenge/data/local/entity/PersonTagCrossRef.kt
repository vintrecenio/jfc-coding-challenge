package com.treceniovin.jfccodingchallenge.data.local.entity

import androidx.room.Entity

@Entity(primaryKeys = ["personId", "tagId"])
data class PersonTagCrossRef(
    val personId: Long,
    val tagId: Long
)
