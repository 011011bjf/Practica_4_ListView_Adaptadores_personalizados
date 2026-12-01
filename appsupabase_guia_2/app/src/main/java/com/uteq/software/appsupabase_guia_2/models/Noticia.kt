package com.uteq.software.appsupabase_guia_2.models

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.JsonPrimitive
import kotlinx.serialization.json.contentOrNull

/** Tabla public.noticias */
@Serializable
data class Noticia(
    val id: Long,
    val titulo: String? = null,
    val categoria: String? = null,
    @SerialName("fecha_publicacion") val fechaPublicacion: String? = null,
    val url: String? = null,
    val imagen: String? = null,
    @SerialName("datos_api") val datosApi: JsonElement? = null
) {
    /** Color de la categoría (ej. "#CA9E12") tomado de datos_api.objCategoriaNotc.gtColorIdentf. */
    val colorCategoria: String?
        get() {
            val categoriaObj = (datosApi as? JsonObject)?.get("objCategoriaNotc") as? JsonObject
            return (categoriaObj?.get("gtColorIdentf") as? JsonPrimitive)?.contentOrNull
        }
}
