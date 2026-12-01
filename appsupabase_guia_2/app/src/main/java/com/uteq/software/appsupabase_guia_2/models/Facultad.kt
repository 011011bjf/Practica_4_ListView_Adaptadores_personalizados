package com.uteq.software.appsupabase_guia_2.models

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/** Tabla public.facultades */
@Serializable
data class Facultad(
    val id: Long,
    val codigo: String? = null,
    val nombre: String? = null,
    val url: String? = null,
    @SerialName("datos_api") val datosApi: JsonElement? = null
)
