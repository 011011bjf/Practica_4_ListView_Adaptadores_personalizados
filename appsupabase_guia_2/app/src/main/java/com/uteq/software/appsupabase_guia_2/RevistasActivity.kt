package com.uteq.software.appsupabase_guia_2

import android.widget.ListAdapter
import com.uteq.software.appsupabase_guia_2.adapters.RevistaAdapter
import com.uteq.software.appsupabase_guia_2.data.SupabaseManager
import com.uteq.software.appsupabase_guia_2.models.Revista
import io.github.jan.supabase.postgrest.from
import io.github.jan.supabase.postgrest.query.Order

/** Últimas 10 ediciones de la revista, ordenadas por año y mes descendente. */
class RevistasActivity : BaseListaActivity<Revista>() {

    override val tituloPantalla = "Revista mensual UTEQ"

    override suspend fun consultar(): List<Revista> =
        SupabaseManager.client.from("revistas")
            .select {
                order("anio", Order.DESCENDING)
                order("mes", Order.DESCENDING)
                limit(10)
            }
            .decodeList<Revista>()

    override fun crearAdaptador(items: List<Revista>): ListAdapter =
        RevistaAdapter(this, items)
}
