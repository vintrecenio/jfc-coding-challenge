package com.treceniovin.jfccodingchallenge.di

import android.app.Application
import androidx.room.Room
import com.treceniovin.jfccodingchallenge.data.local.JFCDatabase
import com.treceniovin.jfccodingchallenge.data.repository.JFCRepositoryImpl
import com.treceniovin.jfccodingchallenge.domain.repository.JFCRepository
import com.treceniovin.jfccodingchallenge.domain.usecase.business.*
import com.treceniovin.jfccodingchallenge.domain.usecase.category.DeleteCategory
import com.treceniovin.jfccodingchallenge.domain.usecase.category.GetCategories
import com.treceniovin.jfccodingchallenge.domain.usecase.category.InsertCategory
import com.treceniovin.jfccodingchallenge.domain.usecase.person.*
import com.treceniovin.jfccodingchallenge.domain.usecase.tag.DeleteTag
import com.treceniovin.jfccodingchallenge.domain.usecase.tag.GetTags
import com.treceniovin.jfccodingchallenge.domain.usecase.tag.InsertTag
import com.treceniovin.jfccodingchallenge.domain.usecase.task.*
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    fun provideJFCDatabase(app: Application): JFCDatabase {
        return Room.databaseBuilder(
            app,
            JFCDatabase::class.java,
            JFCDatabase.DATABASE_NAME
        ).fallbackToDestructiveMigration()
            .build()
    }

    @Provides
    @Singleton
    fun provideJFCRepository(db: JFCDatabase): JFCRepository {
        return JFCRepositoryImpl(
            db.businessDao,
            db.personDao,
            db.taskDao,
            db.categoryDao,
            db.tagDao
        )
    }

    @Provides
    @Singleton
    fun provideBusinessUseCases(repository: JFCRepository): BusinessUseCases {
        return BusinessUseCases(
            getBusinesses = GetBusinesses(repository),
            getBusinessById = GetBusinessById(repository),
            insertBusiness = InsertBusiness(repository),
            updateBusiness = UpdateBusiness(repository),
            deleteBusiness = DeleteBusiness(repository)
        )
    }

    @Provides
    @Singleton
    fun providePersonUseCases(repository: JFCRepository): PersonUseCases {
        return PersonUseCases(
            getPeople = GetPeople(repository),
            getPeopleByBusiness = GetPeopleByBusiness(repository),
            getPersonById = GetPersonById(repository),
            insertPerson = InsertPerson(repository),
            updatePerson = UpdatePerson(repository),
            deletePerson = DeletePerson(repository)
        )
    }

    @Provides
    @Singleton
    fun provideTaskUseCases(repository: JFCRepository): TaskUseCases {
        return TaskUseCases(
            getTasks = GetTasks(repository),
            getTasksByBusiness = GetTasksByBusiness(repository),
            getTasksByPerson = GetTasksByPerson(repository),
            getTaskById = GetTaskById(repository),
            insertTask = InsertTask(repository),
            updateTask = UpdateTask(repository),
            deleteTask = DeleteTask(repository)
        )
    }
}

data class BusinessUseCases(
    val getBusinesses: GetBusinesses,
    val getBusinessById: GetBusinessById,
    val insertBusiness: InsertBusiness,
    val updateBusiness: UpdateBusiness,
    val deleteBusiness: DeleteBusiness
)

data class PersonUseCases(
    val getPeople: GetPeople,
    val getPeopleByBusiness: GetPeopleByBusiness,
    val getPersonById: GetPersonById,
    val insertPerson: InsertPerson,
    val updatePerson: UpdatePerson,
    val deletePerson: DeletePerson
)

data class TaskUseCases(
    val getTasks: GetTasks,
    val getTasksByBusiness: GetTasksByBusiness,
    val getTasksByPerson: GetTasksByPerson,
    val getTaskById: GetTaskById,
    val insertTask: InsertTask,
    val updateTask: UpdateTask,
    val deleteTask: DeleteTask
)
