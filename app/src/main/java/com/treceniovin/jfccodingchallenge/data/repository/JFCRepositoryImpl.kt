package com.treceniovin.jfccodingchallenge.data.repository

import com.treceniovin.jfccodingchallenge.data.local.dao.*
import com.treceniovin.jfccodingchallenge.data.local.entity.BusinessCategoryCrossRef
import com.treceniovin.jfccodingchallenge.data.local.entity.BusinessTagCrossRef
import com.treceniovin.jfccodingchallenge.data.local.entity.PersonTagCrossRef
import com.treceniovin.jfccodingchallenge.data.local.entity.TaskTagCrossRef
import com.treceniovin.jfccodingchallenge.data.mapper.toDomain
import com.treceniovin.jfccodingchallenge.data.mapper.toEntity
import com.treceniovin.jfccodingchallenge.domain.model.*
import com.treceniovin.jfccodingchallenge.domain.repository.JFCRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class JFCRepositoryImpl(
    private val businessDao: BusinessDao,
    private val personDao: PersonDao,
    private val taskDao: TaskDao,
    private val categoryDao: CategoryDao,
    private val tagDao: TagDao
) : JFCRepository {

    // Business
    override fun getBusinesses(): Flow<List<Business>> =
        businessDao.getBusinesses().map { list -> list.map { it.toDomain() } }

    override fun getBusinessById(id: Long): Flow<Business?> =
        businessDao.getBusinessById(id).map { it?.toDomain() }

    override suspend fun insertBusiness(business: Business): Long {
        val businessId = businessDao.insertBusiness(business.toEntity())
        business.tags.forEach { tag ->
            businessDao.insertBusinessTagCrossRef(BusinessTagCrossRef(businessId, tag.id))
        }
        business.categories.forEach { category ->
            businessDao.insertBusinessCategoryCrossRef(BusinessCategoryCrossRef(businessId, category.id))
        }
        return businessId
    }

    override suspend fun updateBusiness(business: Business) {
        businessDao.updateBusiness(business.toEntity())
        businessDao.deleteBusinessTagCrossRefs(business.id)
        business.tags.forEach { tag ->
            businessDao.insertBusinessTagCrossRef(BusinessTagCrossRef(business.id, tag.id))
        }
        businessDao.deleteBusinessCategoryCrossRefs(business.id)
        business.categories.forEach { category ->
            businessDao.insertBusinessCategoryCrossRef(BusinessCategoryCrossRef(business.id, category.id))
        }
    }

    override suspend fun deleteBusiness(business: Business) {
        businessDao.deleteBusiness(business.toEntity())
        businessDao.deleteBusinessTagCrossRefs(business.id)
        businessDao.deleteBusinessCategoryCrossRefs(business.id)
    }

    // Person
    override fun getPeople(): Flow<List<Person>> =
        personDao.getPeople().map { list -> list.map { it.toDomain() } }

    override fun getPeopleByBusiness(businessId: Long): Flow<List<Person>> =
        personDao.getPeopleByBusiness(businessId).map { list -> list.map { it.toDomain() } }

    override fun getPersonById(id: Long): Flow<Person?> =
        personDao.getPersonById(id).map { it?.toDomain() }

    override suspend fun insertPerson(person: Person): Long {
        val personId = personDao.insertPerson(person.toEntity())
        person.tags.forEach { tag ->
            personDao.insertPersonTagCrossRef(PersonTagCrossRef(personId, tag.id))
        }
        return personId
    }

    override suspend fun updatePerson(person: Person) {
        personDao.updatePerson(person.toEntity())
        personDao.deletePersonTagCrossRefs(person.id)
        person.tags.forEach { tag ->
            personDao.insertPersonTagCrossRef(PersonTagCrossRef(person.id, tag.id))
        }
    }

    override suspend fun deletePerson(person: Person) {
        personDao.deletePerson(person.toEntity())
        personDao.deletePersonTagCrossRefs(person.id)
    }

    // Task
    override fun getTasks(): Flow<List<Task>> =
        taskDao.getTasks().map { list -> list.map { it.toDomain() } }

    override fun getTasksByBusiness(businessId: Long): Flow<List<Task>> =
        taskDao.getTasksByBusiness(businessId).map { list -> list.map { it.toDomain() } }

    override fun getTasksByPerson(personId: Long): Flow<List<Task>> =
        taskDao.getTasksByPerson(personId).map { list -> list.map { it.toDomain() } }

    override fun getTaskById(id: Long): Flow<Task?> =
        taskDao.getTaskById(id).map { it?.toDomain() }

    override suspend fun insertTask(task: Task): Long {
        val taskId = taskDao.insertTask(task.toEntity())
        task.tags.forEach { tag ->
            taskDao.insertTaskTagCrossRef(com.treceniovin.jfccodingchallenge.data.local.entity.TaskTagCrossRef(taskId, tag.id))
        }
        return taskId
    }

    override suspend fun updateTask(task: Task) {
        taskDao.updateTask(task.toEntity())
        taskDao.deleteTaskTagCrossRefs(task.id)
        task.tags.forEach { tag ->
            taskDao.insertTaskTagCrossRef(com.treceniovin.jfccodingchallenge.data.local.entity.TaskTagCrossRef(task.id, tag.id))
        }
    }

    override suspend fun deleteTask(task: Task) {
        taskDao.deleteTask(task.toEntity())
        taskDao.deleteTaskTagCrossRefs(task.id)
    }

    // Category
    override fun getCategories(): Flow<List<Category>> =
        categoryDao.getCategories().map { list -> list.map { it.toDomain() } }

    override suspend fun insertCategory(category: Category): Long =
        categoryDao.insertCategory(category.toEntity())

    override suspend fun deleteCategory(category: Category) =
        categoryDao.deleteCategory(category.toEntity())

    // Tag
    override fun getTags(): Flow<List<Tag>> =
        tagDao.getTags().map { list -> list.map { it.toDomain() } }

    override suspend fun insertTag(tag: Tag): Long =
        tagDao.insertTag(tag.toEntity())

    override suspend fun deleteTag(tag: Tag) =
        tagDao.deleteTag(tag.toEntity())

    override suspend fun cleanupData() {
        // No-op - cleanup logic removed to avoid data corruption
    }
}
