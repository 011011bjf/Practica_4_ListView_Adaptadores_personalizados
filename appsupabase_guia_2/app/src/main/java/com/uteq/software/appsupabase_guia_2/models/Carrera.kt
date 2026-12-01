package com.uteq.software.appsupabase_guia_2.models

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/** Tabla public.carreras (facultad_codigo referencia a facultades.codigo) */
@Serializable
data class Carrera(
    val id: Long,
    val codigo: String? = null,
    val nombre: String? = null,
    @SerialName("facultad_codigo") val facultadCodigo: String? = null,
    val url: String? = null,
    val imagen: String? = null,
    @SerialName("datos_api") val datosApi: JsonElement? = null
)
