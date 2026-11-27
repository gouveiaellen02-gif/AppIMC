package br.edu.fatecpg.appimc

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class ImcCalculatorTest {

    @Test
    fun calcularImc_valoresValidos_retornaImcCorreto() {
        val imc = ImcCalculator.calcularImc(pesoKg = 70f, alturaM = 1.75f)
        assertEquals(22.857f, imc, 0.01f)
    }

    @Test(expected = IllegalArgumentException::class)
    fun calcularImc_alturaZero_lancaExcecao() {
        ImcCalculator.calcularImc(pesoKg = 70f, alturaM = 0f)
    }

    @Test(expected = IllegalArgumentException::class)
    fun calcularImc_pesoNegativo_lancaExcecao() {
        ImcCalculator.calcularImc(pesoKg = -10f, alturaM = 1.75f)
    }

    @Test
    fun classificar_todasAsFaixas_incluindoLimites() {
        assertEquals(ImcClassificacao.ABAIXO_DO_PESO, ImcCalculator.classificar(18.49f))
        assertEquals(ImcClassificacao.PESO_IDEAL, ImcCalculator.classificar(18.5f))
        assertEquals(ImcClassificacao.PESO_IDEAL, ImcCalculator.classificar(24.95f))
        assertEquals(ImcClassificacao.SOBREPESO, ImcCalculator.classificar(25.0f))
        assertEquals(ImcClassificacao.SOBREPESO, ImcCalculator.classificar(29.95f))
        assertEquals(ImcClassificacao.OBESIDADE, ImcCalculator.classificar(30.0f))
    }

    @Test
    fun parseNumero_aceitaPontoEVirgula() {
        assertEquals(70.5f, ImcCalculator.parseNumero("70.5")!!, 0.001f)
        assertEquals(70.5f, ImcCalculator.parseNumero(" 70,5 ")!!, 0.001f)
        assertNull(ImcCalculator.parseNumero("abc"))
        assertNull(ImcCalculator.parseNumero(""))
    }
}
