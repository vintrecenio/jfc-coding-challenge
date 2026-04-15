package com.treceniovin.jfccodingchallenge.domain.model

data class Person(
    val id: Long = 0,
    val firstName: String,
    val lastName: String,
    val email: String,
    val phoneNumber: String,
    val businessId: Long?,
    val tags: List<Tag> = emptyList()
) {
    val fullName: String get() = if (firstName.isBlank() && lastName.isBlank()) "Unnamed Person" else "$firstName $lastName".trim()
}
