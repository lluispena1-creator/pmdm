package org.insbaixcamp.appfitness.CalculadoraIMCUnitTest;

import androidx.compose.ui.unit.Constraints.Companion.Infinity
import junit.framework.TestCase.assertEquals
import org.insbaixcamp.appfitness.utils.CalculadoraIMC
import org.junit.Test;


class CalculadoraIMCUnitTest() {

    @Test
    fun testCalcularImc() {
        var pes = 70.0
        var alçada = 170
        var imc = CalculadoraIMC.calcularImc(pes, alçada)
        assertEquals(24.22, imc, 0.01)
    }

    @Test
    fun testCalcularImc2() {
        var pes = 70.0
        var alçada = 100
        var imc = CalculadoraIMC.calcularImc(pes, alçada)
        assertEquals(18.52, imc, 0.01)
    }

    @Test
    fun testCalcularImc3() {
        var pes = 70.0
        var alçada = 250
        var imc = CalculadoraIMC.calcularImc(pes, alçada)
        assertEquals(18.52, imc, 0.01)
    }
}
