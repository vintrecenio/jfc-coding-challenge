package com.treceniovin.jfccodingchallenge.domain.repository

import com.treceniovin.jfccodingchallenge.domain.model.*
import kotlinx.coroutines.flow.Flow

interface JFCRepository {
    // Business
    fun getBusinesses(): Flow<List<Business>>
    fun getBusinessById(id: Long): Flow<Business?>
    suspend fun insertBusiness(business: Business): Long
    suspend fun updateBusiness(business: Business)
    suspend fun deleteBusiness(business: Business)

    // Person
    fun getPeople(): Flow<List<Person>>
    fun getPeopleByBusiness(businessId: Long): Flow<List<Person>>
    fun getPersonById(id: Long): Flow<Person?>
    suspend fun insertPerson(person: Person): Long
    suspend fun updatePerson(person: Person)
    suspend fun deletePerson(person: Person)

    // Task
    fun getTasks(): Flow<List<Task>>
    fun getTasksByBusiness(businessId: Long): Flow<List<Task>>
    fun getTasksByPerson(personId: Long): Flow<List<Task>>
    fun getTaskById(id: Long): Flow<Task?>
    suspend fun insertTask(task: Task): Long
    suspend fun updateTask(task: Task)
    suspend fun deleteTask(task: Task)

    // Category
    fun getCategories(): Flow<List<Category>>
    suspend fun insertCategory(category: Category): Long
    suspend fun deleteCategory(category: Category)

    // Tag
    fun getTags(): Flow<List<Tag>>
    suspend fun insertTag(tag: Tag): Long
    suspend fun deleteTag(tag: Tag)

    suspend fun cleanupData()
}
