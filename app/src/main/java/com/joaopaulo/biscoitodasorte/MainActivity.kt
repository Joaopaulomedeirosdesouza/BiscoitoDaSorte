package com.joaopaulo.biscoitodasorte

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)






        val textoFrase = findViewById<TextView>(R.id.txtFrase)
        val botaoQuebrar = findViewById<Button>(R.id.btnQuebrar)


        val frases = listOf(
            "A sorte favorece os audazes.",
            "O aprendizado é como o horizonte: não há limites.",
            "Não compense na ira o que lhe falta na razão.",
            "A maior barreira para o sucesso é o medo do fracasso.",
            "Deixe de lado as preocupações e seja feliz.",
            "O realizador controla o vento, o pessimista espera que ele mude.",
            "Você é do tamanho do seu sonho.",
            "Nós somos o que repetidamente fazemos.",
            "Acredite em milagres, mas não dependa deles.",
            "O defeito é tal qual a morte: não tem cura."
        )


        botaoQuebrar.setOnClickListener {

            val fraseSorteada = frases.random()


            textoFrase.text = fraseSorteada
        }
    }
}