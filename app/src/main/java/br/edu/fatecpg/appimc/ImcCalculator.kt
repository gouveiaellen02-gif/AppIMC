package br.edu.fatecpg.appimc

enum class ImcClassificacao(val label: String, val mensagem: String) {
    ABAIXO_DO_PESO("Abaixo do peso", "Você está abaixo do peso."),
    PESO_IDEAL("Peso ideal", "Você está com peso ideal."),
    SOBREPESO("Sobrepeso", "Você está com sobrepeso."),
    OBESIDADE("Obesidade", "Você está com obesidade.")
}

object ImcCalculator {

    fun parseNumero(texto: String): Float? {
        val valor = texto.trim().replace(',', '.').toFloatOrNull() ?: return null
        return if (valor.isFinite()) valor else null
    }

    fun calcularImc(pesoKg: Float, alturaM: Float): Float {
        require(pesoKg > 0f) { "Peso deve ser maior que zero" }
        require(alturaM > 0f) { "Altura deve ser maior que zero" }
        return pesoKg / (alturaM * alturaM)
    }

    fun classificar(imc: Float): ImcClassificacao {
        return when {
            imc < 18.5f -> ImcClassificacao.ABAIXO_DO_PESO
            imc < 25.0f -> ImcClassificacao.PESO_IDEAL
            imc < 30.0f -> ImcClassificacao.SOBREPESO
            else -> ImcClassificacao.OBESIDADE
        }
    }
}
