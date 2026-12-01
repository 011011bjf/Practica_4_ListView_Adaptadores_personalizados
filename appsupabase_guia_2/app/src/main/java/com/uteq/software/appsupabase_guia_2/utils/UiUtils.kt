package com.uteq.software.appsupabase_guia_2.utils

import android.content.ActivityNotFoundException
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.widget.ImageView
import android.widget.Toast
import com.bumptech.glide.Glide
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.util.Locale

object UiUtils {

    private val MESES = arrayOf(
        "Enero", "Febrero", "Marzo", "Abril", "Mayo", "Junio",
        "Julio", "Agosto", "Septiembre", "Octubre", "Noviembre", "Diciembre"
    )

    private val FORMATO_FECHA: DateTimeFormatter =
        DateTimeFormatter.ofPattern("d 'de' MMMM 'de' yyyy", Locale.forLanguageTag("es-EC"))

    /** Abre la URL en el navegador (o en la app de YouTube si está instalada). */
    fun abrirEnlace(context: Context, url: String?) {
        if (url.isNullOrBlank()) {
            Toast.makeText(context, "Enlace no disponible", Toast.LENGTH_SHORT).show()
            return
        }
        try {
            context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(url.trim())))
        } catch (e: ActivityNotFoundException) {
            Toast.makeText(context, "No hay aplicación para abrir el enlace", Toast.LENGTH_SHORT)
                .show()
        }
    }

    /** "2026-11-30" -> "30 de noviembre de 2026". Si no se puede interpretar, devuelve el texto original. */
    fun formatearFecha(fechaIso: String?): String {
        if (fechaIso.isNullOrBlank()) return "Sin fecha"
        return try {
            LocalDate.parse(fechaIso.take(10)).format(FORMATO_FECHA)
        } catch (e: java.time.format.DateTimeParseException) {
            fechaIso
        }
    }

    /** Nombre del mes (1..12); "Sin mes" si el valor es nulo o está fuera de rango. */
    fun nombreMes(mes: Int?): String =
        if (mes != null && mes in 1..12) MESES[mes - 1] else "Sin mes"

    /** Carga la imagen con Glide; si la URL es vacía o falla, muestra un ícono por defecto. */
    fun cargarImagen(vista: ImageView, url: String?) {
        Glide.with(vista)
            .load(url?.ifBlank { null })
            .placeholder(android.R.drawable.ic_menu_gallery)
            .error(android.R.drawable.ic_menu_gallery)
            .centerCrop()
            .into(vista)
    }
}
