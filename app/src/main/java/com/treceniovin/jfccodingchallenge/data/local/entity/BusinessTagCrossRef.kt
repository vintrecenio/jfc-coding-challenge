package com.treceniovin.jfccodingchallenge.data.local.entity

import androidx.room.Entity

@Entity(primaryKeys = ["businessId", "tagId"])
data class BusinessTagCrossRef(
    val businessId: Long,
    val tagId: Long
)
