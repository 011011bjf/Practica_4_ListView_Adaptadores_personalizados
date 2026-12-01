package com.uteq.software.appsupabase_guia_2

import android.os.Bundle
import android.view.View
import android.widget.ImageView
import android.widget.ListView
import android.widget.SimpleAdapter
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import com.bumptech.glide.Glide
import com.google.android.material.textfield.MaterialAutoCompleteTextView
import com.uteq.software.appsupabase_guia_2.data.SupabaseManager
import com.uteq.software.appsupabase_guia_2.models.Alumno
import com.uteq.software.appsupabase_guia_2.models.Materia
import com.uteq.software.appsupabase_guia_2.utils.SupabaseErrorHandler
import io.github.jan.supabase.exceptions.RestException
import io.github.jan.supabase.postgrest.from
import io.github.jan.supabase.postgrest.query.Order
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        // Edge-to-edge (requiere que el ScrollView tenga id @+id/main en el XML)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById<View>(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // Paso 4: capturar la selección del nivel
        val listaNiveles = findViewById<MaterialAutoCompleteTextView>(R.id.listaNiveles)
        listaNiveles.setOnItemClickListener { _, _, position, _ ->
            cargarMaterias(position + 1)
        }

        // Paso 11: evento de selección
        val lvAlumnos = findViewById<ListView>(R.id.lvAlumnos)
        lvAlumnos.setOnItemClickListener { parent, _, position, _ ->
            val alumno = parent.getItemAtPosition(position) as? Map<*, *>
                ?: return@setOnItemClickListener
            Toast.makeText(
                this, "Item seleccionado: ${alumno["nombres"]}",
                Toast.LENGTH_SHORT
            ).show()
        }

        cargarAlumnos()
    }

    // Paso 7 (9.1): consulta filtrada por parámetro nivel
    private fun cargarMaterias(nivel: Int) {
        lifecycleScope.launch {
            val selector = findViewById<MaterialAutoCompleteTextView>(
                R.id.listaMaterias
            )
            selector.setText("")
            selector.setSimpleItems(emptyArray<String>())
            try {
                val materias = SupabaseManager.client.from("materias")
                    .select {
                        filter { eq("nivel", nivel) }
                        order("nombre", Order.ASCENDING)
                    }
                    .decodeList<Materia>()
                selector.setSimpleItems(
                    materias.map { it.nombre.orEmpty() }.toTypedArray()
                )
            } catch (e: RestException) {
                SupabaseErrorHandler.show(this@MainActivity, e)
            }
        }
    }

    // Paso 10 (12.2): cargar alumnos con SimpleAdapter
    private fun cargarAlumnos() {
        lifecycleScope.launch {
            try {
                val alumnos = SupabaseManager.client.from("alumnos")
                    .select { order("nombres", Order.ASCENDING) }
                    .decodeList<Alumno>()
                val datos = alumnos.map {
                    mapOf(
                        "id" to it.id,
                        "nombres" to it.nombres.orEmpty(),
                        "correo" to it.correo.orEmpty(),
                        "telefono" to it.telefono.orEmpty(),
                        "foto" to it.foto.orEmpty()
                    )
                }
                val adapter = SimpleAdapter(
                    this@MainActivity, datos, R.layout.item_alumno,
                    arrayOf("nombres", "correo", "telefono", "foto"),
                    intArrayOf(
                        R.id.txtNombre, R.id.txtCorreo, R.id.txtTelefono, R.id.imgFoto
                    )
                )
                // La foto es una URL: SimpleAdapter no la carga solo, se usa Glide
                adapter.viewBinder = SimpleAdapter.ViewBinder { view, data, _ ->
                    if (view is ImageView) {
                        Glide.with(view)
                            .load((data as? String)?.ifBlank { null })
                            .placeholder(android.R.drawable.ic_menu_gallery)
                            .error(android.R.drawable.ic_menu_gallery)
                            .centerCrop()
                            .into(view)
                        true
                    } else {
                        false
                    }
                }
                findViewById<ListView>(R.id.lvAlumnos).adapter = adapter
            } catch (e: RestException) {
                SupabaseErrorHandler.show(this@MainActivity, e)
            }
        }
    }
}
