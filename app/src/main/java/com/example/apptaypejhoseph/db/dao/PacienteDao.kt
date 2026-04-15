package com.example.apptaypejhoseph.db.dao

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.apptaypejhoseph.db.entity.PacienteEntity

@Dao
interface PacienteDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    fun insertar(paciente: PacienteEntity)

    @Query("DELETE FROM tbljhoseph")
    fun eliminarTodo()

    @Query("SELECT * FROM tbljhoseph LIMIT 1")
    fun obtener(): LiveData<PacienteEntity?>
}