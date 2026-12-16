package com.lsb.calculaimc_compose.viewModel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableDoubleStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

class ImcViewModel: ViewModel() {
    var peso: String by mutableStateOf("")
        private set
    var altura: String by mutableStateOf("")
        private set
    var resultado: String by mutableStateOf("0,0")
        private set
    var resultadoDouble: Double by mutableDoubleStateOf(value = 0.0)



    fun calcularIMC() {
        val pesoValue = peso.toDoubleOrNull()
        val alturaValue = altura.toDoubleOrNull()

        if (pesoValue != null && alturaValue != null) {
            val imc = pesoValue / (alturaValue * alturaValue)
            resultado = "%.2f".format(imc)
            resultadoDouble = resultado.replace(',', '.').toDoubleOrNull() ?: 0.0
        }
    }

    fun limparTela() {
        peso = "";
        altura = "";
        resultado = "0.0"
        resultadoDouble = 0.0
    }

    fun onChangePeso(newPeso: String) {
        peso = newPeso
    }

    fun onChangeAltura(newAltura: String) {
        altura = newAltura
    }
}