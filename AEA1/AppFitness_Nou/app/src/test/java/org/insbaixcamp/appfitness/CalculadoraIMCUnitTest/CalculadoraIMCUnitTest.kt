package org.insbaixcamp.appfitness.CalculadoraIMCUnitTest

import junit.framework.TestCase.assertEquals
import org.insbaixcamp.appfitness.utils.CalculadoraIMC
import org.junit.Test

class CalculadoraIMCUnitTest() {

    @Test
    fun testCalcularIMC_ValorsStandard() {
        val pes = 70.0
        val alçada = 170
        val imc = CalculadoraIMC.calcularImc(pes, alçada)
        assertEquals(24.22, imc, 0.01)
    }

    @Test
    fun testCalcularIMC_AlçadaBaixa() {
        val pes = 70.0
        val alçada = 100
        val imc = CalculadoraIMC.calcularImc(pes, alçada)
        assertEquals(70.0, imc, 0.01)
    }

    @Test
    fun testCalcularIMC_AlçadaAlta() {
        val pes = 70.0
        val alçada = 250
        val imc = CalculadoraIMC.calcularImc(pes, alçada)
        assertEquals(11.2, imc, 0.01)
    }

    @Test
    fun testCalcularIMC_PesVariat() {
        // Pes de 60 kg i alçada de 170 cm -> 20.76
        val imc1 = CalculadoraIMC.calcularImc(60.0, 170)
        assertEquals(20.76, imc1, 0.01)

        // Pes de 85 kg i alçada de 180 cm -> 26.23
        val imc2 = CalculadoraIMC.calcularImc(85.0, 180)
        assertEquals(26.23, imc2, 0.01)
    }

    @Test
    fun testCalcularIMC_PesZero() {
        val imc = CalculadoraIMC.calcularImc(0.0, 170)
        assertEquals(0.0, imc, 0.0)
    }

    @Test
    fun testCalcularIMC_AlçadaZeroOInvalida() {
        // Alçada 0 o negativa no ha de provocar divisió per zero (divisió per 0 torna 0.0)
        val imcZero = CalculadoraIMC.calcularImc(70.0, 0)
        assertEquals(0.0, imcZero, 0.0)

        val imcNegatiu = CalculadoraIMC.calcularImc(70.0, -170)
        assertEquals(0.0, imcNegatiu, 0.0)
    }

    @Test
    fun testCalcularIMC_PesNegatiu() {
        val imc = CalculadoraIMC.calcularImc(-70.0, 170)
        assertEquals(0.0, imc, 0.0)
    }

    @Test
    fun calcularIMC_pes80Alcada200_retorna20() {
        // Arrange: prepara les dades
        val pes = 80.0
        val alcada = 200

        // Act: executa la funció
        val resultat = CalculadoraIMC.calcularImc(pes, alcada)

        // Assert: comprova el resultat
        assertEquals(20.0, resultat, 0.000001)
    }

    // --- Activitat 2: Exercici autònom (U01 - U05) ---

    @Test
    fun calcularIMC_u01Pes72Coma5Alcada175_retorna23Coma67() {
        // Arrange
        val pes = 72.5
        val alcada = 175

        // Act
        val resultat = CalculadoraIMC.calcularImc(pes, alcada)

        // Assert
        assertEquals(23.67, resultat, 0.000001)
    }

    @Test
    fun calcularIMC_u02Pes65Alcada173_retorna21Coma72() {
        // Arrange
        val pes = 65.0
        val alcada = 173

        // Act
        val resultat = CalculadoraIMC.calcularImc(pes, alcada)

        // Assert
        assertEquals(21.72, resultat, 0.000001)
    }

    @Test
    fun calcularIMC_u03Pes1Alcada1_retorna10000() {
        // Arrange
        val pes = 1.0
        val alcada = 1

        // Act
        val resultat = CalculadoraIMC.calcularImc(pes, alcada)

        // Assert
        assertEquals(10000.0, resultat, 0.000001)
    }

    @Test
    fun calcularIMC_u04Pes0Alcada0_retorna0() {
        // Arrange
        val pes = 0.0
        val alcada = 0

        // Act
        val resultat = CalculadoraIMC.calcularImc(pes, alcada)

        // Assert
        assertEquals(0.0, resultat, 0.000001)
    }

    @Test
    fun calcularIMC_u05PesNegatiuPròximAZeroAlcada180_retorna0() {
        // Arrange
        val pes = -0.01
        val alcada = 180

        // Act
        val resultat = CalculadoraIMC.calcularImc(pes, alcada)

        // Assert
        assertEquals(0.0, resultat, 0.000001)
    }
}