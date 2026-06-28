package amidist.artgoods.reserve.di

import amidist.artgoods.reserve.ui.viewmodel.AppViewModel
import amidist.artgoods.reserve.ui.viewmodel.CartViewModel
import amidist.artgoods.reserve.ui.viewmodel.CheckoutViewModel
import amidist.artgoods.reserve.ui.viewmodel.SKQKTOnboardingVM
import amidist.artgoods.reserve.ui.viewmodel.OrderViewModel
import amidist.artgoods.reserve.ui.viewmodel.ProductDetailsViewModel
import amidist.artgoods.reserve.ui.viewmodel.ProductViewModel
import amidist.artgoods.reserve.ui.viewmodel.SKQKTSplashVM
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

val viewModule = module {
    viewModel {
        AppViewModel(
            cartRepository = get()
        )
    }

    viewModel {
        SKQKTSplashVM(
            onboardingRepository = get()
        )
    }

    viewModel {
        SKQKTOnboardingVM(
            onboardingRepository = get()
        )
    }

    viewModel {
        ProductViewModel(
            productRepository = get(),
            cartRepository = get(),
        )
    }

    viewModel {
        ProductDetailsViewModel(
            productRepository = get(),
            cartRepository = get(),
        )
    }

    viewModel {
        CheckoutViewModel(
            cartRepository = get(),
            productRepository = get(),
            orderRepository = get(),
        )
    }

    viewModel {
        CartViewModel(
            cartRepository = get(),
            productRepository = get(),
        )
    }

    viewModel {
        OrderViewModel(
            orderRepository = get(),
        )
    }
}