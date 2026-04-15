package com.treceniovin.jfccodingchallenge.data.local.dao

import androidx.room.*
import com.treceniovin.jfccodingchallenge.data.local.entity.*
import kotlinx.coroutines.flow.Flow

@Dao
interface BusinessDao {
    @Query("SELECT * FROM businesses")
    fun getBusinesses(): Flow<List<BusinessWithTags>>

    @Transaction
    @Query("SELECT * FROM businesses WHERE id = :id")
    fun getBusinessById(id: Long): Flow<BusinessWithTags?>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertBusiness(business: BusinessEntity): Long

    @Update
    suspend fun updateBusiness(business: BusinessEntity)

    @Delete
    suspend fun deleteBusiness(business: BusinessEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertBusinessTagCrossRef(crossRef: BusinessTagCrossRef)

    @Query("DELETE FROM businessTagCrossRef WHERE businessId = :businessId")
    suspend fun deleteBusinessTagCrossRefs(businessId: Long)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertBusinessCategoryCrossRef(crossRef: BusinessCategoryCrossRef)

    @Query("DELETE FROM businessCategoryCrossRef WHERE businessId = :businessId")
    suspend fun deleteBusinessCategoryCrossRefs(businessId: Long)
}

data class BusinessWithTags(
    @Embedded val business: BusinessEntity,
    @Relation(
        parentColumn = "id",
        entityColumn = "id",
        associateBy = Junction(BusinessTagCrossRef::class, parentColumn = "businessId", entityColumn = "tagId")
    )
    val tags: List<TagEntity> = emptyList(),
    @Relation(
        parentColumn = "id",
        entityColumn = "id",
        associateBy = Junction(BusinessCategoryCrossRef::class, parentColumn = "businessId", entityColumn = "categoryId")
    )
    val categories: List<CategoryEntity> = emptyList()
)
