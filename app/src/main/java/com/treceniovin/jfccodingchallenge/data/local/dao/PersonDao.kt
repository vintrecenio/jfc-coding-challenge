package com.treceniovin.jfccodingchallenge.data.local.dao

import androidx.room.*
import com.treceniovin.jfccodingchallenge.data.local.entity.*
import kotlinx.coroutines.flow.Flow

@Dao
interface PersonDao {
    @Query("SELECT * FROM people")
    fun getPeople(): Flow<List<PersonWithTags>>

    @Query("SELECT * FROM people WHERE businessId = :businessId")
    fun getPeopleByBusiness(businessId: Long): Flow<List<PersonWithTags>>

    @Transaction
    @Query("SELECT * FROM people WHERE id = :id")
    fun getPersonById(id: Long): Flow<PersonWithTags?>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertPerson(person: PersonEntity): Long

    @Update
    suspend fun updatePerson(person: PersonEntity)

    @Delete
    suspend fun deletePerson(person: PersonEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertPersonTagCrossRef(crossRef: PersonTagCrossRef)

    @Query("DELETE FROM personTagCrossRef WHERE personId = :personId")
    suspend fun deletePersonTagCrossRefs(personId: Long)
}

data class PersonWithTags(
    @Embedded val person: PersonEntity,
    @Relation(
        parentColumn = "id",
        entityColumn = "id",
        associateBy = Junction(PersonTagCrossRef::class, parentColumn = "personId", entityColumn = "tagId")
    )
    val tags: List<TagEntity>
)
