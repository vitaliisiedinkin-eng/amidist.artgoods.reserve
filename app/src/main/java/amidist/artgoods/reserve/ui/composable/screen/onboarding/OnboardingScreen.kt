package amidist.artgoods.reserve.ui.composable.screen.onboarding

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import amidist.artgoods.reserve.R
import amidist.artgoods.reserve.ui.viewmodel.SKQKTOnboardingVM
import org.koin.androidx.compose.koinViewModel

data class OnboardingContent(
    @field:StringRes val titleRes: Int,
    @field:StringRes val descriptionRes: Int,
    @field:DrawableRes val imageRes: Int
)

private val onboardingPagesContent = listOf<OnboardingContent>(
    OnboardingContent(
        titleRes = R.string.skqkt_page_1_title,
        descriptionRes = R.string.skqkt_page_1_description,
        imageRes = R.drawable.skqkt_ic_launcher_background,
    ),
    OnboardingContent(
        titleRes = R.string.skqkt_page_2_title,
        descriptionRes = R.string.skqkt_page_2_description,
        imageRes = R.drawable.skqkt_ic_launcher_background,
    ),
    OnboardingContent(
        titleRes = R.string.skqkt_page_2_title,
        descriptionRes = R.string.skqkt_page_3_description,
        imageRes = R.drawable.skqkt_ic_launcher_background,
    ),
)

@Composable
fun OnboardingScreen(
    modifier: Modifier = Modifier,
    viewModel: SKQKTOnboardingVM = koinViewModel(),
    onNavigateToHomeScreen: () -> Unit,
) {
    val onboardingSetState by viewModel.onboardingSetState.collectAsState()

    LaunchedEffect(onboardingSetState) {
        if (onboardingSetState) {
            onNavigateToHomeScreen()
        }
    }


}