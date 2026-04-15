package com.treceniovin.jfccodingchallenge.data.local.entity

import androidx.room.Entity

@Entity(primaryKeys = ["businessId", "categoryId"])
data class BusinessCategoryCrossRef(
    val businessId: Long,
    val categoryId: Long
)
