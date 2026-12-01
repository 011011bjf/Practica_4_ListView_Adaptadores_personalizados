package com.uteq.software.appsupabase_guia_2

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MenuActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_menu)

        val raiz = findViewById<View>(R.id.main)
        val base = raiz.paddingLeft // padding definido en el XML (24dp)
        ViewCompat.setOnApplyWindowInsetsListener(raiz) { v, insets ->
            val barras = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(
                base + barras.left, base + barras.top,
                base + barras.right, base + barras.bottom
            )
            insets
        }

        abrirAlPulsar(R.id.btnNoticias, NoticiasActivity::class.java)
        abrirAlPulsar(R.id.btnVideos, VideosActivity::class.java)
        abrirAlPulsar(R.id.btnRevistas, RevistasActivity::class.java)
        abrirAlPulsar(R.id.btnAlumnos, MainActivity::class.java)
    }

    private fun abrirAlPulsar(idBoton: Int, destino: Class<*>) {
        findViewById<View>(idBoton).setOnClickListener {
            startActivity(Intent(this, destino))
        }
    }
}
