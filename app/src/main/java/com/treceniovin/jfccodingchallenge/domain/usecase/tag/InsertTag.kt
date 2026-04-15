package com.treceniovin.jfccodingchallenge.domain.usecase.tag

import com.treceniovin.jfccodingchallenge.domain.model.Tag
import com.treceniovin.jfccodingchallenge.domain.repository.JFCRepository

class InsertTag(private val repository: JFCRepository) {
    suspend operator fun invoke(tag: Tag): Long = repository.insertTag(tag)
}
