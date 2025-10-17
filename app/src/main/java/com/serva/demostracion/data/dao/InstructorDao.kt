package com.serva.demostracion.data.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import com.serva.demostracion.data.model.Instructor
import kotlinx.coroutines.flow.Flow

@Dao
interface InstructorDao {

    @Insert
    suspend fun insert(instructor: Instructor): Long

    @Query("SELECT * FROM instructor ORDER BY apellido ASC")
    fun getAllInstructors(): Flow<List<Instructor>>


    @Delete
    suspend fun delete(instructor: Instructor)

    @Query("DELETE FROM instructor")
    suspend fun deleteAll()
}
