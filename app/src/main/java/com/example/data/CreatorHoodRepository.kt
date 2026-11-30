package com.example.data

import com.example.model.ActiveCollab
import com.example.model.AppliedCollab
import com.example.model.BrandChatMessage
import com.example.model.BrandThread
import com.example.model.Campaign
import com.example.model.CommunityPost
import com.example.model.CompensationType
import com.example.model.CompletedCollab
import com.example.model.ExploreBrand
import com.example.model.ExploreCreator
import com.example.model.MilestoneStatus
import com.example.model.MilestoneStep
import com.example.model.NotificationItem
import com.example.model.OnboardingSlide
import com.example.model.PayoutTransaction
import com.example.model.ShortlistedOffer

object CreatorHoodRepository {

    const val LOGO_URL_SPLASH =
        "https://lh3.googleusercontent.com/aida-public/AB6AXuC5Nw7hBS4_hIAuGZTmg42UzBgUpJ9chbjLKemUrrDzGnNhkMrIqRthkouMwTNtU7eYPhWFiLmjI4m3PJw8662MQOTXE96hz5Nn2b4d6zOzpQ1ehFlnYvptzB4i3SuLXA-tdNOzQV-Y0zJpnM0F0eVMSnsjR5Te3wEo2hiufYkcozXqdzxHDA03Aodk-T7RQb7eXwHXMfI4O-P3geGa4GLmrprYZjJppMHN0DSQx6x_mOnbsqGuMLD0"

    const val LOGO_URL_HEADER =
        "https://lh3.googleusercontent.com/aida-public/AB6AXuBKPGM1-DzhW-7bpbAfHLodWS6prBzgaTru1ycWOy1aaE2TOAW-sd4F4zSErkH2OA_j-YEzGTsVaITqlNsUihbSbFzrWsc5XKAtzttdXuBjrufg2gPx60aIGvctaRlqgznIlYkGwrJwJbUObS4AxO_Cqjjg0otmiEL9YR-6jq4YEkD_WaNwZvTtuSRjP0o63FAd9kQsQGvE8O_tIaeZuWbVW5BpKkpuuzVfj54gPXaMOVLXeeR8Upfq"

    const val RIYA_AVATAR_URL =
        "https://lh3.googleusercontent.com/aida-public/AB6AXuBmhLctnd4bWjpT75IDJd1kknocTvuLDSITK05yorey91Jrpr9FFIKZ7n2MYpIGg2Pdh8ClsBGBy48e9Y51euqf-6wVkNUwQCgZHGGI9BBvq2uaN1QfNc0f5giJgHE_zQv6TZLN-ORztVzsuobQYfdlCfzLSqVXk_3hpIptkhdiE9WMN9mrJ8F0W-8ynqXKDMK3NCUU06nXSPxjhAJR2hlbTnEWi8SX6qXs2MYtpQQ"

    const val KAVERI_HOME_LOGO =
        "https://lh3.googleusercontent.com/aida-public/AB6AXuC3ExuB7-t7y8vGaG5iJHFaRDlAwoN6T1bf5l9KTWg5i0ckwQ-m84Bg7ir_RrR45oRbJAjgBnrmdoVwxPn-JbCdkHqYw3NCA33Q5rfVLwqhwF49wjNAdwr9MKNC8HzGJowbG8Y2u4d0ceUNDQyw8e6JoFJ4xEJO6eEWD86Iy31Zf2_TTNy3VUOSIEO2ekFXlKs50SK0qFkXsRr1iKuKO4uJzsbNrW1PcLr-36wcemw"

    const val KAVERI_EXPLORE_LOGO =
        "https://lh3.googleusercontent.com/aida-public/AB6AXuAt3r-yGcVlY_P3IZC8BXM-gN7FWbZgFcWnrjBhLEaPBRQviwFU8e57vjK4TMlRcvnAzfGDvjW5GaU9pkQfaWZ1_p0z07-GtiOjrUqIiQvmc6zavdQE_tHjAA3reJXT7DmzJhsSKd_CQ6XrKkV2a16eArdPRJgu7BtcwmwS5unYBU3jR91cJFcO4GZCFU4hhEdp-hPXBEfjnGDSxW9JhjqOqIt7EQVWP4fuLC_gA18"

    const val KAVERI_COLLABS_LOGO =
        "https://lh3.googleusercontent.com/aida-public/AB6AXuDB_0aW_jLMCq1PYJduSZoHlyCPa2OUCimqYLhbh3R-F6xCMJ5IGp0Yt02Axqryxu7ki9svYmj_L0KPRmQ_yW66O5YzFyx-AxCdTf2nXRRBBX8MV-yFvVj9CF3rz2qaVWVPWo4BF2EjmXQkZvzFV0AgkjbDknwpLpm4ek8Cw-E4z8FcVTZI6LZxsXsNMrwNJVRPslNd5y2llKfn8BpRyQC8907QZ5BZx7_X-1qqQpk"

    const val CHAI_HOME_LOGO =
        "https://lh3.googleusercontent.com/aida-public/AB6AXuAdZNPsO70eirzuDt5Nzrj2nggtn3qcxf4eH8ue3g1XNpWFAZKWxd4dZHWWdNYkDhpJ11n5VG_3mLgjvAsFfc6PHjstSJYLDb8qD1YcP4lz8EtH4u2IAqPnic2emoaFpkdmsjK0iDlOQy5XdGPrNyVKATAekkq1hjFWcQ2EFgfpASytLtrr-FyOcWc0MF6sGfQnag2VXexC08eotfCqYoHt2DqIp85MWLrYrl7UcMw"

    const val CHAI_COLLABS_LOGO =
        "https://lh3.googleusercontent.com/aida-public/AB6AXuA8jWyTNcHjAhpaEP-u8iLC8cEA72x6RJa1L9nvIMjCfUmMnsh7HS6PCr8YG1azHOi9hx-2VYkWvJfoc-kupUokqhUXfPCpMuvglO4e_1ocL6MaO1J_UW2XRHII3uFseXvTJL65bqtWS1m6T-k78Pu0YKQ8t7KfWVASZdX0_2RHVxZysoAbtCDS2-JQtSvBNBZm_HlGE7SNqOrgzF3mv_7wqOKWQolow6kOYTqNid8"

    const val URBANKICKS_EXPLORE_LOGO =
        "https://lh3.googleusercontent.com/aida-public/AB6AXuBfrwrgZOQ_9OV93o1izSDU4Oav8YDPBXmeD__vut7edYyZPVrFlzYJFuD-6T1Q1pFXGGMoklMXrhy6ZifKGodA4pdszAl78bFgEVpY65-WZjRFzSLo_xjZm_J7hpxyFHL3UJJ0r-r4lYNhF07n1xM_uBAqJSqBpSYEt_CJAErNACwZTeZ-seTXp3kWCvq5SJ86sGMbD2KfaTiiFsWQw67eypGEAvWFzTrp8iYRndo"

    const val URBANKICKS_COLLABS_LOGO =
        "https://lh3.googleusercontent.com/aida-public/AB6AXuD0W24a5Ir3C1Kg2UxIrVQvKRp4laknvz4UApidhIArkk9YeGXhB90g18e0BvbF3SDuIyzvZ2etBkHJk-52In2UAiA-qE4SAU79ecfhIN7odBTPTXp3g_pLqFmov0BmC2TqyVXiFz5ZaJ3ScHyk_3OOfJmLTe0Lm_mXCptK3OrLQpgvP8-Z1b2SLdlm4JBE40AOoP8JY7lnmY8kQxy6D1AsADj9xTgyLDuK30cDysg"

    const val SNACKRIGHT_LOGO =
        "https://lh3.googleusercontent.com/aida-public/AB6AXuDCFT8U9v_nWXT0EO8iFflG6wZgoF0PykDqThxZK8oXaD0lcgz4VO3ndUXxc-jmWCMITNxTavWVpZ53jNbtlG_Khd2xBafjgpIU5rVasOproNolAwm-WQ0RE6VUzFai4AW8vV085_NvczmP1uN-GK80jBGeEXS-3rlAmbwZcSFE8PAhIaxy-SYPnv7gkgik2ZIRDi3Tdjy7-GK4IJdF0S4zs5Fmqz8vXhfFsQIiAMQ"

    const val FITLIFE_LOGO =
        "https://lh3.googleusercontent.com/aida-public/AB6AXuD0Ae4dJin_VTEjTpKDfitjZbi5l7BIaTn4k703WviLV7JrMsgl9eUQwaGJyuCt8WrHhykvBQWbGqbWFNim-BZlYYkd9R0zYmY9D-LDB9bL5z00VTAv4qRuqOc9yZc1LtYj6MQZKG8hTedcQsHlGf3yGtw1vAiZos5QtS_O1lWooe4qFAOJvjAKuEouWtPMhJ-40QgEFPNwXWz78ajGmPG-iSC95jLrKDuuBNQAaHg"

    val onboardingSlides = listOf(
        OnboardingSlide(
            id = 0,
            badgeText = "Zero Spam",
            title = "Connect with Genuine Brands",
            description = "Direct deal flow with verified D2C startups across Mumbai, Bengaluru, Delhi NCR & Pune with upfront budgets.",
        ),
        OnboardingSlide(
            id = 1,
            badgeText = "Escrow Protected",
            title = "Collaborate Without Noise",
            description = "Standardized creative briefs, transparent INR rate-cards, milestone payouts & zero ghosting guarantee.",
        ),
        OnboardingSlide(
            id = 2,
            badgeText = "Local Chapters",
            title = "Grow with Creator Pods",
            description = "Regional creator meetups, peer script critiques, media kit audits and real Indian CPM benchmark data.",
        ),
    )

    val homeRecommendedCampaigns = listOf(
        Campaign(
            id = "home_kaveri",
            brandName = "Kaveri Botanicals",
            brandSubtitle = "Ayurvedic Skincare",
            brandLocation = "Pune, MH",
            brandLogoUrl = KAVERI_HOME_LOGO,
            isVerified = true,
            title = "Monsoon Hydration Reel & Story Series",
            badgeLabel = "3d left",
            isUrgentBadge = true,
            compensationLabel = "₹4,500",
            compensationTypeLabel = "Fixed Fee + Hamper",
            compensationSubLabel = "+ Hamper (₹2.2k)",
            compensationType = CompensationType.BARTER_PLUS_PAID,
            deliverableBadge = "1 Reel (60s) + 2 Stories",
            followerTargetBadge = "5K - 20K",
            minEngagementRate = "4.0% & above",
            categoryTag = "Skincare & Beauty",
            locationTag = "Pune / Mumbai",
            isHighlightedMatch = true,
            briefNotes = "Showcase morning monsoon skincare routine featuring the Ceramide Serum Stick with natural daylight framing and crisp voiceover.",
            payoutAmountInr = 4500,
        ),
        Campaign(
            id = "home_chai",
            brandName = "Chai & Co.",
            brandSubtitle = "Artisanal Roasters",
            brandLocation = "Pune / Mumbai",
            brandLogoUrl = CHAI_HOME_LOGO,
            isVerified = true,
            title = "Artisanal Brew Experience & UGC Reel",
            badgeLabel = "In-Person",
            isUrgentBadge = false,
            compensationLabel = "₹6,000",
            compensationTypeLabel = "Paid Collaboration",
            compensationSubLabel = "Fixed",
            compensationType = CompensationType.PAID_ONLY,
            deliverableBadge = "2 Short UGC Videos",
            followerTargetBadge = "Pune / Mumbai",
            minEngagementRate = "3.5% & above",
            categoryTag = "Lifestyle",
            locationTag = "Pune / Mumbai",
            briefNotes = "Visit our Koregaon Park or Bandra tasting bar for a 45-min shoot capturing pour-over craft, masala chai cold brew, and cozy cafe vibes.",
            payoutAmountInr = 6000,
        ),
    )

    val exploreCampaigns = listOf(
        Campaign(
            id = "exp_kaveri",
            brandName = "Kaveri Botanicals",
            brandSubtitle = "Ayurvedic Skincare • Pune, MH",
            brandLocation = "Pune, MH",
            brandLogoUrl = KAVERI_EXPLORE_LOGO,
            isVerified = true,
            title = "Ceramide Sunscreen Launch Reel",
            badgeLabel = "Closes in 2d",
            isUrgentBadge = true,
            compensationLabel = "₹5,000 + Products",
            compensationTypeLabel = "Paid Collaboration",
            compensationSubLabel = "Paid",
            compensationType = CompensationType.PAID_ONLY,
            deliverableBadge = "1 IG Reel + 3 Stories",
            followerTargetBadge = "8K – 30K",
            minEngagementRate = "4.0% & above",
            applicantsCount = 20,
            categoryTag = "Skincare & Beauty",
            locationTag = "Pune / Mumbai",
            isHighlightedMatch = true,
            briefNotes = "Demonstrate zero white-cast application outdoors in humid Indian weather. Include UV camera test clip or natural sunlight transition.",
            payoutAmountInr = 5000,
        ),
        Campaign(
            id = "exp_urbankicks",
            brandName = "UrbanKicks India",
            brandSubtitle = "Fashion & Streetwear • Pan-India",
            brandLocation = "Pan-India (Metro Focus)",
            brandLogoUrl = URBANKICKS_EXPLORE_LOGO,
            isVerified = true,
            title = "Streetwear Styling Lookbook",
            badgeLabel = "Fast Review",
            isUrgentBadge = false,
            compensationLabel = "₹7,500 Paid",
            compensationTypeLabel = "Paid Collaboration",
            compensationSubLabel = "Paid",
            compensationType = CompensationType.PAID_ONLY,
            deliverableBadge = "1 YT Short + 1 IG Reel",
            followerTargetBadge = "Streetwear & Sneakerhead",
            minEngagementRate = "3.8% & above",
            shortlistInfo = "12 applied • 3 shortlisted",
            slotsLeft = "2 Slots Left",
            applicantsCount = 12,
            categoryTag = "Fashion & Streetwear",
            locationTag = "Remote / Pan-India",
            isHighlightedMatch = false,
            briefNotes = "Style 3 street-ready fits around one statement sneaker pair. Quick beat-synced transitions and raw outdoor metro shots preferred.",
            payoutAmountInr = 7500,
        ),
        Campaign(
            id = "exp_snackright",
            brandName = "SnackRight Organics",
            brandSubtitle = "FMCG & Healthy Foods • Mumbai, MH",
            brandLocation = "Mumbai, MH",
            brandLogoUrl = SNACKRIGHT_LOGO,
            isVerified = false,
            title = "Makhana Tasting Video Review",
            badgeLabel = "Beginner Friendly",
            isUrgentBadge = false,
            compensationLabel = "₹3,000 Barter + Cash",
            compensationTypeLabel = "Barter + Paid",
            compensationSubLabel = "Gourmet Box worth ₹1,200",
            compensationType = CompensationType.BARTER_PLUS_PAID,
            deliverableBadge = "1 Reel (Taste Test)",
            followerTargetBadge = "Micro-Creators (1K – 10K)",
            minEngagementRate = "3.0% & above",
            fastApprovalText = "Fast approval (48 hrs)",
            applicantsCount = 15,
            categoryTag = "Food & Wellness",
            locationTag = "Pune / Mumbai",
            isHighlightedMatch = false,
            briefNotes = "Unbox our 4-flavour roasted makhana tasting hamper (Peri-Peri, Mint Pudina, Himalayan Pink Salt, Caramel) with genuine ASMR crunch reaction.",
            payoutAmountInr = 3000,
        ),
    )

    val exploreBrands = listOf(
        ExploreBrand(
            id = "brand_kaveri",
            name = "Kaveri Botanicals",
            category = "Ayurvedic Skincare",
            city = "Pune, MH",
            logoUrl = KAVERI_EXPLORE_LOGO,
            activeCampaignsCount = 4,
            avgPayoutRange = "₹4,500 – ₹9,000",
            isVerified = true,
        ),
        ExploreBrand(
            id = "brand_urbankicks",
            name = "UrbanKicks India",
            category = "Streetwear & Footwear",
            city = "Mumbai / Pan-India",
            logoUrl = URBANKICKS_EXPLORE_LOGO,
            activeCampaignsCount = 3,
            avgPayoutRange = "₹6,500 – ₹15,000",
            isVerified = true,
        ),
        ExploreBrand(
            id = "brand_chai",
            name = "Chai & Co. Roasters",
            category = "Artisanal Beverages",
            city = "Pune & Mumbai",
            logoUrl = CHAI_COLLABS_LOGO,
            activeCampaignsCount = 2,
            avgPayoutRange = "₹5,000 – ₹8,000",
            isVerified = true,
        ),
        ExploreBrand(
            id = "brand_snackright",
            name = "SnackRight Organics",
            category = "Healthy Snacking",
            city = "Mumbai, MH",
            logoUrl = SNACKRIGHT_LOGO,
            activeCampaignsCount = 2,
            avgPayoutRange = "₹3,000 + Hamper",
            isVerified = false,
        ),
    )

    val exploreCreators = listOf(
        ExploreCreator(
            id = "cr_ananya",
            name = "Ananya Kulkarni",
            handle = "@ananya.glow",
            niche = "Clean Skincare & Minimalist Routines",
            city = "Pune, MH",
            followers = "22.4K",
            engagementRate = "5.2%",
            initials = "AK",
        ),
        ExploreCreator(
            id = "cr_siddharth",
            name = "Siddharth Mehta",
            handle = "@sidkicks.in",
            niche = "Sneakers & Streetwear Lookbooks",
            city = "Mumbai, MH",
            followers = "38.1K",
            engagementRate = "4.8%",
            initials = "SM",
        ),
        ExploreCreator(
            id = "cr_priya",
            name = "Priya Nair",
            handle = "@priya.brews",
            niche = "Cafe Hopping & UGC Reels",
            city = "Bengaluru, KA",
            followers = "14.9K",
            engagementRate = "6.1%",
            initials = "PN",
        ),
    )

    val initialActiveCollabs = listOf(
        ActiveCollab(
            id = "active_kaveri",
            brandName = "Kaveri Botanicals",
            brandLogoUrl = KAVERI_COLLABS_LOGO,
            campaignSubtitle = "Monsoon Hydration Campaign • D2C Skincare",
            payoutInr = 4500,
            dueBadge = "Due in 4 hrs",
            isVerified = true,
            milestones = listOf(
                MilestoneStep(
                    stepNumber = 1,
                    title = "1. Creative Brief & Concept Approved",
                    subtitle = "Angle: Morning rain routine with serum stick",
                    dateOrTag = "21 Nov",
                    status = MilestoneStatus.COMPLETED,
                ),
                MilestoneStep(
                    stepNumber = 2,
                    title = "2. Draft Reel Submission",
                    subtitle = "Submit unlisted link or MP4 draft before 6:00 PM IST",
                    dateOrTag = "DUE TODAY",
                    status = MilestoneStatus.URGENT_ACTION,
                ),
                MilestoneStep(
                    stepNumber = 3,
                    title = "3. Brand Feedback & Revision",
                    subtitle = "Estimated 24-48 hr turnaround window",
                    dateOrTag = "Pending",
                    status = MilestoneStatus.PENDING,
                ),
                MilestoneStep(
                    stepNumber = 4,
                    title = "4. Go Live & ₹4,500 Auto-Release",
                    subtitle = "Release within 2 hours of post link verification",
                    dateOrTag = "Escrow Secured",
                    status = MilestoneStatus.PENDING,
                ),
            ),
        ),
    )

    val initialShortlistedOffers = listOf(
        ShortlistedOffer(
            id = "short_chai",
            brandName = "Chai & Co. Roasters",
            brandLogoUrl = CHAI_COLLABS_LOGO,
            campaignSummary = "Artisanal Brew Reel • 1x IG Reel + 2 Stories",
            payoutLabel = "₹6,000",
            payoutSubLabel = "Fixed Rate",
            payoutInr = 6000,
            isHot = true,
            urgencyText = "Offer expires in 18 hrs",
            competingText = "2 other creators pitching",
            hasCallSlot = false,
        ),
        ShortlistedOffer(
            id = "short_fitlife",
            brandName = "FitLife Protein Bars",
            brandLogoUrl = FITLIFE_LOGO,
            campaignSummary = "Gym Routine Integration • 60s Reel",
            payoutLabel = "₹3,500",
            payoutSubLabel = "+ Free Hampers",
            payoutInr = 3500,
            isVerified = true,
            callSlotNote = "Waiting for 10-min intro brand call",
            callSlotTime = "Slot: Tomorrow 3 PM",
            deadlineNote = "Deliverable by Dec 2",
            hasCallSlot = true,
        ),
    )

    val initialAppliedCollabs = listOf(
        AppliedCollab(
            id = "app_urbankicks",
            brandName = "UrbanKicks India",
            brandLogoUrl = URBANKICKS_COLLABS_LOGO,
            subtitle = "Streetwear Autumn Drop • Applied 2 days ago",
            statusNote = "Under Review by Brand Creator Team",
            payoutLabel = "₹8,000",
            stageBadge = "Pitch Sent",
        ),
        AppliedCollab(
            id = "app_minimalist",
            brandName = "VedaGlow Naturals",
            brandLogoUrl = KAVERI_HOME_LOGO,
            subtitle = "Winter Barrier Cream • Applied 4 days ago",
            statusNote = "Creator media kit viewed by brand",
            payoutLabel = "₹5,500",
            stageBadge = "Viewed",
        ),
        AppliedCollab(
            id = "app_snackright",
            brandName = "SnackRight Organics",
            brandLogoUrl = SNACKRIGHT_LOGO,
            subtitle = "Festive Trail Mix Box • Applied 5 days ago",
            statusNote = "Awaiting shortlisting round",
            payoutLabel = "₹3,200",
            stageBadge = "Pitch Sent",
        ),
        AppliedCollab(
            id = "app_brew",
            brandName = "Blue Tokai Roasters",
            brandLogoUrl = CHAI_HOME_LOGO,
            subtitle = "Cold Brew Pour Over • Applied 1 week ago",
            statusNote = "Shortlist announcement in 24h",
            payoutLabel = "₹6,500",
            stageBadge = "In Queue",
        ),
    )

    val initialCompletedCollabs = listOf(
        CompletedCollab(
            id = "comp_1",
            brandName = "Kaveri Botanicals",
            brandLogoUrl = KAVERI_HOME_LOGO,
            campaignTitle = "Diwali Glow Serum Kit",
            completedDate = "14 Nov",
            payoutLabel = "₹6,500",
            rating = "5.0 ★",
        ),
        CompletedCollab(
            id = "comp_2",
            brandName = "Chai & Co. Roasters",
            brandLogoUrl = CHAI_HOME_LOGO,
            campaignTitle = "Filter Kaapi Morning Reel",
            completedDate = "06 Nov",
            payoutLabel = "₹4,500",
            rating = "4.9 ★",
        ),
        CompletedCollab(
            id = "comp_3",
            brandName = "SnackRight Organics",
            brandLogoUrl = SNACKRIGHT_LOGO,
            campaignTitle = "Clean Evening Snack Swap",
            completedDate = "01 Nov",
            payoutLabel = "₹3,500",
            rating = "5.0 ★",
        ),
    )

    val initialCommunityPosts = listOf(
        CommunityPost(
            id = "post_pune",
            podName = "Pune Creators Pod",
            podInitial = "P",
            timeAgo = "25m ago",
            question = "\"What's your standard reel rate for 10k–25k followers in 2025? Are brands negotiating hard on usage rights?\"",
            upvotes = 42,
            isUpvoted = false,
            repliesCount = 84,
            isPodJoined = false,
            sampleReplies = listOf(
                "Ananya K." to "For 15k–20k in skincare, ₹4.5K–₹6K base + 25% extra for 3-month paid ad usage rights.",
                "Rohan D." to "Never include whitelisting in the base deliverable! Always price usage rights as a separate line item.",
            ),
        ),
        CommunityPost(
            id = "post_mumbai",
            podName = "Mumbai UGC Collective",
            podInitial = "M",
            timeAgo = "2h ago",
            question = "\"Tip: Kaveri Botanicals and UrbanKicks now auto-release escrow in 2 hours once your live IG link passes check!\"",
            upvotes = 67,
            isUpvoted = true,
            repliesCount = 19,
            isPodJoined = true,
            sampleReplies = listOf(
                "Meera S." to "Confirmed! Got my ₹5,000 UPI credit to HDFC within 90 mins last Friday.",
            ),
        ),
        CommunityPost(
            id = "post_bengaluru",
            podName = "D2C Pitch Clinic",
            podInitial = "D",
            timeAgo = "5h ago",
            question = "\"Drop your 2-line pitch hook below if you want peer feedback before applying to the new skincare & streetwear drops.\"",
            upvotes = 31,
            isUpvoted = false,
            repliesCount = 27,
            isPodJoined = false,
            sampleReplies = listOf(
                "Kabir V." to "Lead with your 30-day average Reel watch time + one past brand ROAS/CTR metric!",
            ),
        ),
    )

    val payoutLedger = listOf(
        PayoutTransaction(
            id = "tx_1",
            brandName = "Kaveri Botanicals",
            campaignTitle = "Monsoon Hydration Campaign",
            amountInr = 4500,
            status = "In Escrow",
            date = "Expected 24 Nov",
            utrRef = "ESC-CRHD-8841",
        ),
        PayoutTransaction(
            id = "tx_2",
            brandName = "Kaveri Botanicals",
            campaignTitle = "Diwali Glow Serum Kit",
            amountInr = 6500,
            status = "Cleared to UPI",
            date = "14 Nov",
            utrRef = "UTR 43198827104",
        ),
        PayoutTransaction(
            id = "tx_3",
            brandName = "Chai & Co. Roasters",
            campaignTitle = "Filter Kaapi Morning Reel",
            amountInr = 4500,
            status = "Cleared to UPI",
            date = "06 Nov",
            utrRef = "UTR 43112049981",
        ),
        PayoutTransaction(
            id = "tx_4",
            brandName = "SnackRight Organics",
            campaignTitle = "Clean Evening Snack Swap",
            amountInr = 3500,
            status = "Cleared to UPI",
            date = "01 Nov",
            utrRef = "UTR 43054118209",
        ),
    )

    val initialNotifications = listOf(
        NotificationItem(
            id = "n1",
            title = "Draft Reel Due Today",
            body = "Kaveri Botanicals expects your Monsoon Hydration draft before 6:00 PM IST.",
            timeAgo = "15m ago",
            isUnread = true,
        ),
        NotificationItem(
            id = "n2",
            title = "Shortlisted by Chai & Co. Roasters",
            body = "You have a ₹6,000 Fixed Rate offer waiting. Expires in 18 hrs.",
            timeAgo = "2h ago",
            isUnread = true,
        ),
        NotificationItem(
            id = "n3",
            title = "3 High-Match Campaigns Dropped",
            body = "New Skincare & Lifestyle gigs match your 4.6% engagement rate in Maharashtra.",
            timeAgo = "5h ago",
            isUnread = false,
        ),
    )

    val initialThreads = listOf(
        BrandThread(
            id = "thread_kaveri",
            brandName = "Kaveri Botanicals",
            managerName = "Aditi Rao • Brand Partnerships",
            brandLogoUrl = KAVERI_COLLABS_LOGO,
            unreadCount = 2,
            messages = listOf(
                BrandChatMessage(
                    id = "m1",
                    senderName = "Aditi Rao",
                    isFromCreator = false,
                    text = "Hi Riya! Loved your morning rain routine concept. Looking forward to your draft reel today!",
                    timeLabel = "11:20 AM",
                ),
                BrandChatMessage(
                    id = "m2",
                    senderName = "Aditi Rao",
                    isFromCreator = false,
                    text = "Remember to keep the serum stick texture macro shot in the first 3 seconds.",
                    timeLabel = "11:21 AM",
                ),
            ),
        ),
        BrandThread(
            id = "thread_chai",
            brandName = "Chai & Co. Roasters",
            managerName = "Vikram Joshi • Creator Lead",
            brandLogoUrl = CHAI_COLLABS_LOGO,
            unreadCount = 1,
            messages = listOf(
                BrandChatMessage(
                    id = "m3",
                    senderName = "Vikram Joshi",
                    isFromCreator = false,
                    text = "Hey Riya, we shortlisted your profile for our Koregaon Park brew reel! Let us know if ₹6,000 fixed works.",
                    timeLabel = "Yesterday",
                ),
            ),
        ),
    )
}
