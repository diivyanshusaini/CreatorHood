package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.Bolt
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.BookmarkBorder
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Checklist
import androidx.compose.material.icons.filled.Done
import androidx.compose.material.icons.filled.Group
import androidx.compose.material.icons.filled.Inventory2
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Movie
import androidx.compose.material.icons.filled.NotificationsActive
import androidx.compose.material.icons.filled.Payments
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.PinDrop
import androidx.compose.material.icons.filled.QueryStats
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.SmartDisplay
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.SyncAlt
import androidx.compose.material.icons.filled.Tune
import androidx.compose.material.icons.filled.Verified
import androidx.compose.material.icons.filled.VerifiedUser
import androidx.compose.material.icons.filled.Videocam
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.model.Campaign
import com.example.model.CompensationType
import com.example.model.ExploreBrand
import com.example.model.ExploreCreator
import com.example.model.ExploreSegment
import com.example.ui.components.BrandLogoImage
import com.example.ui.state.CreatorHoodUiState
import com.example.ui.state.ExploreFilterChip
import com.example.ui.theme.DarkAlertGradientEnd
import com.example.ui.theme.EmeraldPaidBg
import com.example.ui.theme.EmeraldPaidText
import com.example.ui.theme.ErrorContainer
import com.example.ui.theme.OnErrorContainer
import com.example.ui.theme.OnPrimaryFixed
import com.example.ui.theme.OnSecondaryFixedVariant
import com.example.ui.theme.OnSurface
import com.example.ui.theme.OnSurfaceVariant
import com.example.ui.theme.Outline
import com.example.ui.theme.Primary
import com.example.ui.theme.PrimaryContainer
import com.example.ui.theme.Secondary
import com.example.ui.theme.SecondaryContainer
import com.example.ui.theme.SecondaryFixed
import com.example.ui.theme.SunsetOrange
import com.example.ui.theme.SurfaceContainer
import com.example.ui.theme.SurfaceContainerHigh
import com.example.ui.theme.SurfaceContainerLow
import com.example.ui.theme.SurfaceContainerLowest
import com.example.ui.theme.Tertiary
import com.example.ui.theme.TertiaryFixed

@Composable
fun ExploreCampaignsScreen(
    uiState: CreatorHoodUiState,
    onSearchQueryChange: (String) -> Unit,
    onOpenFiltersModal: () -> Unit,
    onSelectSegment: (ExploreSegment) -> Unit,
    onToggleFilterChip: (ExploreFilterChip) -> Unit,
    onResetFilters: () -> Unit,
    onViewHighMatchClick: () -> Unit,
    onBookmarkClick: (String) -> Unit,
    onApplyNowClick: (Campaign) -> Unit,
    onViewBriefClick: (Campaign) -> Unit,
    onToggleBrandFollow: (String) -> Unit,
    onToggleCreatorConnect: (String) -> Unit,
    onToggleGigAlerts: () -> Unit,
    modifier: Modifier = Modifier,
) {
    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(top = 10.dp, bottom = 24.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        // Search & Filter Trigger Bar
        item {
            CenteredExploreBlock {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Surface(
                        modifier = Modifier
                            .weight(1f)
                            .height(48.dp),
                        shape = RoundedCornerShape(12.dp),
                        color = SurfaceContainerLowest,
                        shadowElevation = 2.dp,
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(horizontal = 12.dp),
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            Icon(
                                imageVector = Icons.Default.Search,
                                contentDescription = null,
                                tint = Outline,
                                modifier = Modifier.size(20.dp),
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Box(
                                modifier = Modifier.weight(1f),
                                contentAlignment = Alignment.CenterStart,
                            ) {
                                if (uiState.searchQuery.isEmpty()) {
                                    Text(
                                        text = "Search campaigns, brands, or niches...",
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = Outline,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis,
                                    )
                                }
                                BasicTextField(
                                    value = uiState.searchQuery,
                                    onValueChange = onSearchQueryChange,
                                    singleLine = true,
                                    textStyle = TextStyle(
                                        color = OnSurface,
                                        fontSize = 14.sp,
                                    ),
                                    cursorBrush = SolidColor(PrimaryContainer),
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .testTag("explore_search_input"),
                                )
                            }
                        }
                    }

                    Surface(
                        modifier = Modifier
                            .size(48.dp)
                            .clip(RoundedCornerShape(12.dp))
                            .testTag("explore_tune_button")
                            .clickable(onClick = onOpenFiltersModal),
                        shape = RoundedCornerShape(12.dp),
                        color = SurfaceContainerLowest,
                        shadowElevation = 2.dp,
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(
                                imageVector = Icons.Default.Tune,
                                contentDescription = "Filter options",
                                tint = Primary,
                                modifier = Modifier.size(22.dp),
                            )
                            if (uiState.selectedExploreFilters.isNotEmpty()) {
                                Box(
                                    modifier = Modifier
                                        .align(Alignment.TopEnd)
                                        .offset(x = (-10).dp, y = 10.dp)
                                        .size(8.dp)
                                        .clip(CircleShape)
                                        .background(PrimaryContainer),
                                )
                            }
                        }
                    }
                }
            }
        }

        // Segmented Mode Switcher
        item {
            CenteredExploreBlock {
                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = SurfaceContainer,
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(4.dp),
                        horizontalArrangement = Arrangement.spacedBy(4.dp),
                    ) {
                        ExploreSegment.entries.forEach { segment ->
                            val selected = segment == uiState.selectedExploreSegment
                            Surface(
                                modifier = Modifier
                                    .weight(1f)
                                    .height(40.dp)
                                    .clip(RoundedCornerShape(9.dp))
                                    .testTag("explore_segment_${segment.name.lowercase()}")
                                    .clickable { onSelectSegment(segment) },
                                shape = RoundedCornerShape(9.dp),
                                color = if (selected) SurfaceContainerLowest else Color.Transparent,
                                shadowElevation = if (selected) 2.dp else 0.dp,
                            ) {
                                Box(contentAlignment = Alignment.Center) {
                                    Text(
                                        text = "${segment.label} (${segment.countLabel})",
                                        style = MaterialTheme.typography.labelMedium.copy(
                                            fontWeight = if (selected) FontWeight.Bold else FontWeight.SemiBold,
                                        ),
                                        color = if (selected) Primary else OnSurfaceVariant,
                                        maxLines = 1,
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }

        // Horizontal Filter Chips Carousel
        if (uiState.selectedExploreSegment == ExploreSegment.CAMPAIGNS) {
            item {
                LazyRow(
                    contentPadding = PaddingValues(horizontal = 16.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    item {
                        Surface(
                            modifier = Modifier
                                .height(34.dp)
                                .clip(CircleShape)
                                .clickable(onClick = onOpenFiltersModal),
                            shape = CircleShape,
                            color = SurfaceContainer,
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 12.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(5.dp),
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Tune,
                                    contentDescription = null,
                                    tint = Primary,
                                    modifier = Modifier.size(16.dp),
                                )
                                Text(
                                    text = "Filters (${(uiState.selectedExploreFilters.size + 1).coerceAtLeast(1)})",
                                    style = MaterialTheme.typography.labelMedium,
                                    color = OnSurface,
                                )
                            }
                        }
                    }

                    items(ExploreFilterChip.entries) { chip ->
                        val active = chip in uiState.selectedExploreFilters
                        Surface(
                            modifier = Modifier
                                .height(34.dp)
                                .clip(CircleShape)
                                .testTag("filter_chip_${chip.name.lowercase()}")
                                .clickable { onToggleFilterChip(chip) },
                            shape = CircleShape,
                            color = if (active) PrimaryContainer else SurfaceContainerLowest,
                            shadowElevation = 1.dp,
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 13.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(5.dp),
                            ) {
                                if (active) {
                                    Icon(
                                        imageVector = Icons.Default.Check,
                                        contentDescription = null,
                                        tint = Color.White,
                                        modifier = Modifier.size(15.dp),
                                    )
                                } else if (chip == ExploreFilterChip.PUNE_MUMBAI) {
                                    Icon(
                                        imageVector = Icons.Default.LocationOn,
                                        contentDescription = null,
                                        tint = Outline,
                                        modifier = Modifier.size(15.dp),
                                    )
                                }
                                Text(
                                    text = chip.label,
                                    style = MaterialTheme.typography.labelMedium,
                                    color = if (active) Color.White else OnSurfaceVariant,
                                )
                            }
                        }
                    }
                }
            }

            // Live Match Alert Banner
            item {
                CenteredExploreBlock {
                    Surface(
                        shape = RoundedCornerShape(14.dp),
                        color = SecondaryFixed.copy(alpha = 0.55f),
                        shadowElevation = 1.dp,
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 12.dp, vertical = 10.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween,
                        ) {
                            Row(
                                modifier = Modifier.weight(1f),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(10.dp),
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(34.dp)
                                        .clip(CircleShape)
                                        .background(Primary),
                                    contentAlignment = Alignment.Center,
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.Bolt,
                                        contentDescription = null,
                                        tint = Color.White,
                                        modifier = Modifier.size(18.dp),
                                    )
                                }
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = "High Match for You",
                                        style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                                        color = OnPrimaryFixed,
                                    )
                                    Text(
                                        text = "3 brand campaigns align with your ${uiState.creatorEngagementRate} Engagement Rate",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = OnSecondaryFixedVariant,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis,
                                    )
                                }
                            }
                            Text(
                                text = "View",
                                style = MaterialTheme.typography.labelMedium.copy(
                                    fontWeight = FontWeight.Bold,
                                    textDecoration = TextDecoration.Underline,
                                ),
                                color = Primary,
                                modifier = Modifier
                                    .clip(RoundedCornerShape(8.dp))
                                    .clickable(onClick = onViewHighMatchClick)
                                    .padding(horizontal = 8.dp, vertical = 6.dp),
                            )
                        }
                    }
                }
            }
        }

        // Segment Feed Content
        when (uiState.selectedExploreSegment) {
            ExploreSegment.CAMPAIGNS -> {
                val campaigns = uiState.filteredExploreCampaigns
                if (campaigns.isEmpty()) {
                    item {
                        CenteredExploreBlock {
                            Surface(
                                shape = RoundedCornerShape(16.dp),
                                color = SurfaceContainerLowest,
                                shadowElevation = 1.dp,
                            ) {
                                Column(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(24.dp),
                                    horizontalAlignment = Alignment.CenterHorizontally,
                                    verticalArrangement = Arrangement.spacedBy(8.dp),
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.Search,
                                        contentDescription = null,
                                        tint = Outline,
                                        modifier = Modifier.size(32.dp),
                                    )
                                    Text(
                                        text = "No matching campaigns",
                                        style = MaterialTheme.typography.titleMedium,
                                        color = OnSurface,
                                    )
                                    Text(
                                        text = "Try clearing filters or searching a broader niche.",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = OnSurfaceVariant,
                                    )
                                    Button(
                                        onClick = onResetFilters,
                                        colors = ButtonDefaults.buttonColors(containerColor = PrimaryContainer),
                                    ) {
                                        Text("Reset Filters")
                                    }
                                }
                            }
                        }
                    }
                } else {
                    items(campaigns, key = { it.id }) { campaign ->
                        CenteredExploreBlock {
                            ExploreCampaignCard(
                                campaign = campaign,
                                onBookmarkClick = { onBookmarkClick(campaign.id) },
                                onApplyNowClick = { onApplyNowClick(campaign) },
                                onViewBriefClick = { onViewBriefClick(campaign) },
                            )
                        }
                    }
                }

                // Floating Regional Alert Card
                item {
                    CenteredExploreBlock {
                        Surface(
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(18.dp),
                            color = Color.Transparent,
                            shadowElevation = 6.dp,
                        ) {
                            Row(
                                modifier = Modifier
                                    .background(
                                        Brush.linearGradient(
                                            colors = listOf(OnSurface, DarkAlertGradientEnd),
                                        ),
                                    )
                                    .padding(16.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(12.dp),
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(40.dp)
                                        .clip(RoundedCornerShape(12.dp))
                                        .background(SunsetOrange.copy(alpha = 0.22f)),
                                    contentAlignment = Alignment.Center,
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.NotificationsActive,
                                        contentDescription = null,
                                        tint = SunsetOrange,
                                        modifier = Modifier.size(22.dp),
                                    )
                                }
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = "Never miss a gig!",
                                        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                                        color = Color.White,
                                    )
                                    Text(
                                        text = "Get pinged when new Skincare & Lifestyle campaigns drop in Maharashtra.",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = Color.White.copy(alpha = 0.8f),
                                        maxLines = 2,
                                    )
                                }
                                Surface(
                                    modifier = Modifier
                                        .height(40.dp)
                                        .clip(CircleShape)
                                        .testTag("toggle_gig_alerts_button")
                                        .clickable(onClick = onToggleGigAlerts),
                                    shape = CircleShape,
                                    color = if (uiState.gigAlertsEnabled) PrimaryContainer else SurfaceContainerLowest,
                                ) {
                                    Row(
                                        modifier = Modifier.padding(horizontal = 14.dp),
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(4.dp),
                                    ) {
                                        Text(
                                            text = if (uiState.gigAlertsEnabled) "Alerts On" else "Turn On",
                                            style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                                            color = if (uiState.gigAlertsEnabled) Color.White else OnSurface,
                                        )
                                        Icon(
                                            imageVector = Icons.Default.Done,
                                            contentDescription = null,
                                            tint = if (uiState.gigAlertsEnabled) Color.White else Primary,
                                            modifier = Modifier.size(16.dp),
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }

            ExploreSegment.BRANDS -> {
                items(uiState.filteredExploreBrands, key = { it.id }) { brand ->
                    CenteredExploreBlock {
                        ExploreBrandCard(
                            brand = brand,
                            onToggleFollow = { onToggleBrandFollow(brand.id) },
                        )
                    }
                }
            }

            ExploreSegment.CREATORS -> {
                items(uiState.filteredExploreCreators, key = { it.id }) { creator ->
                    CenteredExploreBlock {
                        ExploreCreatorCard(
                            creator = creator,
                            onToggleConnect = { onToggleCreatorConnect(creator.id) },
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun CenteredExploreBlock(content: @Composable () -> Unit) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp),
        contentAlignment = Alignment.Center,
    ) {
        Box(modifier = Modifier.fillMaxWidth().widthIn(max = 720.dp)) {
            content()
        }
    }
}

@Composable
private fun ExploreCampaignCard(
    campaign: Campaign,
    onBookmarkClick: () -> Unit,
    onApplyNowClick: () -> Unit,
    onViewBriefClick: () -> Unit,
) {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(14.dp))
            .clickable(onClick = onViewBriefClick),
        shape = RoundedCornerShape(14.dp),
        color = SurfaceContainerLowest,
        shadowElevation = 2.dp,
    ) {
        Column(modifier = Modifier.fillMaxWidth()) {
            if (campaign.isHighlightedMatch) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(4.dp)
                        .background(
                            Brush.horizontalGradient(
                                colors = listOf(PrimaryContainer, SunsetOrange, SecondaryContainer),
                            ),
                        ),
                )
            }

            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                // Brand Header
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.Top,
                ) {
                    Row(
                        modifier = Modifier.weight(1f),
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        BrandLogoImage(
                            url = campaign.brandLogoUrl,
                            contentDescription = campaign.brandName,
                            fallbackName = campaign.brandName,
                            modifier = Modifier.size(44.dp),
                        )
                        Column(modifier = Modifier.weight(1f)) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(4.dp),
                            ) {
                                Text(
                                    text = campaign.brandName,
                                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                                    color = OnSurface,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis,
                                )
                                if (campaign.isVerified) {
                                    Icon(
                                        imageVector = Icons.Default.Verified,
                                        contentDescription = "Verified Brand",
                                        tint = Primary,
                                        modifier = Modifier.size(16.dp),
                                    )
                                }
                            }
                            Text(
                                text = campaign.brandSubtitle,
                                style = MaterialTheme.typography.bodySmall,
                                color = Outline,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis,
                            )
                        }
                    }

                    val badgeBg = if (campaign.isUrgentBadge) ErrorContainer else SurfaceContainer
                    val badgeText = if (campaign.isUrgentBadge) OnErrorContainer else OnSurfaceVariant
                    val badgeIcon = when {
                        campaign.isUrgentBadge -> Icons.Default.Schedule
                        campaign.badgeLabel.contains("Fast") -> Icons.Default.LocalFireDepartment
                        else -> Icons.Default.Star
                    }
                    Surface(shape = CircleShape, color = badgeBg) {
                        Row(
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(4.dp),
                        ) {
                            Icon(
                                imageVector = badgeIcon,
                                contentDescription = null,
                                tint = badgeText,
                                modifier = Modifier.size(13.dp),
                            )
                            Text(
                                text = campaign.badgeLabel,
                                style = MaterialTheme.typography.labelSmall,
                                color = badgeText,
                            )
                        }
                    }
                }

                // Title & Chips
                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Text(
                        text = campaign.title,
                        style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.ExtraBold),
                        color = OnSurface,
                    )
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                    ) {
                        val isBarter = campaign.compensationType == CompensationType.BARTER_PLUS_PAID
                        Surface(
                            shape = RoundedCornerShape(8.dp),
                            color = if (isBarter) TertiaryFixed else EmeraldPaidBg,
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(4.dp),
                            ) {
                                Icon(
                                    imageVector = if (isBarter) Icons.Default.SyncAlt else Icons.Default.Payments,
                                    contentDescription = null,
                                    tint = if (isBarter) Tertiary else EmeraldPaidText,
                                    modifier = Modifier.size(14.dp),
                                )
                                Text(
                                    text = campaign.compensationLabel,
                                    style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                                    color = if (isBarter) Tertiary else EmeraldPaidText,
                                )
                            }
                        }

                        Surface(shape = RoundedCornerShape(8.dp), color = SurfaceContainer) {
                            Row(
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(4.dp),
                            ) {
                                Icon(
                                    imageVector = when {
                                        campaign.deliverableBadge.contains("YT") -> Icons.Default.SmartDisplay
                                        campaign.deliverableBadge.contains("Taste") -> Icons.Default.Videocam
                                        else -> Icons.Default.Movie
                                    },
                                    contentDescription = null,
                                    tint = OnSurfaceVariant,
                                    modifier = Modifier.size(14.dp),
                                )
                                Text(
                                    text = campaign.deliverableBadge,
                                    style = MaterialTheme.typography.labelMedium,
                                    color = OnSurfaceVariant,
                                )
                            }
                        }
                    }
                }

                // Eligibility Matrix
                Surface(
                    shape = RoundedCornerShape(10.dp),
                    color = SurfaceContainerLow,
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(12.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp),
                    ) {
                        MatrixRow(
                            icon = when {
                                campaign.id == "exp_urbankicks" -> Icons.Default.Tune
                                campaign.id == "exp_snackright" -> Icons.Default.Person
                                else -> Icons.Default.Group
                            },
                            label = when {
                                campaign.id == "exp_urbankicks" -> "Content Category"
                                campaign.id == "exp_snackright" -> "Target Tier"
                                else -> "Follower Target"
                            },
                            value = campaign.followerTargetBadge,
                            valueColor = OnSurface,
                        )
                        MatrixRow(
                            icon = when {
                                campaign.id == "exp_urbankicks" -> Icons.Default.PinDrop
                                campaign.id == "exp_snackright" -> Icons.Default.Inventory2
                                else -> Icons.Default.QueryStats
                            },
                            label = when {
                                campaign.id == "exp_urbankicks" -> "Geographic Scope"
                                campaign.id == "exp_snackright" -> "Hamper Value"
                                else -> "Min Engagement Rate"
                            },
                            value = when {
                                campaign.id == "exp_urbankicks" -> campaign.brandLocation
                                campaign.id == "exp_snackright" -> campaign.compensationSubLabel
                                else -> campaign.minEngagementRate
                            },
                            valueColor = if (campaign.id == "exp_kaveri") Primary else OnSurface,
                        )
                    }
                }

                // Shortlist Ribbon if present
                if (campaign.shortlistInfo != null && campaign.slotsLeft != null) {
                    Surface(
                        shape = RoundedCornerShape(10.dp),
                        color = SecondaryFixed.copy(alpha = 0.45f),
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 10.dp, vertical = 7.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(6.dp),
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Checklist,
                                    contentDescription = null,
                                    tint = Secondary,
                                    modifier = Modifier.size(16.dp),
                                )
                                Text(
                                    text = buildAnnotatedString {
                                        append("12 applied • ")
                                        withStyle(SpanStyle(fontWeight = FontWeight.Bold)) {
                                            append("3 shortlisted")
                                        }
                                    },
                                    style = MaterialTheme.typography.labelSmall,
                                    color = OnSecondaryFixedVariant,
                                )
                            }
                            Text(
                                text = campaign.slotsLeft,
                                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                color = Secondary,
                            )
                        }
                    }
                }

                // Action Footer
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    when {
                        campaign.id == "exp_urbankicks" -> {
                            Surface(
                                modifier = Modifier
                                    .height(42.dp)
                                    .clip(CircleShape)
                                    .clickable(onClick = onViewBriefClick),
                                shape = CircleShape,
                                color = SurfaceContainer,
                            ) {
                                Box(
                                    modifier = Modifier.padding(horizontal = 16.dp),
                                    contentAlignment = Alignment.Center,
                                ) {
                                    Text(
                                        text = "View Brief",
                                        style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.SemiBold),
                                        color = OnSurface,
                                    )
                                }
                            }
                        }
                        campaign.fastApprovalText != null -> {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(5.dp),
                            ) {
                                Icon(
                                    imageVector = Icons.Default.VerifiedUser,
                                    contentDescription = null,
                                    tint = Outline,
                                    modifier = Modifier.size(17.dp),
                                )
                                Text(
                                    text = campaign.fastApprovalText,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = Outline,
                                )
                            }
                        }
                        else -> {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(6.dp),
                            ) {
                                Box(modifier = Modifier.width(50.dp).height(24.dp)) {
                                    ApplicantBadge("AK", Primary.copy(alpha = 0.18f), Primary, Modifier.offset(x = 0.dp))
                                    ApplicantBadge("SM", SecondaryContainer.copy(alpha = 0.25f), Secondary, Modifier.offset(x = 14.dp))
                                    ApplicantBadge("+${campaign.applicantsCount - 2}", TertiaryFixed, Tertiary, Modifier.offset(x = 28.dp))
                                }
                                Text(
                                    text = "applied",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = OnSurfaceVariant,
                                )
                            }
                        }
                    }

                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                    ) {
                        Box(
                            modifier = Modifier
                                .size(48.dp)
                                .clip(CircleShape)
                                .testTag("bookmark_${campaign.id}")
                                .clickable(onClick = onBookmarkClick),
                            contentAlignment = Alignment.Center,
                        ) {
                            Icon(
                                imageVector = if (campaign.isBookmarked) Icons.Default.Bookmark else Icons.Default.BookmarkBorder,
                                contentDescription = "Bookmark ${campaign.brandName} campaign",
                                tint = if (campaign.isBookmarked) PrimaryContainer else Outline,
                                modifier = Modifier.size(22.dp),
                            )
                        }

                        Button(
                            onClick = onApplyNowClick,
                            modifier = Modifier
                                .height(42.dp)
                                .testTag("apply_${campaign.id}"),
                            shape = CircleShape,
                            colors = ButtonDefaults.buttonColors(
                                containerColor = if (campaign.hasApplied) EmeraldPaidText else PrimaryContainer,
                                contentColor = Color.White,
                            ),
                            contentPadding = PaddingValues(horizontal = 18.dp),
                        ) {
                            Text(
                                text = if (campaign.hasApplied) "Applied ✓" else "Apply Now",
                                style = MaterialTheme.typography.labelLarge,
                            )
                            if (!campaign.hasApplied) {
                                Spacer(modifier = Modifier.width(4.dp))
                                Icon(
                                    imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                                    contentDescription = null,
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
private fun MatrixRow(
    icon: ImageVector,
    label: String,
    value: String,
    valueColor: Color,
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(6.dp),
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = Outline,
                modifier = Modifier.size(16.dp),
            )
            Text(
                text = label,
                style = MaterialTheme.typography.bodySmall,
                color = OnSurfaceVariant,
            )
        }
        Text(
            text = value,
            style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.SemiBold),
            color = valueColor,
        )
    }
}

@Composable
private fun ApplicantBadge(
    label: String,
    bgColor: Color,
    textColor: Color,
    modifier: Modifier = Modifier,
) {
    Box(
        modifier = modifier
            .size(24.dp)
            .clip(CircleShape)
            .background(bgColor)
            .border(1.5.dp, SurfaceContainerLowest, CircleShape),
        contentAlignment = Alignment.Center,
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall.copy(fontSize = 9.sp),
            color = textColor,
        )
    }
}

@Composable
private fun ExploreBrandCard(
    brand: ExploreBrand,
    onToggleFollow: () -> Unit,
) {
    Surface(
        shape = RoundedCornerShape(14.dp),
        color = SurfaceContainerLowest,
        shadowElevation = 2.dp,
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Row(
                modifier = Modifier.weight(1f),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                BrandLogoImage(
                    url = brand.logoUrl,
                    contentDescription = brand.name,
                    fallbackName = brand.name,
                    modifier = Modifier.size(48.dp),
                )
                Column(modifier = Modifier.weight(1f)) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp),
                    ) {
                        Text(
                            text = brand.name,
                            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                            color = OnSurface,
                        )
                        if (brand.isVerified) {
                            Icon(
                                imageVector = Icons.Default.Verified,
                                contentDescription = "Verified",
                                tint = Primary,
                                modifier = Modifier.size(15.dp),
                            )
                        }
                    }
                    Text(
                        text = "${brand.category} • ${brand.city}",
                        style = MaterialTheme.typography.bodySmall,
                        color = OnSurfaceVariant,
                    )
                    Text(
                        text = "${brand.activeCampaignsCount} live gigs • ${brand.avgPayoutRange}",
                        style = MaterialTheme.typography.labelSmall,
                        color = EmeraldPaidText,
                    )
                }
            }
            Button(
                onClick = onToggleFollow,
                shape = CircleShape,
                colors = ButtonDefaults.buttonColors(
                    containerColor = if (brand.isFollowing) SurfaceContainerHigh else PrimaryContainer,
                    contentColor = if (brand.isFollowing) Primary else Color.White,
                ),
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
            ) {
                Text(
                    text = if (brand.isFollowing) "Following ✓" else "Follow",
                    style = MaterialTheme.typography.labelMedium,
                )
            }
        }
    }
}

@Composable
private fun ExploreCreatorCard(
    creator: ExploreCreator,
    onToggleConnect: () -> Unit,
) {
    Surface(
        shape = RoundedCornerShape(14.dp),
        color = SurfaceContainerLowest,
        shadowElevation = 2.dp,
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Row(
                modifier = Modifier.weight(1f),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Box(
                    modifier = Modifier
                        .size(48.dp)
                        .clip(CircleShape)
                        .background(SecondaryFixed),
                    contentAlignment = Alignment.Center,
                ) {
                    Text(
                        text = creator.initials,
                        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                        color = Primary,
                    )
                }
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = creator.name,
                        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                        color = OnSurface,
                    )
                    Text(
                        text = "${creator.handle} • ${creator.city}",
                        style = MaterialTheme.typography.bodySmall,
                        color = Outline,
                    )
                    Text(
                        text = "${creator.followers} • ${creator.engagementRate} ER • ${creator.niche}",
                        style = MaterialTheme.typography.labelSmall,
                        color = Primary,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                    )
                }
            }
            Button(
                onClick = onToggleConnect,
                shape = CircleShape,
                colors = ButtonDefaults.buttonColors(
                    containerColor = if (creator.isConnected) SurfaceContainerHigh else PrimaryContainer,
                    contentColor = if (creator.isConnected) Primary else Color.White,
                ),
                contentPadding = PaddingValues(horizontal = 14.dp, vertical = 8.dp),
            ) {
                Text(
                    text = if (creator.isConnected) "Connected" else "Connect",
                    style = MaterialTheme.typography.labelMedium,
                )
            }
        }
    }
}
