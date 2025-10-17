package com.serva.demostracion.repository

import com.serva.demostracion.data.dao.InstructorDao
import com.serva.demostracion.data.model.Instructor
import kotlinx.coroutines.flow.Flow

class InstructorRepository(private val dao: InstructorDao) {

    suspend fun insert(instructor: Instructor): Long = dao.insert(instructor)

    suspend fun delete(instructor: Instructor) = dao.delete(instructor)

    fun getAll(): Flow<List<Instructor>> = dao.getAllInstructors()
}
