package com.qyrus.qbank.android.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.navigation
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import androidx.navigation.NavType
import com.qyrus.qbank.android.ui.accounts.AccountDetailScreen
import com.qyrus.qbank.android.ui.accounts.AccountsScreen
import com.qyrus.qbank.android.ui.auth.AuthScreen
import com.qyrus.qbank.android.ui.beneficiaries.AddBeneficiaryScreen
import com.qyrus.qbank.android.ui.beneficiaries.BeneficiariesScreen
import com.qyrus.qbank.android.ui.cards.CardDetailScreen
import com.qyrus.qbank.android.ui.cards.CardsScreen
import com.qyrus.qbank.android.ui.common.qbankApplication
import com.qyrus.qbank.android.ui.home.HomeScreen
import com.qyrus.qbank.android.ui.offers.OfferDetailScreen
import com.qyrus.qbank.android.ui.offers.OffersScreen
import com.qyrus.qbank.android.ui.onboarding.OnboardingScreen
import com.qyrus.qbank.android.ui.profile.ProfileScreen
import com.qyrus.qbank.android.ui.splash.SplashScreen
import com.qyrus.qbank.android.ui.transfers.TransferFormScreen
import com.qyrus.qbank.android.ui.transfers.TransferReviewScreen
import com.qyrus.qbank.android.ui.transfers.TransferSuccessScreen
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch

private const val TRANSFER_GRAPH = "transfer_graph"

@Composable
fun QBankNavGraph(navController: NavHostController = rememberNavController()) {
    val app = qbankApplication()
    val scope = rememberCoroutineScope()
    var startResolved by remember { mutableStateOf(false) }
    var onboardingComplete by remember { mutableStateOf(false) }
    var loggedIn by remember { mutableStateOf(false) }

    LaunchedEffect(Unit) {
        onboardingComplete = app.sessionPreferences.onboardingComplete.first()
        loggedIn = app.sessionPreferences.currentUser.first() != null
        startResolved = true
    }

    if (!startResolved) return

    NavHost(navController = navController, startDestination = Routes.SPLASH) {
        composable(Routes.SPLASH) {
            SplashScreen(
                onFinished = {
                    val destination = when {
                        !onboardingComplete -> Routes.ONBOARDING
                        loggedIn -> Routes.HOME
                        else -> Routes.AUTH
                    }
                    navController.navigate(destination) {
                        popUpTo(Routes.SPLASH) { inclusive = true }
                    }
                },
            )
        }

        composable(Routes.ONBOARDING) {
            OnboardingScreen(
                onFinished = {
                    scope.launch { app.sessionPreferences.markOnboardingComplete() }
                    navController.navigate(Routes.AUTH) {
                        popUpTo(Routes.ONBOARDING) { inclusive = true }
                    }
                },
            )
        }

        composable(Routes.AUTH) {
            AuthScreen(
                onAuthenticated = {
                    navController.navigate(Routes.HOME) {
                        popUpTo(Routes.AUTH) { inclusive = true }
                    }
                },
            )
        }

        composable(Routes.HOME) {
            HomeScreen(
                onOpenAccounts = { navController.navigate(Routes.ACCOUNTS) },
                onOpenTransfer = { navController.navigate(TRANSFER_GRAPH) },
                onOpenBeneficiaries = { navController.navigate(Routes.BENEFICIARIES) },
                onOpenCards = { navController.navigate(Routes.CARDS) },
                onOpenOffers = { navController.navigate(Routes.OFFERS) },
                onOpenProfile = { navController.navigate(Routes.PROFILE) },
                onSignedOut = {
                    navController.navigate(Routes.AUTH) {
                        popUpTo(Routes.HOME) { inclusive = true }
                    }
                },
            )
        }

        composable(Routes.PROFILE) {
            ProfileScreen(
                onBack = { navController.popBackStack() },
                onSignedOut = {
                    navController.navigate(Routes.AUTH) {
                        popUpTo(Routes.HOME) { inclusive = true }
                    }
                },
            )
        }

        composable(Routes.ACCOUNTS) {
            AccountsScreen(
                onBack = { navController.popBackStack() },
                onOpenAccount = { accountId -> navController.navigate(Routes.accountDetail(accountId)) },
            )
        }
        composable(
            route = Routes.ACCOUNT_DETAIL,
            arguments = listOf(navArgument("accountId") { type = NavType.StringType }),
        ) { entry ->
            AccountDetailScreen(
                accountId = entry.arguments?.getString("accountId").orEmpty(),
                onBack = { navController.popBackStack() },
            )
        }

        composable(Routes.BENEFICIARIES) {
            BeneficiariesScreen(
                onBack = { navController.popBackStack() },
                onAddBeneficiary = { navController.navigate(Routes.BENEFICIARY_ADD) },
            )
        }
        composable(Routes.BENEFICIARY_ADD) {
            AddBeneficiaryScreen(
                onBack = { navController.popBackStack() },
                onSaved = { navController.popBackStack() },
            )
        }

        composable(Routes.CARDS) {
            CardsScreen(
                onBack = { navController.popBackStack() },
                onOpenCard = { cardId -> navController.navigate(Routes.cardDetail(cardId)) },
            )
        }
        composable(
            route = Routes.CARD_DETAIL,
            arguments = listOf(navArgument("cardId") { type = NavType.StringType }),
        ) { entry ->
            CardDetailScreen(
                cardId = entry.arguments?.getString("cardId").orEmpty(),
                onBack = { navController.popBackStack() },
            )
        }

        composable(Routes.OFFERS) {
            OffersScreen(
                onBack = { navController.popBackStack() },
                onOpenOffer = { offerId -> navController.navigate(Routes.offerDetail(offerId)) },
            )
        }
        composable(
            route = Routes.OFFER_DETAIL,
            arguments = listOf(navArgument("offerId") { type = NavType.StringType }),
        ) { entry ->
            OfferDetailScreen(
                offerId = entry.arguments?.getString("offerId").orEmpty(),
                onBack = { navController.popBackStack() },
            )
        }

        navigation(startDestination = Routes.TRANSFER_FORM, route = TRANSFER_GRAPH) {
            composable(Routes.TRANSFER_FORM) { entry ->
                val storeOwner = navController.getBackStackEntry(TRANSFER_GRAPH)
                TransferFormScreen(
                    storeOwner = storeOwner,
                    onBack = { navController.popBackStack(TRANSFER_GRAPH, inclusive = true) },
                    onReview = { navController.navigate(Routes.TRANSFER_REVIEW) },
                )
            }
            composable(Routes.TRANSFER_REVIEW) {
                val storeOwner = navController.getBackStackEntry(TRANSFER_GRAPH)
                TransferReviewScreen(
                    storeOwner = storeOwner,
                    onBack = { navController.popBackStack() },
                    onSuccess = {
                        navController.navigate(Routes.TRANSFER_SUCCESS) {
                            popUpTo(Routes.TRANSFER_FORM)
                        }
                    },
                )
            }
            composable(Routes.TRANSFER_SUCCESS) {
                val storeOwner = navController.getBackStackEntry(TRANSFER_GRAPH)
                TransferSuccessScreen(
                    storeOwner = storeOwner,
                    onDone = {
                        navController.navigate(Routes.HOME) {
                            popUpTo(TRANSFER_GRAPH) { inclusive = true }
                        }
                    },
                )
            }
        }
    }
}
