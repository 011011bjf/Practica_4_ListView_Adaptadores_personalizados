package com.uteq.software.appsupabase_guia_2.adapters

import android.content.Context
import android.graphics.Color
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.ImageView
import android.widget.TextView
import androidx.core.content.ContextCompat
import com.uteq.software.appsupabase_guia_2.R
import com.uteq.software.appsupabase_guia_2.models.Noticia
import com.uteq.software.appsupabase_guia_2.utils.UiUtils

class NoticiaAdapter(context: Context, noticias: List<Noticia>) :
    ArrayAdapter<Noticia>(context, 0, noticias) {

    private class ViewHolder(vista: View) {
        val imagen: ImageView = vista.findViewById(R.id.imgNoticia)
        val categoria: TextView = vista.findViewById(R.id.txtCategoria)
        val titulo: TextView = vista.findViewById(R.id.txtTitulo)
        val fecha: TextView = vista.findViewById(R.id.txtFecha)
        val enlace: TextView = vista.findViewById(R.id.txtEnlace)
    }

    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
        val vista = convertView ?: LayoutInflater.from(context)
            .inflate(R.layout.item_noticia, parent, false)
            .also { it.tag = ViewHolder(it) }
        val holder = vista.tag as ViewHolder
        val noticia = getItem(position) ?: return vista

        holder.categoria.text = noticia.categoria.orEmpty().trim().ifBlank { "General" }
        holder.categoria.setBackgroundColor(colorCategoria(noticia.colorCategoria))
        holder.titulo.text = noticia.titulo.orEmpty().trim()
        holder.fecha.text = UiUtils.formatearFecha(noticia.fechaPublicacion)
        UiUtils.cargarImagen(holder.imagen, noticia.imagen)
        holder.enlace.setOnClickListener { UiUtils.abrirEnlace(context, noticia.url) }
        return vista
    }

    /** Color de la categoría si es válido; si no, el verde institucional. */
    private fun colorCategoria(hex: String?): Int =
        try {
            Color.parseColor(hex ?: "")
        } catch (e: IllegalArgumentException) {
            ContextCompat.getColor(context, R.color.uteq_verde)
        }
}
