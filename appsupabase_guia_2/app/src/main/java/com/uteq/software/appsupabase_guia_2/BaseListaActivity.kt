package com.uteq.software.appsupabase_guia_2

import android.os.Bundle
import android.view.View
import android.widget.ListAdapter
import android.widget.ListView
import android.widget.ProgressBar
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.updatePadding
import androidx.lifecycle.lifecycleScope
import com.uteq.software.appsupabase_guia_2.utils.SupabaseErrorHandler
import io.github.jan.supabase.exceptions.RestException
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.launch

/**
 * Pantalla base para las listas: muestra un título, consulta Supabase y
 * entrega los datos a un adaptador personalizado.
 */
abstract class BaseListaActivity<T> : AppCompatActivity() {

    protected abstract val tituloPantalla: String

    protected abstract suspend fun consultar(): List<T>

    protected abstract fun crearAdaptador(items: List<T>): ListAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_lista)

        val titulo = findViewById<TextView>(R.id.txtTituloLista)
        titulo.text = tituloPantalla
        val paddingSuperior = titulo.paddingTop

        ViewCompat.setOnApplyWindowInsetsListener(findViewById<View>(R.id.main)) { v, insets ->
            val barras = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.updatePadding(left = barras.left, right = barras.right, bottom = barras.bottom)
            titulo.updatePadding(top = paddingSuperior + barras.top)
            insets
        }

        cargarDatos()
    }

    private fun cargarDatos() {
        val progreso = findViewById<ProgressBar>(R.id.progreso)
        val lista = findViewById<ListView>(R.id.lvLista)
        val vacio = findViewById<TextView>(R.id.txtVacio)

        lifecycleScope.launch {
            progreso.visibility = View.VISIBLE
            try {
                val items = consultar()
                lista.adapter = crearAdaptador(items)
                vacio.visibility = if (items.isEmpty()) View.VISIBLE else View.GONE
            } catch (e: CancellationException) {
                throw e
            } catch (e: RestException) {
                SupabaseErrorHandler.show(this@BaseListaActivity, e)
            } catch (e: Exception) {
                Toast.makeText(
                    this@BaseListaActivity,
                    "No se pudo cargar la información. Revise su conexión.",
                    Toast.LENGTH_LONG
                ).show()
            } finally {
                progreso.visibility = View.GONE
            }
        }
    }
}
