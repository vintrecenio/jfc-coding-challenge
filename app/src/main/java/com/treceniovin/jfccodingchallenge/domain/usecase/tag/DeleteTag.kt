package com.treceniovin.jfccodingchallenge.domain.usecase.tag

import com.treceniovin.jfccodingchallenge.domain.model.Tag
import com.treceniovin.jfccodingchallenge.domain.repository.JFCRepository

class DeleteTag(private val repository: JFCRepository) {
    suspend operator fun invoke(tag: Tag) = repository.deleteTag(tag)
}
