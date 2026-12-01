package com.uteq.software.appsupabase_guia_2.adapters

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.ImageView
import android.widget.TextView
import com.uteq.software.appsupabase_guia_2.R
import com.uteq.software.appsupabase_guia_2.models.VideoYoutube
import com.uteq.software.appsupabase_guia_2.utils.UiUtils

class VideoAdapter(context: Context, videos: List<VideoYoutube>) :
    ArrayAdapter<VideoYoutube>(context, 0, videos) {

    private class ViewHolder(vista: View) {
        val imagen: ImageView = vista.findViewById(R.id.imgVideo)
        val titulo: TextView = vista.findViewById(R.id.txtTitulo)
        val fecha: TextView = vista.findViewById(R.id.txtFecha)
        val enlace: TextView = vista.findViewById(R.id.txtEnlace)
    }

    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
        val vista = convertView ?: LayoutInflater.from(context)
            .inflate(R.layout.item_video, parent, false)
            .also { it.tag = ViewHolder(it) }
        val holder = vista.tag as ViewHolder
        val video = getItem(position) ?: return vista

        holder.titulo.text = video.titulo.orEmpty()
        holder.fecha.text = UiUtils.formatearFecha(video.fechaPublicacion)
        UiUtils.cargarImagen(holder.imagen, video.imagen)

        // El enlace y la portada abren el video
        val abrirVideo = View.OnClickListener { UiUtils.abrirEnlace(context, video.url) }
        holder.enlace.setOnClickListener(abrirVideo)
        holder.imagen.setOnClickListener(abrirVideo)
        return vista
    }
}
