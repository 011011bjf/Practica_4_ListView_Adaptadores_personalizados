package com.uteq.software.appsupabase_guia_2.models

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/** Tabla public.videos_tiktok */
@Serializable
data class VideoTiktok(
    val id: Long,
    val titulo: String? = null,
    @SerialName("fecha_publicacion") val fechaPublicacion: String? = null,
    val url: String? = null,
    val imagen: String? = null,
    @SerialName("datos_api") val datosApi: JsonElement? = null
)
