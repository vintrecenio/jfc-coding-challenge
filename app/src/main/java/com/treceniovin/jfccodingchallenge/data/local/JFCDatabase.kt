package com.treceniovin.jfccodingchallenge.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.treceniovin.jfccodingchallenge.data.local.dao.*
import com.treceniovin.jfccodingchallenge.data.local.entity.*

@Database(
    entities = [
        BusinessEntity::class,
        PersonEntity::class,
        TaskEntity::class,
        CategoryEntity::class,
        TagEntity::class,
        BusinessTagCrossRef::class,
        BusinessCategoryCrossRef::class,
        PersonTagCrossRef::class,
        TaskTagCrossRef::class
    ],
    version = 2,
    exportSchema = false
)
abstract class JFCDatabase : RoomDatabase() {
    abstract val businessDao: BusinessDao
    abstract val personDao: PersonDao
    abstract val taskDao: TaskDao
    abstract val categoryDao: CategoryDao
    abstract val tagDao: TagDao

    companion object {
        const val DATABASE_NAME = "jfc_db"
    }
}
