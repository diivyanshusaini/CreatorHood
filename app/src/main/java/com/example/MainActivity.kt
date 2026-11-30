package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.Crossfade
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.data.CreatorHoodRepository
import com.example.model.MainTab
import com.example.ui.components.CreatorHoodBottomBar
import com.example.ui.components.CreatorHoodNavRail
import com.example.ui.components.CreatorHoodTopBar
import com.example.ui.screens.CollaborationsHubScreen
import com.example.ui.screens.CommunityPodsScreen
import com.example.ui.screens.CreatorHoodModals
import com.example.ui.screens.CreatorProfileScreen
import com.example.ui.screens.ExploreCampaignsScreen
import com.example.ui.screens.HomeDashboardScreen
import com.example.ui.screens.OnboardingScreen
import com.example.ui.state.ActiveModal
import com.example.ui.state.CreatorHoodViewModel
import com.example.ui.theme.CosmicDarkBg
import com.example.ui.theme.CreatorhoodTheme
import com.example.ui.theme.Surface

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.auto(
                lightScrim = Surface.toArgb(),
                darkScrim = CosmicDarkBg.toArgb(),
            ),
        )
        setContent {
            CreatorhoodTheme {
                CreatorhoodApp()
            }
        }
    }
}

@Composable
fun CreatorhoodApp(
    viewModel: CreatorHoodViewModel = viewModel(),
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val snackbarHostState = remember { SnackbarHostState() }

    LaunchedEffect(uiState.toastMessage) {
        val message = uiState.toastMessage
        if (message != null) {
            snackbarHostState.showSnackbar(message)
            viewModel.clearToast()
        }
    }

    if (uiState.isOnboarded && uiState.currentTab != MainTab.HOME) {
        BackHandler {
            viewModel.selectTab(MainTab.HOME)
        }
    }

    Box(modifier = Modifier.fillMaxSize()) {
        Crossfade(targetState = uiState.isOnboarded, label = "app_root_flow") { onboarded ->
            if (!onboarded) {
                Scaffold(
                    containerColor = CosmicDarkBg,
                    snackbarHost = { SnackbarHost(snackbarHostState) },
                    contentWindowInsets = WindowInsets(0, 0, 0, 0),
                ) { innerPadding ->
                    OnboardingScreen(
                        selectedRole = uiState.selectedRole,
                        phoneNumber = uiState.phoneNumber,
                        onSelectRole = viewModel::selectRole,
                        onPhoneChange = viewModel::updatePhoneNumber,
                        onContinueOtp = viewModel::openOtpModal,
                        onContinueGoogle = viewModel::completeOnboarding,
                        modifier = Modifier.padding(innerPadding),
                    )
                }
            } else {
                BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
                    val useNavRail = maxWidth >= 600.dp

                    val topBarLogo = when (uiState.currentTab) {
                        MainTab.HOME -> CreatorHoodRepository.LOGO_URL_HEADER
                        else -> CreatorHoodRepository.LOGO_URL_SPLASH
                    }

                    Scaffold(
                        containerColor = Surface,
                        snackbarHost = { SnackbarHost(snackbarHostState) },
                        contentWindowInsets = WindowInsets(0, 0, 0, 0),
                        topBar = {
                            CreatorHoodTopBar(
                                logoUrl = topBarLogo,
                                unreadNotifications = uiState.unreadNotificationCount,
                                unreadMessages = uiState.unreadMessageCount,
                                onNotificationsClick = { viewModel.openModal(ActiveModal.Notifications) },
                                onMessagesClick = { viewModel.openModal(ActiveModal.Messages) },
                                onProfileClick = { viewModel.selectTab(MainTab.PROFILE) },
                            )
                        },
                        bottomBar = {
                            if (!useNavRail) {
                                CreatorHoodBottomBar(
                                    currentTab = uiState.currentTab,
                                    showCollabsDot = uiState.shortlistedOffers.isNotEmpty() || uiState.activeCollabs.isNotEmpty(),
                                    onTabSelected = viewModel::selectTab,
                                )
                            }
                        },
                    ) { innerPadding ->
                        Row(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(innerPadding),
                        ) {
                            if (useNavRail) {
                                CreatorHoodNavRail(
                                    currentTab = uiState.currentTab,
                                    showCollabsDot = uiState.shortlistedOffers.isNotEmpty() || uiState.activeCollabs.isNotEmpty(),
                                    onTabSelected = viewModel::selectTab,
                                )
                            }

                            Crossfade(
                                targetState = uiState.currentTab,
                                modifier = Modifier.weight(1f),
                                label = "main_tab_crossfade",
                            ) { tab ->
                                when (tab) {
                                    MainTab.HOME -> HomeDashboardScreen(
                                        uiState = uiState,
                                        onCompleteMediaKitClick = { viewModel.openModal(ActiveModal.MediaKitBoost) },
                                        onStatClick = { pipelineTab ->
                                            viewModel.selectCollabTab(pipelineTab)
                                            viewModel.selectTab(MainTab.COLLABS)
                                        },
                                        onSeeAllRecommendedClick = { viewModel.selectTab(MainTab.EXPLORE) },
                                        onCampaignActionClick = { campaign ->
                                            viewModel.openModal(ActiveModal.CampaignBrief(campaign))
                                        },
                                        onUpvotePost = viewModel::toggleUpvote,
                                        onOpenPostReplies = { postId ->
                                            viewModel.openModal(ActiveModal.PostReplies(postId))
                                        },
                                        onJoinPodClick = viewModel::toggleJoinPod,
                                        onOpenEngagementCalculator = {
                                            viewModel.openModal(ActiveModal.EngagementCalculator)
                                        },
                                    )

                                    MainTab.EXPLORE -> ExploreCampaignsScreen(
                                        uiState = uiState,
                                        onSearchQueryChange = viewModel::updateSearchQuery,
                                        onOpenFiltersModal = { viewModel.openModal(ActiveModal.ExploreFilters) },
                                        onSelectSegment = viewModel::selectExploreSegment,
                                        onToggleFilterChip = viewModel::toggleExploreFilter,
                                        onResetFilters = viewModel::resetExploreFilters,
                                        onViewHighMatchClick = {
                                            val firstMatch = uiState.exploreCampaigns.firstOrNull { it.isHighlightedMatch }
                                            if (firstMatch != null) {
                                                viewModel.openModal(ActiveModal.CampaignBrief(firstMatch))
                                            }
                                        },
                                        onBookmarkClick = viewModel::toggleBookmark,
                                        onApplyNowClick = { campaign ->
                                            viewModel.openModal(ActiveModal.ApplyPitch(campaign))
                                        },
                                        onViewBriefClick = { campaign ->
                                            viewModel.openModal(ActiveModal.CampaignBrief(campaign))
                                        },
                                        onToggleBrandFollow = viewModel::toggleBrandFollow,
                                        onToggleCreatorConnect = viewModel::toggleCreatorConnect,
                                        onToggleGigAlerts = viewModel::toggleGigAlerts,
                                    )

                                    MainTab.COLLABS -> CollaborationsHubScreen(
                                        uiState = uiState,
                                        onSelectCollabTab = viewModel::selectCollabTab,
                                        onViewLedgerClick = { viewModel.openModal(ActiveModal.PayoutLedger) },
                                        onUploadDraftClick = { collabId ->
                                            viewModel.openModal(ActiveModal.DraftUpload(collabId))
                                        },
                                        onChatWithBrandClick = { threadId ->
                                            viewModel.openModal(ActiveModal.BrandChat(threadId))
                                        },
                                        onViewOfferBriefClick = { offer ->
                                            val matchingCampaign = uiState.homeCampaigns.find { it.brandName.contains("Chai") }
                                                ?: uiState.exploreCampaigns.first()
                                            viewModel.openModal(
                                                ActiveModal.CampaignBrief(
                                                    matchingCampaign.copy(
                                                        brandName = offer.brandName,
                                                        title = offer.campaignSummary,
                                                        compensationLabel = offer.payoutLabel,
                                                        compensationSubLabel = offer.payoutSubLabel,
                                                    ),
                                                ),
                                            )
                                        },
                                        onAcceptOfferClick = viewModel::acceptShortlistedOffer,
                                        onRescheduleCallClick = { offerId ->
                                            viewModel.openModal(ActiveModal.RescheduleCall(offerId))
                                        },
                                    )

                                    MainTab.COMMUNITY -> CommunityPodsScreen(
                                        uiState = uiState,
                                        onUpvotePost = viewModel::toggleUpvote,
                                        onOpenReplies = { postId ->
                                            viewModel.openModal(ActiveModal.PostReplies(postId))
                                        },
                                        onJoinPodClick = viewModel::toggleJoinPod,
                                        onNewPostClick = { viewModel.openModal(ActiveModal.NewCommunityPost) },
                                    )

                                    MainTab.PROFILE -> CreatorProfileScreen(
                                        uiState = uiState,
                                        onBoostMediaKitClick = { viewModel.openModal(ActiveModal.MediaKitBoost) },
                                        onOpenLedgerClick = { viewModel.openModal(ActiveModal.PayoutLedger) },
                                        onOpenCalculatorClick = { viewModel.openModal(ActiveModal.EngagementCalculator) },
                                        onSignOutClick = viewModel::signOutToOnboarding,
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }

        CreatorHoodModals(
            uiState = uiState,
            onDismiss = viewModel::closeModal,
            onVerifyOtp = viewModel::completeOnboarding,
            onSubmitApplication = viewModel::submitApplicationPitch,
            onOpenApplyFromBrief = { campaign ->
                viewModel.openModal(ActiveModal.ApplyPitch(campaign))
            },
            onSubmitDraftReel = viewModel::submitDraftReel,
            onSendChatMessage = viewModel::sendBrandChatMessage,
            onOpenChatThread = { threadId ->
                viewModel.openModal(ActiveModal.BrandChat(threadId))
            },
            onCompleteMediaKit = viewModel::completeMediaKit,
            onRescheduleCall = viewModel::rescheduleBrandCall,
            onToggleFilterChip = viewModel::toggleExploreFilter,
            onResetFilters = viewModel::resetExploreFilters,
            onAddReply = viewModel::addReplyToPost,
            onCreatePost = viewModel::addCommunityPost,
            onMarkNotificationsRead = viewModel::markNotificationsRead,
        )
    }
}
