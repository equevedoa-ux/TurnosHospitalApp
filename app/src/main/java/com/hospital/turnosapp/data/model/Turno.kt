package com.hospital.turnosapp.data.model

data class Turno(
    val id: String,
    val especialidad: String,
    val medico: String,
    val consultorio: String,
    val hora: String,
    val estado: String
)
