package br.com.ccortez.deliveryofflinefirst.domain.repository

interface RemoteConfigRepository {
    /**
     * Reads [KEY_NLP_ENABLED] and returns whether the NLP feature is enabled for this build.
     *
     * Falls back to the in-app default (true) when the value cannot be fetched, so the feature
     * is never silently lost on first install. The SDK that stores the flag stays in the implementation.
     */
    suspend fun isNlpEnabled(): Boolean

    companion object {
        /** Policy key for the NLP feature flag. The SDK that stores it stays in data/. */
        const val KEY_NLP_ENABLED = "nlp_enabled"
    }
}
