package com.hospital.turnosapp

import com.hospital.turnosapp.ui.turnos.TurnoViewModel
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Test

class TurnoViewModelTest {
    @Test
    fun testCargarTurnos() {
        val viewModel = TurnoViewModel()
        viewModel.cargarTurnosDelPaciente("12345")
        assertNotNull(viewModel.listaTurnos)
    }
}
