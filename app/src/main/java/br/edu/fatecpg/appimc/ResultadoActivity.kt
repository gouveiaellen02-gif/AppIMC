package br.edu.fatecpg.appimc

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import br.edu.fatecpg.appimc.databinding.ActivityResultadoBinding
import java.util.Locale

class ResultadoActivity : AppCompatActivity() {

    private lateinit var binding: ActivityResultadoBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityResultadoBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val peso = intent.getFloatExtra(EXTRA_PESO, 0f)
        val altura = intent.getFloatExtra(EXTRA_ALTURA, 0f)

        if (peso <= 0f || altura <= 0f) {
            finish()
            return
        }

        val imc = ImcCalculator.calcularImc(peso, altura)
        val classificacao = ImcCalculator.classificar(imc)

        binding.tvImc.text = String.format(Locale.forLanguageTag("pt-BR"), "%.2f", imc)
        binding.tvClassificacao.text = classificacao.mensagem
        binding.tvClassificacao.setTextColor(ContextCompat.getColor(this, corParaClassificacao(classificacao)))

        binding.btnVoltar.setOnClickListener {
            finish()
        }
    }

    private fun corParaClassificacao(classificacao: ImcClassificacao): Int {
        return when (classificacao) {
            ImcClassificacao.ABAIXO_DO_PESO -> R.color.imc_abaixo
            ImcClassificacao.PESO_IDEAL -> R.color.imc_ideal
            ImcClassificacao.SOBREPESO -> R.color.imc_sobrepeso
            ImcClassificacao.OBESIDADE -> R.color.imc_obesidade
        }
    }

    companion object {
        const val EXTRA_PESO = "EXTRA_PESO"
        const val EXTRA_ALTURA = "EXTRA_ALTURA"
    }
}
