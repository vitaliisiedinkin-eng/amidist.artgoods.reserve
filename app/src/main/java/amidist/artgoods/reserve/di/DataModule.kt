package amidist.artgoods.reserve.di

import amidist.artgoods.reserve.data.repository.CartRepository
import amidist.artgoods.reserve.data.repository.SKQKTOnboardingRepo
import amidist.artgoods.reserve.data.repository.OrderRepository
import amidist.artgoods.reserve.data.repository.ProductRepository

import org.koin.core.qualifier.named
import org.koin.dsl.module

val dataModule = module {
    includes(databaseModule, dataStoreModule)

    single {
        SKQKTOnboardingRepo(
            skqktOnboardingStoreManager = get(),
            coroutineDispatcher = get(named("IO"))
        )
    }

    single { ProductRepository() }

    single {
        CartRepository(
            cartItemDao = get(),
            coroutineDispatcher = get(named("IO"))
        )
    }

    single {
        OrderRepository(
            orderDao = get(),
            coroutineDispatcher = get(named("IO"))
        )
    }
}