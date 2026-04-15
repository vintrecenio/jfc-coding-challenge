package com.treceniovin.jfccodingchallenge.data.local.dao

import androidx.room.*
import com.treceniovin.jfccodingchallenge.data.local.entity.*
import kotlinx.coroutines.flow.Flow

@Dao
interface TaskDao {
    @Query("SELECT * FROM tasks")
    fun getTasks(): Flow<List<TaskWithTags>>

    @Query("SELECT * FROM tasks WHERE businessId = :businessId")
    fun getTasksByBusiness(businessId: Long): Flow<List<TaskWithTags>>

    @Query("SELECT * FROM tasks WHERE personId = :personId")
    fun getTasksByPerson(personId: Long): Flow<List<TaskWithTags>>

    @Transaction
    @Query("SELECT * FROM tasks WHERE id = :id")
    fun getTaskById(id: Long): Flow<TaskWithTags?>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertTask(task: TaskEntity): Long

    @Update
    suspend fun updateTask(task: TaskEntity)

    @Delete
    suspend fun deleteTask(task: TaskEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertTaskTagCrossRef(crossRef: TaskTagCrossRef)

    @Query("DELETE FROM taskTagCrossRef WHERE taskId = :taskId")
    suspend fun deleteTaskTagCrossRefs(taskId: Long)
}

data class TaskWithTags(
    @Embedded val task: TaskEntity,
    @Relation(
        parentColumn = "id",
        entityColumn = "id",
        associateBy = Junction(TaskTagCrossRef::class, parentColumn = "taskId", entityColumn = "tagId")
    )
    val tags: List<TagEntity>
)
