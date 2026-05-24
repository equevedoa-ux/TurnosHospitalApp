package com.hospital.turnosapp.ui.turnos

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.hospital.turnosapp.data.model.Turno

class TurnoViewModel : ViewModel() {
    private val _listaTurnos = MutableLiveData<List<Turno>>()
    val listaTurnos: LiveData<List<Turno>> get() = _listaTurnos

    fun cargarTurnosDelPaciente(pacienteId: String) {
        val turnosSimulados = listOf(
            Turno("T-102", "Medicina General", "Dr. Camilo Andrés", "Consultorio 4", "08:30 AM", "En espera"),
            Turno("T-105", "Pediatría", "Dra. María Elena", "Consultorio 1", "10:15 AM", "En espera")
        )
        _listaTurnos.value = turnosSimulados
    }
}
