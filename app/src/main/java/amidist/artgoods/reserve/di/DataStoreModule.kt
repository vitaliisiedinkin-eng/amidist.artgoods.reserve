package amidist.artgoods.reserve.di

import amidist.artgoods.reserve.data.datastore.SKQKTOnboardingPrefs
import org.koin.android.ext.koin.androidContext
import org.koin.dsl.module

val dataStoreModule = module {
    single { SKQKTOnboardingPrefs(androidContext()) }
}