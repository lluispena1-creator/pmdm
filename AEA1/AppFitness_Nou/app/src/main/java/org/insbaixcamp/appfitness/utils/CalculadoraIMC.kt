package org.insbaixcamp.appfitness.utils

import kotlin.math.round

class CalculadoraIMC {
    companion object {

        /**
         * @Test
         */
        fun calcularImc(pes: Double, alçada: Int): Double {
            val alçadaMetres = alçada.toDouble() / 100
            //round(pes / (alçadaMetres * alçadaMetres))

            return round(pes / (alçadaMetres * alçadaMetres))
        }
    }
}