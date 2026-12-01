package com.uteq.software.appsupabase_guia_2

import android.widget.ListAdapter
import com.uteq.software.appsupabase_guia_2.adapters.NoticiaAdapter
import com.uteq.software.appsupabase_guia_2.data.SupabaseManager
import com.uteq.software.appsupabase_guia_2.models.Noticia
import io.github.jan.supabase.postgrest.from
import io.github.jan.supabase.postgrest.query.Order

/** Últimas 10 noticias, de la más reciente a la más antigua. */
class NoticiasActivity : BaseListaActivity<Noticia>() {

    override val tituloPantalla = "Noticias UTEQ"

    override suspend fun consultar(): List<Noticia> =
        SupabaseManager.client.from("noticias")
            .select {
                order("fecha_publicacion", Order.DESCENDING)
                limit(10)
            }
            .decodeList<Noticia>()

    override fun crearAdaptador(items: List<Noticia>): ListAdapter =
        NoticiaAdapter(this, items)
}
