package br.edu.fatecpg.appimc

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.core.widget.doAfterTextChanged
import br.edu.fatecpg.appimc.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.etPeso.doAfterTextChanged { binding.tilPeso.error = null }
        binding.etAltura.doAfterTextChanged { binding.tilAltura.error = null }

        binding.btnCalcular.setOnClickListener {
            val pesoTexto = binding.etPeso.text?.toString().orEmpty()
            val alturaTexto = binding.etAltura.text?.toString().orEmpty()

            val peso = validarCampo(
                texto = pesoTexto,
                vazioMsg = getString(R.string.erro_peso_vazio),
                invalidoMsg = getString(R.string.erro_peso_invalido),
                setError = { binding.tilPeso.error = it }
            )
            val altura = validarCampo(
                texto = alturaTexto,
                vazioMsg = getString(R.string.erro_altura_vazia),
                invalidoMsg = getString(R.string.erro_altura_invalida),
                setError = { binding.tilAltura.error = it }
            )

            if (peso != null && altura != null) {
                val intent = Intent(this, ResultadoActivity::class.java).apply {
                    putExtra(ResultadoActivity.EXTRA_PESO, peso)
                    putExtra(ResultadoActivity.EXTRA_ALTURA, altura)
                }
                startActivity(intent)
            }
        }
    }

    private fun validarCampo(
        texto: String,
        vazioMsg: String,
        invalidoMsg: String,
        setError: (String?) -> Unit
    ): Float? {
        if (texto.isBlank()) {
            setError(vazioMsg)
            return null
        }
        val valor = ImcCalculator.parseNumero(texto)
        if (valor == null || valor <= 0f) {
            setError(invalidoMsg)
            return null
        }
        setError(null)
        return valor
    }
}
