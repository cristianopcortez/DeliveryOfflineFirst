package br.com.ccortez.deliveryofflinefirst.domain.repository

import br.com.ccortez.deliveryofflinefirst.domain.model.EntregaComProdutos
import br.com.ccortez.deliveryofflinefirst.domain.model.ResultadoConclusao
import kotlinx.coroutines.flow.Flow

/** Screen-facing read side. */
interface EntregaLeitura {
    /** Single Source of Truth: emits the full delivery list with items on every Room change. */
    fun observarTodas(): Flow<List<EntregaComProdutos>>
}

/** Use-case mutations shared by the UI buttons and the NLP handlers. */
interface EntregaComandos {
    /**
     * Concludes a delivery atomically. NEVER concludes when any item is unchecked
     * ([ResultadoConclusao.ITENS_PENDENTES]); the rule lives here so UI and NLP share it.
     */
    suspend fun concluirEntrega(id: String): ResultadoConclusao

    /** Updates the check flag of an individual item and puts its delivery back in the outbox. */
    suspend fun atualizarConferido(itemId: String, conferido: Boolean)
}

/** Background drain of the outbox. Consumed by the sync worker only. */
interface EntregaOutbox {
    /** Outbox payload: pending deliveries WITH their items, so the server receives the full state. */
    suspend fun listarPendentes(): List<EntregaComProdutos>

    /** Called only after the server ACK for [uuid]; the delivery stays pending until then. */
    suspend fun marcarSincronizadaPorUuid(uuid: String)
}

/** First-install seed. */
interface EntregaSemeadura {
    /**
     * Seeds the demo catalog in a single transaction when the database is empty. Returns false
     * (and writes nothing) if the database already has deliveries. The catalog stays in the data layer.
     */
    suspend fun semearDemonstracaoSeVazio(): Boolean
}

/** Aggregate implemented by the data layer. Clients inject the role they use, not this type. */
interface EntregaRepository : EntregaLeitura, EntregaComandos, EntregaOutbox, EntregaSemeadura
