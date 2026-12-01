package com.uteq.software.appsupabase_guia_2.adapters

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.ImageView
import android.widget.TextView
import com.uteq.software.appsupabase_guia_2.R
import com.uteq.software.appsupabase_guia_2.models.Revista
import com.uteq.software.appsupabase_guia_2.utils.UiUtils

class RevistaAdapter(context: Context, revistas: List<Revista>) :
    ArrayAdapter<Revista>(context, 0, revistas) {

    private class ViewHolder(vista: View) {
        val portada: ImageView = vista.findViewById(R.id.imgRevista)
        val titulo: TextView = vista.findViewById(R.id.txtTitulo)
        val anio: TextView = vista.findViewById(R.id.txtAnio)
        val mes: TextView = vista.findViewById(R.id.txtMes)
        val enlace: TextView = vista.findViewById(R.id.txtEnlace)
    }

    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
        val vista = convertView ?: LayoutInflater.from(context)
            .inflate(R.layout.item_revista, parent, false)
            .also { it.tag = ViewHolder(it) }
        val holder = vista.tag as ViewHolder
        val revista = getItem(position) ?: return vista

        holder.titulo.text = revista.titulo.orEmpty()
        holder.anio.text = "Año: ${revista.anio ?: "-"}"
        holder.mes.text = "Mes: ${UiUtils.nombreMes(revista.mes)}"
        UiUtils.cargarImagen(holder.portada, revista.imagen)
        holder.enlace.setOnClickListener { UiUtils.abrirEnlace(context, revista.url) }
        return vista
    }
}
