package com.uteq.software.appsupabase_guia_2

import android.widget.ListAdapter
import com.uteq.software.appsupabase_guia_2.adapters.VideoAdapter
import com.uteq.software.appsupabase_guia_2.data.SupabaseManager
import com.uteq.software.appsupabase_guia_2.models.VideoYoutube
import io.github.jan.supabase.postgrest.from
import io.github.jan.supabase.postgrest.query.Order

/** Últimos 10 videos de resúmenes semanales, del más reciente al más antiguo. */
class VideosActivity : BaseListaActivity<VideoYoutube>() {

    override val tituloPantalla = "Resúmenes semanales UTEQ"

    override suspend fun consultar(): List<VideoYoutube> =
        SupabaseManager.client.from("videos_youtube")
            .select {
                order("fecha_publicacion", Order.DESCENDING)
                limit(10)
            }
            .decodeList<VideoYoutube>()

    override fun crearAdaptador(items: List<VideoYoutube>): ListAdapter =
        VideoAdapter(this, items)
}
