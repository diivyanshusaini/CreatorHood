package com.example.ui.screens

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.automirrored.filled.Send
import androidx.compose.material.icons.filled.ArrowUpward
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Forum
import androidx.compose.material.icons.filled.Groups
import androidx.compose.material.icons.filled.Handshake
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Movie
import androidx.compose.material.icons.filled.Payments
import androidx.compose.material.icons.filled.PinDrop
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material.icons.filled.TipsAndUpdates
import androidx.compose.material.icons.filled.Verified
import androidx.compose.material.icons.filled.Videocam
import androidx.compose.material.icons.outlined.ChatBubbleOutline
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.model.Campaign
import com.example.model.CollabPipelineTab
import com.example.model.CommunityPost
import com.example.ui.components.BrandLogoImage
import com.example.ui.state.CreatorHoodUiState
import com.example.ui.theme.CosmicDarkBg
import com.example.ui.theme.EmeraldBadgeBg
import com.example.ui.theme.EmeraldBadgeIcon
import com.example.ui.theme.EmeraldPaidText
import com.example.ui.theme.HotPink
import com.example.ui.theme.OnPrimary
import com.example.ui.theme.OnSecondaryFixed
import com.example.ui.theme.OnSurface
import com.example.ui.theme.OnSurfaceVariant
import com.example.ui.theme.Primary
import com.example.ui.theme.PrimaryContainer
import com.example.ui.theme.Secondary
import com.example.ui.theme.SecondaryContainer
import com.example.ui.theme.SecondaryFixed
import com.example.ui.theme.SoftLavenderPill
import com.example.ui.theme.SunsetOrange
import com.example.ui.theme.SunsetOrangeSoft
import com.example.ui.theme.SurfaceContainer
import com.example.ui.theme.SurfaceContainerHigh
import com.example.ui.theme.SurfaceContainerLow
import com.example.ui.theme.SurfaceContainerLowest
import com.example.ui.theme.Tertiary

@Composable
fun HomeDashboardScreen(
    uiState: CreatorHoodUiState,
    onCompleteMediaKitClick: () -> Unit,
    onStatClick: (CollabPipelineTab) -> Unit,
    onSeeAllRecommendedClick: () -> Unit,
    onCampaignActionClick: (Campaign) -> Unit,
    onUpvotePost: (String) -> Unit,
    onOpenPostReplies: (String) -> Unit,
    onJoinPodClick: (String) -> Unit,
    onOpenEngagementCalculator: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val firstPost = uiState.communityPosts.firstOrNull()
    val animatedStrength by animateFloatAsState(
        targetValue = uiState.profileStrength / 100f,
        animationSpec = tween(durationMillis = 800),
        label = "profile_strength",
    )

    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(top = 12.dp, bottom = 24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        // Greeting Header Section
        item {
            Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .widthIn(max = 720.dp)
                        .padding(horizontal = 16.dp, vertical = 4.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "Namaste, ${uiState.creatorFirstName} ✨",
                            style = MaterialTheme.typography.headlineLarge.copy(
                                fontWeight = FontWeight.ExtraBold,
                            ),
                            color = OnSurface,
                        )
                        Spacer(modifier = Modifier.height(2.dp))
                        Text(
                            text = uiState.creatorNiche,
                            style = MaterialTheme.typography.bodySmall.copy(
                                fontWeight = FontWeight.Medium,
                            ),
                            color = OnSurfaceVariant,
                        )
                    }
                    Surface(
                        shape = CircleShape,
                        color = SurfaceContainerHigh,
                        shadowElevation = 1.dp,
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 7.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(4.dp),
                        ) {
                            Icon(
                                imageVector = Icons.Default.LocationOn,
                                contentDescription = null,
                                tint = Tertiary,
                                modifier = Modifier.size(16.dp),
                            )
                            Text(
                                text = uiState.creatorCity,
                                style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.SemiBold),
                                color = OnSurface,
                            )
                        }
                    }
                }
            }
        }

        // Cosmic Hero Surface: Profile Strength & Media Kit Unlock
        item {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp),
                contentAlignment = Alignment.Center,
            ) {
                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .widthIn(max = 720.dp),
                    shape = RoundedCornerShape(18.dp),
                    color = CosmicDarkBg,
                    shadowElevation = 8.dp,
                ) {
                    Box(modifier = Modifier.fillMaxWidth()) {
                        Canvas(modifier = Modifier.matchParentSize()) {
                            drawCircle(
                                brush = Brush.radialGradient(
                                    colors = listOf(PrimaryContainer.copy(alpha = 0.34f), Color.Transparent),
                                    center = Offset(size.width * 0.92f, size.height * 0.08f),
                                    radius = size.width * 0.45f,
                                ),
                            )
                            drawCircle(
                                brush = Brush.radialGradient(
                                    colors = listOf(SunsetOrange.copy(alpha = 0.28f), Color.Transparent),
                                    center = Offset(size.width * 0.08f, size.height * 0.92f),
                                    radius = size.width * 0.42f,
                                ),
                            )
                        }

                        Column(
                            modifier = Modifier.padding(16.dp),
                            verticalArrangement = Arrangement.spacedBy(14.dp),
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically,
                            ) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                                ) {
                                    Box(
                                        modifier = Modifier
                                            .size(34.dp)
                                            .clip(CircleShape)
                                            .background(Color.White.copy(alpha = 0.12f)),
                                        contentAlignment = Alignment.Center,
                                    ) {
                                        Icon(
                                            imageVector = Icons.Default.Verified,
                                            contentDescription = null,
                                            tint = HotPink,
                                            modifier = Modifier.size(18.dp),
                                        )
                                    }
                                    Column {
                                        Text(
                                            text = if (uiState.isVerifiedCreator) "VERIFIED LEVEL 2 CREATOR" else "LEVEL 2 CREATOR",
                                            style = MaterialTheme.typography.labelSmall,
                                            color = Color(0xFF94A3B8),
                                        )
                                        Text(
                                            text = "Profile Strength",
                                            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                                            color = Color.White,
                                        )
                                    }
                                }

                                Surface(
                                    shape = CircleShape,
                                    color = Color.White.copy(alpha = 0.12f),
                                ) {
                                    Text(
                                        text = "${uiState.profileStrength}%",
                                        style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.Black),
                                        color = Color.White,
                                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp),
                                    )
                                }
                            }

                            // Multi-stop Gradient Progress Bar
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(12.dp)
                                    .clip(CircleShape)
                                    .background(Color.White.copy(alpha = 0.16f))
                                    .padding(2.dp),
                            ) {
                                Box(
                                    modifier = Modifier
                                        .fillMaxWidth(animatedStrength.coerceIn(0f, 1f))
                                        .height(8.dp)
                                        .clip(CircleShape)
                                        .background(
                                            Brush.horizontalGradient(
                                                colors = listOf(PrimaryContainer, HotPink, SunsetOrange),
                                            ),
                                        ),
                                )
                            }

                            Text(
                                text = buildAnnotatedString {
                                    if (uiState.isVerifiedCreator) {
                                        append("Verified Creator badge unlocked! Your Media Kit discovery boost of ")
                                        withStyle(SpanStyle(color = SunsetOrange, fontWeight = FontWeight.Bold)) {
                                            append("3.2x")
                                        }
                                        append(" is now live across brand searches.")
                                    } else {
                                        append("Add ")
                                        withStyle(SpanStyle(color = Color.White, fontWeight = FontWeight.SemiBold)) {
                                            append("1 recent Reel deliverable")
                                        }
                                        append(" to unlock your Verified badge & boost discovery by ")
                                        withStyle(SpanStyle(color = SunsetOrange, fontWeight = FontWeight.Bold)) {
                                            append("3.2x")
                                        }
                                        append(".")
                                    }
                                },
                                style = MaterialTheme.typography.bodyMedium,
                                color = Color(0xFFE2E8F0),
                            )

                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(48.dp)
                                    .clip(RoundedCornerShape(12.dp))
                                    .background(
                                        Brush.horizontalGradient(
                                            colors = listOf(PrimaryContainer, SecondaryContainer),
                                        ),
                                    )
                                    .testTag("complete_media_kit_button")
                                    .clickable(onClick = onCompleteMediaKitClick)
                                    .padding(horizontal = 16.dp),
                                contentAlignment = Alignment.Center,
                            ) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically,
                                ) {
                                    Text(
                                        text = if (uiState.isVerifiedCreator) "View Verified Media Kit" else "Complete Media Kit",
                                        style = MaterialTheme.typography.labelLarge,
                                        color = Color.White,
                                    )
                                    Box(
                                        modifier = Modifier
                                            .size(28.dp)
                                            .clip(CircleShape)
                                            .background(Color.White.copy(alpha = 0.2f)),
                                        contentAlignment = Alignment.Center,
                                    ) {
                                        Icon(
                                            imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                                            contentDescription = null,
                                            tint = Color.White,
                                            modifier = Modifier.size(16.dp),
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }

        // Quick Stats Metrics: 3-Column Touch Tiles
        item {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp),
                contentAlignment = Alignment.Center,
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .widthIn(max = 720.dp),
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                ) {
                    QuickStatTile(
                        icon = Icons.AutoMirrored.Filled.Send,
                        iconBg = SecondaryFixed,
                        iconTint = Secondary,
                        count = uiState.appliedCollabs.size.toString(),
                        countColor = OnSurface,
                        title = "Applied",
                        subtitle = "In review",
                        subtitleColor = OnSurfaceVariant,
                        onClick = { onStatClick(CollabPipelineTab.APPLIED) },
                        modifier = Modifier
                            .weight(1f)
                            .testTag("stat_applied_tile"),
                    )
                    QuickStatTile(
                        icon = Icons.Default.LocalFireDepartment,
                        iconBg = SunsetOrangeSoft,
                        iconTint = SunsetOrange,
                        count = uiState.shortlistedOffers.size.toString(),
                        countColor = SunsetOrange,
                        title = "Shortlisted",
                        subtitle = "Ready to chat",
                        subtitleColor = SunsetOrange,
                        onClick = { onStatClick(CollabPipelineTab.SHORTLISTED) },
                        modifier = Modifier
                            .weight(1f)
                            .testTag("stat_shortlisted_tile"),
                    )
                    QuickStatTile(
                        icon = Icons.Default.Handshake,
                        iconBg = SoftLavenderPill,
                        iconTint = PrimaryContainer,
                        count = uiState.activeCollabs.size.toString(),
                        countColor = Primary,
                        title = "Active",
                        subtitle = "${uiState.activeCollabs.size} in progress",
                        subtitleColor = Primary,
                        onClick = { onStatClick(CollabPipelineTab.ACTIVE) },
                        modifier = Modifier
                            .weight(1f)
                            .testTag("stat_active_tile"),
                    )
                }
            }
        }

        // Recommended Collabs Header + Horizontal Rail
        item {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .widthIn(max = 720.dp)
                            .padding(horizontal = 16.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "Recommended Collabs",
                                style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.ExtraBold),
                                color = OnSurface,
                            )
                            Text(
                                text = "Matches your Skincare & Lifestyle niche",
                                style = MaterialTheme.typography.bodySmall,
                                color = OnSurfaceVariant,
                            )
                        }
                        Box(
                            modifier = Modifier
                                .height(48.dp)
                                .clip(RoundedCornerShape(10.dp))
                                .testTag("recommended_see_all_button")
                                .clickable(onClick = onSeeAllRecommendedClick)
                                .padding(horizontal = 8.dp),
                            contentAlignment = Alignment.Center,
                        ) {
                            Text(
                                text = "See All (14)",
                                style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                                color = Primary,
                            )
                        }
                    }
                }

                LazyRow(
                    contentPadding = PaddingValues(horizontal = 16.dp),
                    horizontalArrangement = Arrangement.spacedBy(14.dp),
                ) {
                    items(uiState.homeCampaigns, key = { it.id }) { campaign ->
                        HomeRecommendedCampaignCard(
                            campaign = campaign,
                            isPrimaryCta = campaign.id == "home_kaveri",
                            onClick = { onCampaignActionClick(campaign) },
                        )
                    }
                }
            }
        }

        // Community Pulse Section
        if (firstPost != null) {
            item {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp),
                    contentAlignment = Alignment.Center,
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .widthIn(max = 720.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp),
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Forum,
                                    contentDescription = null,
                                    tint = HotPink,
                                    modifier = Modifier.size(20.dp),
                                )
                                Text(
                                    text = "Community Pulse",
                                    style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.ExtraBold),
                                    color = OnSurface,
                                )
                            }
                            Surface(
                                shape = CircleShape,
                                color = SoftLavenderPill,
                            ) {
                                Text(
                                    text = "Live Discussion",
                                    style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                    color = PrimaryContainer,
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                                )
                            }
                        }

                        CommunityPulseCard(
                            post = firstPost,
                            onUpvote = { onUpvotePost(firstPost.id) },
                            onRepliesClick = { onOpenPostReplies(firstPost.id) },
                            onJoinPodClick = { onJoinPodClick(firstPost.id) },
                        )
                    }
                }
            }
        }

        // Creator Tip of the Week
        item {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp),
                contentAlignment = Alignment.Center,
            ) {
                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .widthIn(max = 720.dp),
                    shape = RoundedCornerShape(18.dp),
                    color = Color.Transparent,
                    shadowElevation = 2.dp,
                ) {
                    Row(
                        modifier = Modifier
                            .background(
                                Brush.linearGradient(
                                    colors = listOf(SurfaceContainer, SurfaceContainerHigh),
                                ),
                            )
                            .padding(16.dp),
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                        verticalAlignment = Alignment.Top,
                    ) {
                        Box(
                            modifier = Modifier
                                .size(40.dp)
                                .clip(RoundedCornerShape(12.dp))
                                .background(SunsetOrangeSoft),
                            contentAlignment = Alignment.Center,
                        ) {
                            Icon(
                                imageVector = Icons.Default.TipsAndUpdates,
                                contentDescription = null,
                                tint = SunsetOrange,
                                modifier = Modifier.size(22.dp),
                            )
                        }
                        Column(
                            modifier = Modifier.weight(1f),
                            verticalArrangement = Arrangement.spacedBy(4.dp),
                        ) {
                            Text(
                                text = "CREATOR TIP OF THE WEEK",
                                style = MaterialTheme.typography.labelSmall,
                                color = Tertiary,
                            )
                            Text(
                                text = buildAnnotatedString {
                                    append("Brands prioritize ")
                                    withStyle(SpanStyle(color = Primary, fontWeight = FontWeight.Bold)) {
                                        append("5%+ engagement rate")
                                    }
                                    append(" over vanity follower counts.")
                                },
                                style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Medium),
                                color = OnSurface,
                            )
                            Row(
                                modifier = Modifier
                                    .clip(RoundedCornerShape(8.dp))
                                    .testTag("engagement_calculator_link")
                                    .clickable(onClick = onOpenEngagementCalculator)
                                    .padding(vertical = 6.dp),
                                verticalAlignment = Alignment.CenterVertically,
                            ) {
                                Text(
                                    text = "Calculate your real engagement rate",
                                    style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                                    color = Primary,
                                )
                                Icon(
                                    imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
                                    contentDescription = null,
                                    tint = Primary,
                                    modifier = Modifier.size(16.dp),
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun QuickStatTile(
    icon: ImageVector,
    iconBg: Color,
    iconTint: Color,
    count: String,
    countColor: Color,
    title: String,
    subtitle: String,
    subtitleColor: Color,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Surface(
        modifier = modifier
            .height(106.dp)
            .clip(RoundedCornerShape(16.dp))
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(16.dp),
        color = SurfaceContainerLowest,
        shadowElevation = 2.dp,
    ) {
        Column(
            modifier = Modifier.padding(12.dp),
            verticalArrangement = Arrangement.SpaceBetween,
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Box(
                    modifier = Modifier
                        .size(32.dp)
                        .clip(CircleShape)
                        .background(iconBg),
                    contentAlignment = Alignment.Center,
                ) {
                    Icon(
                        imageVector = icon,
                        contentDescription = null,
                        tint = iconTint,
                        modifier = Modifier.size(17.dp),
                    )
                }
                Text(
                    text = count,
                    style = MaterialTheme.typography.headlineMedium,
                    color = countColor,
                )
            }
            Column {
                Text(
                    text = title,
                    style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.SemiBold),
                    color = OnSurface,
                )
                Text(
                    text = subtitle,
                    style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Medium),
                    color = subtitleColor,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
            }
        }
    }
}

@Composable
private fun HomeRecommendedCampaignCard(
    campaign: Campaign,
    isPrimaryCta: Boolean,
    onClick: () -> Unit,
) {
    Surface(
        modifier = Modifier
            .width(304.dp)
            .clip(RoundedCornerShape(18.dp))
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(18.dp),
        color = SurfaceContainerLowest,
        shadowElevation = 2.dp,
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            // Brand & Urgency Header
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier.weight(1f),
                ) {
                    BrandLogoImage(
                        url = campaign.brandLogoUrl,
                        contentDescription = campaign.brandName,
                        fallbackName = campaign.brandName,
                        modifier = Modifier.size(40.dp),
                    )
                    Column(modifier = Modifier.weight(1f)) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(4.dp),
                        ) {
                            Text(
                                text = campaign.brandName,
                                style = MaterialTheme.typography.titleMedium.copy(
                                    fontSize = 15.sp,
                                    fontWeight = FontWeight.Bold,
                                ),
                                color = OnSurface,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis,
                            )
                            if (campaign.isVerified) {
                                Icon(
                                    imageVector = Icons.Default.CheckCircle,
                                    contentDescription = "Verified Brand",
                                    tint = PrimaryContainer,
                                    modifier = Modifier.size(15.dp),
                                )
                            }
                        }
                        Text(
                            text = campaign.brandSubtitle,
                            style = MaterialTheme.typography.bodySmall,
                            color = OnSurfaceVariant,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                        )
                    }
                }

                Surface(
                    shape = CircleShape,
                    color = if (campaign.isUrgentBadge) SunsetOrangeSoft else SurfaceContainerHigh,
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 9.dp, vertical = 4.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp),
                    ) {
                        if (campaign.isUrgentBadge) {
                            Icon(
                                imageVector = Icons.Default.Schedule,
                                contentDescription = null,
                                tint = SunsetOrange,
                                modifier = Modifier.size(12.dp),
                            )
                        }
                        Text(
                            text = campaign.badgeLabel,
                            style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                            color = if (campaign.isUrgentBadge) SunsetOrange else OnSurfaceVariant,
                        )
                    }
                }
            }

            // Title
            Text(
                text = campaign.title,
                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                color = OnSurface,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis,
            )

            // Badges Row
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(6.dp),
            ) {
                Surface(shape = RoundedCornerShape(8.dp), color = SurfaceContainer) {
                    Row(
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 5.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp),
                    ) {
                        Icon(
                            imageVector = if (campaign.deliverableBadge.contains("Reel")) Icons.Default.Movie else Icons.Default.Videocam,
                            contentDescription = null,
                            tint = OnSurfaceVariant,
                            modifier = Modifier.size(14.dp),
                        )
                        Text(
                            text = campaign.deliverableBadge,
                            style = MaterialTheme.typography.labelMedium,
                            color = OnSurface,
                        )
                    }
                }
                Surface(shape = RoundedCornerShape(8.dp), color = SurfaceContainer) {
                    Row(
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 5.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp),
                    ) {
                        Icon(
                            imageVector = if (campaign.followerTargetBadge.contains("Pune")) Icons.Default.PinDrop else Icons.Default.Groups,
                            contentDescription = null,
                            tint = OnSurfaceVariant,
                            modifier = Modifier.size(14.dp),
                        )
                        Text(
                            text = campaign.followerTargetBadge,
                            style = MaterialTheme.typography.labelMedium,
                            color = OnSurfaceVariant,
                        )
                    }
                }
            }

            // Compensation Display
            Surface(
                shape = RoundedCornerShape(12.dp),
                color = SurfaceContainerLow,
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(10.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Column {
                        Text(
                            text = campaign.compensationTypeLabel.uppercase(),
                            style = MaterialTheme.typography.labelSmall,
                            color = OnSurfaceVariant,
                        )
                        Text(
                            text = buildAnnotatedString {
                                withStyle(
                                    SpanStyle(
                                        color = EmeraldPaidText,
                                        fontWeight = FontWeight.ExtraBold,
                                        fontSize = 16.sp,
                                    ),
                                ) {
                                    append(campaign.compensationLabel)
                                }
                                append(" ")
                                withStyle(
                                    SpanStyle(
                                        color = OnSurfaceVariant,
                                        fontWeight = FontWeight.Normal,
                                        fontSize = 12.sp,
                                    ),
                                ) {
                                    append(campaign.compensationSubLabel)
                                }
                            },
                        )
                    }
                    Box(
                        modifier = Modifier
                            .size(32.dp)
                            .clip(CircleShape)
                            .background(EmeraldBadgeBg),
                        contentAlignment = Alignment.Center,
                    ) {
                        Icon(
                            imageVector = Icons.Default.Payments,
                            contentDescription = null,
                            tint = EmeraldBadgeIcon,
                            modifier = Modifier.size(18.dp),
                        )
                    }
                }
            }

            // CTA Button
            Button(
                onClick = onClick,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(48.dp)
                    .testTag("home_campaign_cta_${campaign.id}"),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = if (isPrimaryCta) Primary else SurfaceContainerHigh,
                    contentColor = if (isPrimaryCta) OnPrimary else Primary,
                ),
                elevation = ButtonDefaults.buttonElevation(defaultElevation = if (isPrimaryCta) 2.dp else 0.dp),
            ) {
                Text(
                    text = if (campaign.hasApplied) "Applied ✓" else if (isPrimaryCta) "View & Apply" else "View Details",
                    style = MaterialTheme.typography.labelLarge,
                )
                Spacer(modifier = Modifier.width(6.dp))
                Icon(
                    imageVector = if (isPrimaryCta) Icons.AutoMirrored.Filled.ArrowForward else Icons.AutoMirrored.Filled.KeyboardArrowRight,
                    contentDescription = null,
                    modifier = Modifier.size(18.dp),
                )
            }
        }
    }
}

@Composable
fun CommunityPulseCard(
    post: CommunityPost,
    onUpvote: () -> Unit,
    onRepliesClick: () -> Unit,
    onJoinPodClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val upvoteBg by animateColorAsState(
        targetValue = if (post.isUpvoted) Primary else SurfaceContainer,
        label = "upvote_bg",
    )
    val upvoteContent by animateColorAsState(
        targetValue = if (post.isUpvoted) OnPrimary else OnSurface,
        label = "upvote_content",
    )

    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(18.dp),
        color = SurfaceContainerLowest,
        shadowElevation = 2.dp,
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    Box(
                        modifier = Modifier
                            .size(26.dp)
                            .clip(CircleShape)
                            .background(SecondaryFixed),
                        contentAlignment = Alignment.Center,
                    ) {
                        Text(
                            text = post.podInitial,
                            style = MaterialTheme.typography.labelSmall,
                            color = OnSecondaryFixed,
                        )
                    }
                    Text(
                        text = post.podName,
                        style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Medium),
                        color = OnSurfaceVariant,
                    )
                }
                Text(
                    text = post.timeAgo,
                    style = MaterialTheme.typography.bodySmall,
                    color = OnSurfaceVariant,
                )
            }

            Text(
                text = post.question,
                style = MaterialTheme.typography.titleMedium.copy(
                    fontWeight = FontWeight.Bold,
                    lineHeight = 22.sp,
                ),
                color = OnSurface,
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Row(
                        modifier = Modifier
                            .height(48.dp)
                            .clip(CircleShape)
                            .background(upvoteBg)
                            .testTag("upvote_post_${post.id}")
                            .clickable(onClick = onUpvote)
                            .padding(horizontal = 14.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                    ) {
                        Icon(
                            imageVector = Icons.Default.ArrowUpward,
                            contentDescription = "Upvote",
                            tint = if (post.isUpvoted) OnPrimary else Tertiary,
                            modifier = Modifier.size(18.dp),
                        )
                        Text(
                            text = post.upvotes.toString(),
                            style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                            color = upvoteContent,
                        )
                    }

                    Row(
                        modifier = Modifier
                            .height(48.dp)
                            .clip(CircleShape)
                            .background(SurfaceContainer)
                            .testTag("replies_post_${post.id}")
                            .clickable(onClick = onRepliesClick)
                            .padding(horizontal = 14.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.ChatBubbleOutline,
                            contentDescription = "Replies",
                            tint = OnSurfaceVariant,
                            modifier = Modifier.size(17.dp),
                        )
                        Text(
                            text = "${post.repliesCount} replies",
                            style = MaterialTheme.typography.labelMedium,
                            color = OnSurfaceVariant,
                        )
                    }
                }

                Box(
                    modifier = Modifier
                        .height(48.dp)
                        .clip(RoundedCornerShape(10.dp))
                        .testTag("join_pod_${post.id}")
                        .clickable(onClick = onJoinPodClick)
                        .padding(horizontal = 10.dp),
                    contentAlignment = Alignment.Center,
                ) {
                    Text(
                        text = if (post.isPodJoined) "Joined ✓" else "Join Pod",
                        style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                        color = Primary,
                    )
                }
            }
        }
    }
}
