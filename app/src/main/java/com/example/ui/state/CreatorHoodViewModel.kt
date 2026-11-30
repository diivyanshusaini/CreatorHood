package com.example.ui.state

import androidx.lifecycle.ViewModel
import com.example.data.CreatorHoodRepository
import com.example.model.ActiveCollab
import com.example.model.AppliedCollab
import com.example.model.BrandChatMessage
import com.example.model.BrandThread
import com.example.model.Campaign
import com.example.model.CollabPipelineTab
import com.example.model.CommunityPost
import com.example.model.CompensationType
import com.example.model.CompletedCollab
import com.example.model.ExploreBrand
import com.example.model.ExploreCreator
import com.example.model.ExploreSegment
import com.example.model.MainTab
import com.example.model.MilestoneStatus
import com.example.model.NotificationItem
import com.example.model.PayoutTransaction
import com.example.model.ShortlistedOffer
import com.example.model.UserRole
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

enum class ExploreFilterChip(val label: String) {
    PAID_ONLY("Paid Only"),
    BARTER_PLUS_PAID("Barter + Paid"),
    PUNE_MUMBAI("Pune / Mumbai"),
    SKINCARE_BEAUTY("Skincare & Beauty"),
    REMOTE_PAN_INDIA("Remote / Pan-India"),
}

sealed interface ActiveModal {
    data object None : ActiveModal
    data object OtpVerify : ActiveModal
    data class CampaignBrief(val campaign: Campaign) : ActiveModal
    data class ApplyPitch(val campaign: Campaign) : ActiveModal
    data class BrandChat(val threadId: String) : ActiveModal
    data class DraftUpload(val collabId: String) : ActiveModal
    data class RescheduleCall(val offerId: String) : ActiveModal
    data object PayoutLedger : ActiveModal
    data object MediaKitBoost : ActiveModal
    data object EngagementCalculator : ActiveModal
    data object Notifications : ActiveModal
    data object Messages : ActiveModal
    data object ExploreFilters : ActiveModal
    data class PostReplies(val postId: String) : ActiveModal
    data object NewCommunityPost : ActiveModal
}

data class CreatorHoodUiState(
    val isOnboarded: Boolean = false,
    val selectedRole: UserRole = UserRole.CREATOR,
    val phoneNumber: String = "",
    val creatorName: String = "Riya Sharma",
    val creatorFirstName: String = "Riya",
    val creatorNiche: String = "Skincare & Lifestyle Creator",
    val creatorCity: String = "Pune, MH",
    val creatorFollowers: String = "18.4K",
    val creatorEngagementRate: String = "4.6%",
    val upiId: String = "riya@okhdfcbank",
    val profileStrength: Int = 85,
    val isVerifiedCreator: Boolean = false,
    val currentTab: MainTab = MainTab.HOME,
    val homeCampaigns: List<Campaign> = CreatorHoodRepository.homeRecommendedCampaigns,
    val exploreCampaigns: List<Campaign> = CreatorHoodRepository.exploreCampaigns,
    val exploreBrands: List<ExploreBrand> = CreatorHoodRepository.exploreBrands,
    val exploreCreators: List<ExploreCreator> = CreatorHoodRepository.exploreCreators,
    val searchQuery: String = "",
    val selectedExploreSegment: ExploreSegment = ExploreSegment.CAMPAIGNS,
    val selectedExploreFilters: Set<ExploreFilterChip> = setOf(ExploreFilterChip.PAID_ONLY),
    val gigAlertsEnabled: Boolean = false,
    val selectedCollabTab: CollabPipelineTab = CollabPipelineTab.ACTIVE,
    val activeCollabs: List<ActiveCollab> = CreatorHoodRepository.initialActiveCollabs,
    val shortlistedOffers: List<ShortlistedOffer> = CreatorHoodRepository.initialShortlistedOffers,
    val appliedCollabs: List<AppliedCollab> = CreatorHoodRepository.initialAppliedCollabs,
    val completedCollabs: List<CompletedCollab> = CreatorHoodRepository.initialCompletedCollabs,
    val clearedMonthlyInr: Int = 14500,
    val escrowInr: Int = 4500,
    val payoutLedger: List<PayoutTransaction> = CreatorHoodRepository.payoutLedger,
    val communityPosts: List<CommunityPost> = CreatorHoodRepository.initialCommunityPosts,
    val notifications: List<NotificationItem> = CreatorHoodRepository.initialNotifications,
    val brandThreads: List<BrandThread> = CreatorHoodRepository.initialThreads,
    val activeModal: ActiveModal = ActiveModal.None,
    val toastMessage: String? = null,
) {
    val unreadNotificationCount: Int
        get() = notifications.count { it.isUnread }

    val unreadMessageCount: Int
        get() = brandThreads.sumOf { it.unreadCount }

    val filteredExploreCampaigns: List<Campaign>
        get() {
            val query = searchQuery.trim().lowercase()
            return exploreCampaigns.filter { campaign ->
                val matchesQuery = query.isEmpty() ||
                    campaign.brandName.lowercase().contains(query) ||
                    campaign.title.lowercase().contains(query) ||
                    campaign.categoryTag.lowercase().contains(query) ||
                    campaign.brandSubtitle.lowercase().contains(query)

                val matchesPaid = if (
                    ExploreFilterChip.PAID_ONLY in selectedExploreFilters &&
                    ExploreFilterChip.BARTER_PLUS_PAID !in selectedExploreFilters
                ) {
                    campaign.payoutAmountInr > 0
                } else if (ExploreFilterChip.BARTER_PLUS_PAID in selectedExploreFilters) {
                    campaign.compensationType == CompensationType.BARTER_PLUS_PAID
                } else {
                    true
                }

                val matchesLocation = when {
                    ExploreFilterChip.PUNE_MUMBAI in selectedExploreFilters ->
                        campaign.locationTag.contains("Pune", ignoreCase = true) ||
                            campaign.locationTag.contains("Mumbai", ignoreCase = true)
                    ExploreFilterChip.REMOTE_PAN_INDIA in selectedExploreFilters ->
                        campaign.locationTag.contains("Pan-India", ignoreCase = true)
                    else -> true
                }

                val matchesCategory = if (ExploreFilterChip.SKINCARE_BEAUTY in selectedExploreFilters) {
                    campaign.categoryTag.contains("Skincare", ignoreCase = true)
                } else {
                    true
                }

                matchesQuery && matchesPaid && matchesLocation && matchesCategory
            }
        }

    val filteredExploreBrands: List<ExploreBrand>
        get() {
            val query = searchQuery.trim().lowercase()
            return exploreBrands.filter {
                query.isEmpty() ||
                    it.name.lowercase().contains(query) ||
                    it.category.lowercase().contains(query) ||
                    it.city.lowercase().contains(query)
            }
        }

    val filteredExploreCreators: List<ExploreCreator>
        get() {
            val query = searchQuery.trim().lowercase()
            return exploreCreators.filter {
                query.isEmpty() ||
                    it.name.lowercase().contains(query) ||
                    it.handle.lowercase().contains(query) ||
                    it.niche.lowercase().contains(query) ||
                    it.city.lowercase().contains(query)
            }
        }
}

class CreatorHoodViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(CreatorHoodUiState())
    val uiState: StateFlow<CreatorHoodUiState> = _uiState.asStateFlow()

    fun selectRole(role: UserRole) {
        _uiState.update { it.copy(selectedRole = role) }
    }

    fun updatePhoneNumber(input: String) {
        val digitsOnly = input.filter { it.isDigit() }.take(10)
        _uiState.update { it.copy(phoneNumber = digitsOnly) }
    }

    fun openOtpModal() {
        val phone = _uiState.value.phoneNumber
        if (phone.length < 10) {
            _uiState.update {
                it.copy(
                    phoneNumber = if (phone.isEmpty()) "9820451290" else phone,
                    activeModal = ActiveModal.OtpVerify,
                )
            }
        } else {
            _uiState.update { it.copy(activeModal = ActiveModal.OtpVerify) }
        }
    }

    fun completeOnboarding() {
        _uiState.update { state ->
            val updatedNiche = if (state.selectedRole == UserRole.BRAND) {
                "D2C Brand Partner • Creator Ops"
            } else {
                "Skincare & Lifestyle Creator"
            }
            state.copy(
                isOnboarded = true,
                creatorNiche = updatedNiche,
                activeModal = ActiveModal.None,
                toastMessage = "Welcome to Creatorhood, ${state.creatorFirstName}!",
            )
        }
    }

    fun signOutToOnboarding() {
        _uiState.update {
            it.copy(
                isOnboarded = false,
                activeModal = ActiveModal.None,
                currentTab = MainTab.HOME,
            )
        }
    }

    fun selectTab(tab: MainTab) {
        _uiState.update { it.copy(currentTab = tab) }
    }

    fun updateSearchQuery(query: String) {
        _uiState.update { it.copy(searchQuery = query) }
    }

    fun selectExploreSegment(segment: ExploreSegment) {
        _uiState.update { it.copy(selectedExploreSegment = segment) }
    }

    fun toggleExploreFilter(chip: ExploreFilterChip) {
        _uiState.update { state ->
            val current = state.selectedExploreFilters.toMutableSet()
            if (chip in current) {
                current.remove(chip)
            } else {
                if (chip == ExploreFilterChip.PAID_ONLY) current.remove(ExploreFilterChip.BARTER_PLUS_PAID)
                if (chip == ExploreFilterChip.BARTER_PLUS_PAID) current.remove(ExploreFilterChip.PAID_ONLY)
                if (chip == ExploreFilterChip.PUNE_MUMBAI) current.remove(ExploreFilterChip.REMOTE_PAN_INDIA)
                if (chip == ExploreFilterChip.REMOTE_PAN_INDIA) current.remove(ExploreFilterChip.PUNE_MUMBAI)
                current.add(chip)
            }
            state.copy(selectedExploreFilters = current)
        }
    }

    fun resetExploreFilters() {
        _uiState.update {
            it.copy(
                searchQuery = "",
                selectedExploreFilters = emptySet(),
            )
        }
    }

    fun toggleBookmark(campaignId: String) {
        _uiState.update { state ->
            var savedNow = false
            val updatedExplore = state.exploreCampaigns.map { c ->
                if (c.id == campaignId) {
                    savedNow = !c.isBookmarked
                    c.copy(isBookmarked = !c.isBookmarked)
                } else c
            }
            val updatedHome = state.homeCampaigns.map { c ->
                if (c.id == campaignId) {
                    savedNow = !c.isBookmarked
                    c.copy(isBookmarked = !c.isBookmarked)
                } else c
            }
            state.copy(
                exploreCampaigns = updatedExplore,
                homeCampaigns = updatedHome,
                toastMessage = if (savedNow) "Saved to your campaign bookmarks" else "Removed from bookmarks",
            )
        }
    }

    fun toggleBrandFollow(brandId: String) {
        _uiState.update { state ->
            val updated = state.exploreBrands.map { b ->
                if (b.id == brandId) b.copy(isFollowing = !b.isFollowing) else b
            }
            state.copy(exploreBrands = updated)
        }
    }

    fun toggleCreatorConnect(creatorId: String) {
        _uiState.update { state ->
            val updated = state.exploreCreators.map { c ->
                if (c.id == creatorId) c.copy(isConnected = !c.isConnected) else c
            }
            state.copy(exploreCreators = updated)
        }
    }

    fun toggleGigAlerts() {
        _uiState.update { state ->
            val next = !state.gigAlertsEnabled
            state.copy(
                gigAlertsEnabled = next,
                toastMessage = if (next) "Maharashtra Skincare & Lifestyle gig alerts turned on" else "Gig alerts paused",
            )
        }
    }

    fun selectCollabTab(tab: CollabPipelineTab) {
        _uiState.update { it.copy(selectedCollabTab = tab) }
    }

    fun submitApplicationPitch(campaignId: String, pitchNote: String) {
        _uiState.update { state ->
            val target = (state.exploreCampaigns + state.homeCampaigns).find { it.id == campaignId }
            val updatedExplore = state.exploreCampaigns.map {
                if (it.id == campaignId) it.copy(hasApplied = true, applicantsCount = it.applicantsCount + 1) else it
            }
            val updatedHome = state.homeCampaigns.map {
                if (it.id == campaignId) it.copy(hasApplied = true, applicantsCount = it.applicantsCount + 1) else it
            }
            val newApplied = if (target != null && state.appliedCollabs.none { it.brandName == target.brandName && it.subtitle.contains(target.title) }) {
                listOf(
                    AppliedCollab(
                        id = "app_${campaignId}",
                        brandName = target.brandName,
                        brandLogoUrl = target.brandLogoUrl,
                        subtitle = "${target.title} • Applied just now",
                        statusNote = if (pitchNote.isBlank()) "Pitch sent with Creator Media Kit" else "Pitch: \"$pitchNote\"",
                        payoutLabel = "₹${formatInr(target.payoutAmountInr)}",
                        stageBadge = "Pitch Sent",
                    ),
                ) + state.appliedCollabs
            } else {
                state.appliedCollabs
            }

            state.copy(
                exploreCampaigns = updatedExplore,
                homeCampaigns = updatedHome,
                appliedCollabs = newApplied,
                activeModal = ActiveModal.None,
                toastMessage = "Application sent to ${target?.brandName ?: "brand"}!",
            )
        }
    }

    fun submitDraftReel(collabId: String, reelLink: String) {
        _uiState.update { state ->
            val updatedActives = state.activeCollabs.map { collab ->
                if (collab.id == collabId) {
                    val updatedSteps = collab.milestones.map { step ->
                        when (step.stepNumber) {
                            2 -> step.copy(
                                subtitle = "Submitted: $reelLink",
                                dateOrTag = "Submitted",
                                status = MilestoneStatus.COMPLETED,
                            )
                            3 -> step.copy(
                                subtitle = "Brand reviewing draft • feedback within 24 hrs",
                                dateOrTag = "IN REVIEW",
                                status = MilestoneStatus.URGENT_ACTION,
                            )
                            else -> step
                        }
                    }
                    collab.copy(
                        draftSubmitted = true,
                        draftLink = reelLink,
                        dueBadge = "In Review",
                        milestones = updatedSteps,
                    )
                } else collab
            }
            state.copy(
                activeCollabs = updatedActives,
                activeModal = ActiveModal.None,
                toastMessage = "Draft Reel submitted to brand for review!",
            )
        }
    }

    fun acceptShortlistedOffer(offerId: String) {
        _uiState.update { state ->
            val offer = state.shortlistedOffers.find { it.id == offerId } ?: return@update state
            val remainingOffers = state.shortlistedOffers.filterNot { it.id == offerId }
            val newActive = ActiveCollab(
                id = "active_${offer.id}",
                brandName = offer.brandName,
                brandLogoUrl = offer.brandLogoUrl,
                campaignSubtitle = offer.campaignSummary,
                payoutInr = offer.payoutInr,
                dueBadge = "Brief Ready",
                isVerified = true,
                milestones = listOf(
                    com.example.model.MilestoneStep(
                        stepNumber = 1,
                        title = "1. Contract Accepted & Escrow Locked",
                        subtitle = "₹${formatInr(offer.payoutInr)} secured by Creatorhood Escrow Shield",
                        dateOrTag = "Today",
                        status = MilestoneStatus.COMPLETED,
                    ),
                    com.example.model.MilestoneStep(
                        stepNumber = 2,
                        title = "2. Draft Concept & Script",
                        subtitle = "Upload raw hook + storyboard for approval",
                        dateOrTag = "NEXT STEP",
                        status = MilestoneStatus.URGENT_ACTION,
                    ),
                    com.example.model.MilestoneStep(
                        stepNumber = 3,
                        title = "3. Go Live & Auto-Release",
                        subtitle = "UPI payout to ${state.upiId} within 2 hrs",
                        dateOrTag = "Escrow Secured",
                        status = MilestoneStatus.PENDING,
                    ),
                ),
            )
            state.copy(
                shortlistedOffers = remainingOffers,
                activeCollabs = listOf(newActive) + state.activeCollabs,
                escrowInr = state.escrowInr + offer.payoutInr,
                selectedCollabTab = CollabPipelineTab.ACTIVE,
                toastMessage = "Offer accepted! ₹${formatInr(offer.payoutInr)} locked in Escrow.",
            )
        }
    }

    fun rescheduleBrandCall(offerId: String, newSlot: String) {
        _uiState.update { state ->
            val updated = state.shortlistedOffers.map { offer ->
                if (offer.id == offerId) offer.copy(callSlotTime = "Slot: $newSlot") else offer
            }
            state.copy(
                shortlistedOffers = updated,
                activeModal = ActiveModal.None,
                toastMessage = "Intro call rescheduled to $newSlot",
            )
        }
    }

    fun toggleUpvote(postId: String) {
        _uiState.update { state ->
            val updated = state.communityPosts.map { post ->
                if (post.id == postId) {
                    val nextUpvoted = !post.isUpvoted
                    post.copy(
                        isUpvoted = nextUpvoted,
                        upvotes = if (nextUpvoted) post.upvotes + 1 else (post.upvotes - 1).coerceAtLeast(0),
                    )
                } else post
            }
            state.copy(communityPosts = updated)
        }
    }

    fun toggleJoinPod(postId: String) {
        _uiState.update { state ->
            var joinedName = ""
            var joinedNow = false
            val updated = state.communityPosts.map { post ->
                if (post.id == postId) {
                    joinedNow = !post.isPodJoined
                    joinedName = post.podName
                    post.copy(isPodJoined = joinedNow)
                } else post
            }
            state.copy(
                communityPosts = updated,
                toastMessage = if (joinedNow) "Joined $joinedName" else "Left $joinedName",
            )
        }
    }

    fun addReplyToPost(postId: String, replyText: String) {
        if (replyText.isBlank()) return
        _uiState.update { state ->
            val updated = state.communityPosts.map { post ->
                if (post.id == postId) {
                    post.copy(
                        repliesCount = post.repliesCount + 1,
                        sampleReplies = post.sampleReplies + (state.creatorFirstName to replyText.trim()),
                    )
                } else post
            }
            state.copy(
                communityPosts = updated,
                toastMessage = "Reply posted to pod thread",
            )
        }
    }

    fun addCommunityPost(podName: String, question: String) {
        if (question.isBlank()) return
        _uiState.update { state ->
            val newPost = CommunityPost(
                id = "post_${System.currentTimeMillis()}",
                podName = podName,
                podInitial = podName.firstOrNull()?.uppercase() ?: "C",
                timeAgo = "Just now",
                question = "\"${question.trim()}\"",
                upvotes = 1,
                isUpvoted = true,
                repliesCount = 0,
                isPodJoined = true,
            )
            state.copy(
                communityPosts = listOf(newPost) + state.communityPosts,
                activeModal = ActiveModal.None,
                toastMessage = "Discussion posted to $podName",
            )
        }
    }

    fun completeMediaKit(reelUrl: String) {
        _uiState.update { state ->
            state.copy(
                profileStrength = 100,
                isVerifiedCreator = true,
                activeModal = ActiveModal.None,
                toastMessage = "Media Kit is 100% complete! Verified badge unlocked.",
            )
        }
    }

    fun sendBrandChatMessage(threadId: String, text: String) {
        if (text.isBlank()) return
        _uiState.update { state ->
            val updatedThreads = state.brandThreads.map { thread ->
                if (thread.id == threadId) {
                    thread.copy(
                        unreadCount = 0,
                        messages = thread.messages + BrandChatMessage(
                            id = "msg_${System.currentTimeMillis()}",
                            senderName = state.creatorFirstName,
                            isFromCreator = true,
                            text = text.trim(),
                            timeLabel = "Just now",
                        ),
                    )
                } else thread
            }
            state.copy(brandThreads = updatedThreads)
        }
    }

    fun markNotificationsRead() {
        _uiState.update { state ->
            state.copy(
                notifications = state.notifications.map { it.copy(isUnread = false) },
            )
        }
    }

    fun openModal(modal: ActiveModal) {
        _uiState.update { state ->
            if (modal is ActiveModal.BrandChat) {
                val clearedThreads = state.brandThreads.map {
                    if (it.id == modal.threadId) it.copy(unreadCount = 0) else it
                }
                state.copy(activeModal = modal, brandThreads = clearedThreads)
            } else {
                state.copy(activeModal = modal)
            }
        }
    }

    fun closeModal() {
        _uiState.update { it.copy(activeModal = ActiveModal.None) }
    }

    fun clearToast() {
        _uiState.update { it.copy(toastMessage = null) }
    }
}

fun formatInr(amount: Int): String {
    val s = amount.toString()
    if (s.length <= 3) return s
    val lastThree = s.takeLast(3)
    val rest = s.dropLast(3)
    val formattedRest = rest.reversed().chunked(2).joinToString(",").reversed()
    return "$formattedRest,$lastThree"
}
