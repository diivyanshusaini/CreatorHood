package com.example.model

enum class UserRole(val title: String, val subtitle: String) {
    CREATOR("I'm a Creator", "Nano • Micro • UGC"),
    BRAND("Brand / Agency", "D2C • Marketer • Founder"),
}

enum class MainTab(val route: String, val label: String) {
    HOME("home", "Home"),
    EXPLORE("explore", "Explore"),
    COLLABS("collabs", "Collabs"),
    COMMUNITY("community", "Community"),
    PROFILE("creator_profile", "Profile"),
}

enum class ExploreSegment(val label: String, val countLabel: String) {
    CAMPAIGNS("Campaigns", "38"),
    BRANDS("Brands", "120"),
    CREATORS("Creators", "1.4K"),
}

enum class CollabPipelineTab(val label: String) {
    ACTIVE("Active"),
    SHORTLISTED("Shortlisted"),
    APPLIED("Applied"),
    COMPLETED("Completed"),
}

enum class CompensationType {
    PAID_ONLY,
    BARTER_PLUS_PAID,
}

enum class MilestoneStatus {
    COMPLETED,
    URGENT_ACTION,
    PENDING,
}

data class OnboardingSlide(
    val id: Int,
    val badgeText: String,
    val title: String,
    val description: String,
)

data class Campaign(
    val id: String,
    val brandName: String,
    val brandSubtitle: String,
    val brandLocation: String,
    val brandLogoUrl: String,
    val isVerified: Boolean,
    val title: String,
    val badgeLabel: String,
    val isUrgentBadge: Boolean,
    val compensationLabel: String,
    val compensationTypeLabel: String,
    val compensationSubLabel: String,
    val compensationType: CompensationType,
    val deliverableBadge: String,
    val followerTargetBadge: String,
    val minEngagementRate: String,
    val shortlistInfo: String? = null,
    val slotsLeft: String? = null,
    val applicantsCount: Int = 20,
    val fastApprovalText: String? = null,
    val categoryTag: String,
    val locationTag: String,
    val isHighlightedMatch: Boolean = false,
    val isBookmarked: Boolean = false,
    val hasApplied: Boolean = false,
    val briefNotes: String = "",
    val payoutAmountInr: Int = 5000,
)

data class ExploreBrand(
    val id: String,
    val name: String,
    val category: String,
    val city: String,
    val logoUrl: String,
    val activeCampaignsCount: Int,
    val avgPayoutRange: String,
    val isVerified: Boolean,
    val isFollowing: Boolean = false,
)

data class ExploreCreator(
    val id: String,
    val name: String,
    val handle: String,
    val niche: String,
    val city: String,
    val followers: String,
    val engagementRate: String,
    val initials: String,
    val avatarUrl: String? = null,
    val isConnected: Boolean = false,
)

data class MilestoneStep(
    val stepNumber: Int,
    val title: String,
    val subtitle: String,
    val dateOrTag: String,
    val status: MilestoneStatus,
)

data class ActiveCollab(
    val id: String,
    val brandName: String,
    val brandLogoUrl: String,
    val campaignSubtitle: String,
    val payoutInr: Int,
    val dueBadge: String,
    val isVerified: Boolean,
    val draftSubmitted: Boolean = false,
    val draftLink: String = "",
    val milestones: List<MilestoneStep>,
)

data class ShortlistedOffer(
    val id: String,
    val brandName: String,
    val brandLogoUrl: String,
    val campaignSummary: String,
    val payoutLabel: String,
    val payoutSubLabel: String,
    val payoutInr: Int,
    val isHot: Boolean = false,
    val isVerified: Boolean = false,
    val urgencyText: String? = null,
    val competingText: String? = null,
    val callSlotNote: String? = null,
    val callSlotTime: String? = null,
    val deadlineNote: String? = null,
    val hasCallSlot: Boolean = false,
)

data class AppliedCollab(
    val id: String,
    val brandName: String,
    val brandLogoUrl: String,
    val subtitle: String,
    val statusNote: String,
    val payoutLabel: String,
    val stageBadge: String,
)

data class CompletedCollab(
    val id: String,
    val brandName: String,
    val brandLogoUrl: String,
    val campaignTitle: String,
    val completedDate: String,
    val payoutLabel: String,
    val rating: String,
)

data class CommunityPost(
    val id: String,
    val podName: String,
    val podInitial: String,
    val timeAgo: String,
    val question: String,
    val upvotes: Int,
    val isUpvoted: Boolean,
    val repliesCount: Int,
    val isPodJoined: Boolean = false,
    val sampleReplies: List<Pair<String, String>> = emptyList(),
)

data class PayoutTransaction(
    val id: String,
    val brandName: String,
    val campaignTitle: String,
    val amountInr: Int,
    val status: String,
    val date: String,
    val utrRef: String,
)

data class NotificationItem(
    val id: String,
    val title: String,
    val body: String,
    val timeAgo: String,
    val isUnread: Boolean,
)

data class BrandChatMessage(
    val id: String,
    val senderName: String,
    val isFromCreator: Boolean,
    val text: String,
    val timeLabel: String,
)

data class BrandThread(
    val id: String,
    val brandName: String,
    val managerName: String,
    val brandLogoUrl: String,
    val unreadCount: Int,
    val messages: List<BrandChatMessage>,
)
