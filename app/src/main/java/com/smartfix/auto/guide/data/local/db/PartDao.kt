package com.smartfix.auto.guide.data.local.db

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.smartfix.auto.guide.data.local.entity.PartEntity

@Dao
interface PartDao {

    @Query("SELECT * FROM parts WHERE partId = :partId")
    suspend fun getPartById(partId: String): PartEntity?

    @Query("SELECT * FROM parts")
    suspend fun getAllParts(): List<PartEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertPart(part: PartEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertParts(parts: List<PartEntity>)
}
