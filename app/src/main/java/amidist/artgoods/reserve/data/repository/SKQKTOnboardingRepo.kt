package amidist.artgoods.reserve.data.repository

import amidist.artgoods.reserve.data.datastore.SKQKTOnboardingPrefs
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.withContext

class SKQKTOnboardingRepo(
    private val skqktOnboardingStoreManager: SKQKTOnboardingPrefs,
    private val coroutineDispatcher: CoroutineDispatcher,
) {

    fun observeOnboardingState(): Flow<Boolean?> {
        return skqktOnboardingStoreManager.onboardedStateFlow
    }

    suspend fun setOnboardingState(state: Boolean) {
        withContext(coroutineDispatcher) {
            skqktOnboardingStoreManager.setOnboardedState(state)
        }
    }
}