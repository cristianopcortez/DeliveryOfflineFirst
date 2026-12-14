package br.com.ccortez.deliveryofflinefirst.domain.model

import kotlinx.serialization.Serializable

/** Driver preferences. The typed DataStore that persists this model lives in data/. */
@Serializable
data class SettingsConfig(
    val darkTheme: Boolean = false,
    val motoristaNome: String = "Motorista"
)
