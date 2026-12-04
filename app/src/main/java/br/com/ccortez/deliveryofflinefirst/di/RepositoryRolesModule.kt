package br.com.ccortez.deliveryofflinefirst.di

import br.com.ccortez.deliveryofflinefirst.domain.repository.AnalyticsRepository
import br.com.ccortez.deliveryofflinefirst.domain.repository.EntregaComandos
import br.com.ccortez.deliveryofflinefirst.domain.repository.EntregaLeitura
import br.com.ccortez.deliveryofflinefirst.domain.repository.EntregaOutbox
import br.com.ccortez.deliveryofflinefirst.domain.repository.EntregaRepository
import br.com.ccortez.deliveryofflinefirst.domain.repository.EntregaSemeadura
import br.com.ccortez.deliveryofflinefirst.domain.repository.SyncAnalytics
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

/**
 * Exposes each role interface from the aggregate singleton. Kept out of [AppModule] so UI tests
 * that `@UninstallModules(AppModule::class)` only provide the aggregate and still get every role.
 */
@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryRolesModule {

    @Binds
    abstract fun bindEntregaLeitura(repository: EntregaRepository): EntregaLeitura

    @Binds
    abstract fun bindEntregaComandos(repository: EntregaRepository): EntregaComandos

    @Binds
    abstract fun bindEntregaOutbox(repository: EntregaRepository): EntregaOutbox

    @Binds
    abstract fun bindEntregaSemeadura(repository: EntregaRepository): EntregaSemeadura

    @Binds
    abstract fun bindSyncAnalytics(analytics: AnalyticsRepository): SyncAnalytics
}
