package com.treceniovin.jfccodingchallenge.data.mapper

import com.treceniovin.jfccodingchallenge.data.local.dao.BusinessWithTags
import com.treceniovin.jfccodingchallenge.data.local.dao.PersonWithTags
import com.treceniovin.jfccodingchallenge.data.local.dao.TaskWithTags
import com.treceniovin.jfccodingchallenge.data.local.entity.*
import com.treceniovin.jfccodingchallenge.domain.model.*
import java.time.Instant
import java.time.LocalDateTime
import java.time.ZoneId

// Category
fun CategoryEntity.toDomain() = Category(id = id, name = name)
fun Category.toEntity() = CategoryEntity(id = id, name = name)

// Tag
fun TagEntity.toDomain() = Tag(id = id, name = name)
fun Tag.toEntity() = TagEntity(id = id, name = name)

// Business
fun BusinessWithTags.toDomain() = Business(
    id = business.id,
    name = business.name,
    description = business.description,
    categories = categories.map { it.toDomain() },
    tags = tags.map { it.toDomain() }
)

fun Business.toEntity() = BusinessEntity(
    id = id,
    name = name,
    description = description
)

// Person
fun PersonWithTags.toDomain() = Person(
    id = person.id,
    firstName = person.firstName,
    lastName = person.lastName,
    email = person.email,
    phoneNumber = person.phoneNumber,
    businessId = person.businessId,
    tags = tags.map { it.toDomain() }
)

fun Person.toEntity() = PersonEntity(
    id = id,
    firstName = firstName,
    lastName = lastName,
    email = email,
    phoneNumber = phoneNumber,
    businessId = businessId
)

// Task
fun TaskWithTags.toDomain() = Task(
    id = task.id,
    title = task.title,
    description = task.description,
    dueDate = task.dueDate?.let { LocalDateTime.ofInstant(Instant.ofEpochMilli(it), ZoneId.systemDefault()) },
    isCompleted = task.isCompleted,
    businessId = task.businessId,
    personId = task.personId,
    tags = tags.map { it.toDomain() }
)

fun Task.toEntity() = TaskEntity(
    id = id,
    title = title,
    description = description,
    dueDate = dueDate?.atZone(ZoneId.systemDefault())?.toInstant()?.toEpochMilli(),
    isCompleted = isCompleted,
    businessId = businessId,
    personId = personId
)
