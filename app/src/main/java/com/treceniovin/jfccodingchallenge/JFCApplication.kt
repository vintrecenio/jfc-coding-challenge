package com.treceniovin.jfccodingchallenge

import android.app.Application
import com.treceniovin.jfccodingchallenge.domain.model.Category
import com.treceniovin.jfccodingchallenge.domain.model.Tag
import com.treceniovin.jfccodingchallenge.domain.repository.JFCRepository
import dagger.hilt.android.HiltAndroidApp
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltAndroidApp
class JFCApplication : Application() {

    @Inject
    lateinit var repository: JFCRepository

    override fun onCreate() {
        super.onCreate()
        // Pre-populate some data for the challenge
        CoroutineScope(Dispatchers.IO).launch {
            if (repository.getCategories().first().isEmpty()) {
                repository.insertCategory(Category(name = "Services"))
                repository.insertCategory(Category(name = "Retail"))
                repository.insertCategory(Category(name = "Technology"))
                repository.insertCategory(Category(name = "Health"))
            }
            if (repository.getTags().first().isEmpty()) {
                repository.insertTag(Tag(name = "Urgent"))
                repository.insertTag(Tag(name = "Follow-up"))
                repository.insertTag(Tag(name = "VIP"))
                repository.insertTag(Tag(name = "New"))
            }
        }
    }
}
