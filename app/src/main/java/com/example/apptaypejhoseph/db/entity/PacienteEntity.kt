package com.example.apptaypejhoseph.db.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "tbljhoseph")
data class PacienteEntity(
    @PrimaryKey
    val codpaciente: String,
    val password: String,
    val nombreapellido: String,
    val celular: String
)