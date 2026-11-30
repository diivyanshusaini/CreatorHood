package com.example.ui.screens

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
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
import androidx.compose.material.icons.automirrored.filled.Chat
import androidx.compose.material.icons.filled.AccountBalanceWallet
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Gavel
import androidx.compose.material.icons.filled.Handshake
import androidx.compose.material.icons.filled.HourglassTop
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.PhoneInTalk
import androidx.compose.material.icons.filled.PriorityHigh
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material.icons.filled.Shield
import androidx.compose.material.icons.filled.TaskAlt
import androidx.compose.material.icons.filled.Timer
import androidx.compose.material.icons.filled.Tune
import androidx.compose.material.icons.filled.UploadFile
import androidx.compose.material.icons.filled.Verified
import androidx.compose.material.icons.filled.Visibility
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
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.model.ActiveCollab
import com.example.model.AppliedCollab
import com.example.model.CollabPipelineTab
import com.example.model.CompletedCollab
import com.example.model.MilestoneStatus
import com.example.model.MilestoneStep
import com.example.model.ShortlistedOffer
import com.example.ui.components.BrandLogoImage
import com.example.ui.state.CreatorHoodUiState
import com.example.ui.state.formatInr
import com.example.ui.theme.EmeraldPaidBg
import com.example.ui.theme.EmeraldPaidText
import com.example.ui.theme.InverseOnSurface
import com.example.ui.theme.InverseSurface
import com.example.ui.theme.OnSecondary
import com.example.ui.theme.OnSecondaryFixed
import com.example.ui.theme.OnSurface
import com.example.ui.theme.OnSurfaceVariant
import com.example.ui.theme.OnTertiary
import com.example.ui.theme.OnTertiaryFixed
import com.example.ui.theme.OnTertiaryFixedVariant
import com.example.ui.theme.Outline
import com.example.ui.theme.Primary
import com.example.ui.theme.PrimaryContainer
import com.example.ui.theme.Secondary
import com.example.ui.theme.SecondaryContainer
import com.example.ui.theme.SecondaryFixed
import com.example.ui.theme.SecondaryFixedDim
import com.example.ui.theme.SurfaceBright
import com.example.ui.theme.SurfaceContainer
import com.example.ui.theme.SurfaceContainerHigh
import com.example.ui.theme.SurfaceContainerHighest
import com.example.ui.theme.SurfaceContainerLow
import com.example.ui.theme.SurfaceContainerLowest
import com.example.ui.theme.SurfaceVariant
import com.example.ui.theme.Tertiary
import com.example.ui.theme.TertiaryContainer
import com.example.ui.theme.TertiaryFixed
import com.example.ui.theme.TertiaryFixedDim

@Composable
fun CollaborationsHubScreen(
    uiState: CreatorHoodUiState,
    onSelectCollabTab: (CollabPipelineTab) -> Unit,
    onViewLedgerClick: () -> Unit,
    onUploadDraftClick: (String) -> Unit,
    onChatWithBrandClick: (String) -> Unit,
    onViewOfferBriefClick: (ShortlistedOffer) -> Unit,
    onAcceptOfferClick: (String) -> Unit,
    onRescheduleCallClick: (String) -> Unit,
    modifier: Modifier = Modifier,
) {
    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(top = 10.dp, bottom = 24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        // Header Title Block
        item {
            CenteredCollabBlock {
                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Surface(shape = CircleShape, color = SecondaryFixed) {
                            Row(
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 5.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(6.dp),
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Handshake,
                                    contentDescription = null,
                                    tint = Primary,
                                    modifier = Modifier.size(16.dp),
                                )
                                Text(
                                    text = "Brand Deal Engine",
                                    style = MaterialTheme.typography.labelMedium,
                                    color = OnSecondaryFixed,
                                )
                            }
                        }

                        Surface(shape = CircleShape, color = SurfaceContainerHigh) {
                            Row(
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(6.dp),
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(8.dp)
                                        .clip(CircleShape)
                                        .background(TertiaryContainer),
                                )
                                Text(
                                    text = "Live Escrow Active",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = OnSurfaceVariant,
                                )
                            }
                        }
                    }

                    Text(
                        text = "Collaborations Workspace",
                        style = MaterialTheme.typography.headlineLarge.copy(
                            fontSize = 26.sp,
                            fontWeight = FontWeight.ExtraBold,
                        ),
                        color = OnSurface,
                    )
                    Text(
                        text = "Track campaigns, contracts, deliverables & payments in INR",
                        style = MaterialTheme.typography.bodyMedium,
                        color = OnSurfaceVariant,
                    )
                }
            }
        }

        // Payout Summary Cosmic Pill Banner
        item {
            CenteredCollabBlock {
                Surface(
                    shape = RoundedCornerShape(16.dp),
                    color = InverseSurface,
                    shadowElevation = 6.dp,
                ) {
                    Box(modifier = Modifier.fillMaxWidth()) {
                        Canvas(modifier = Modifier.matchParentSize()) {
                            drawCircle(
                                brush = Brush.radialGradient(
                                    colors = listOf(PrimaryContainer.copy(alpha = 0.25f), Color.Transparent),
                                    center = Offset(size.width * 0.92f, size.height * 0.9f),
                                    radius = size.width * 0.45f,
                                ),
                            )
                        }

                        Column(
                            modifier = Modifier.padding(16.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp),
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
                                        imageVector = Icons.Default.AccountBalanceWallet,
                                        contentDescription = null,
                                        tint = SecondaryFixed,
                                        modifier = Modifier.size(18.dp),
                                    )
                                    Text(
                                        text = "NOVEMBER PAYOUTS",
                                        style = MaterialTheme.typography.labelMedium,
                                        color = SecondaryFixed,
                                    )
                                }
                                Surface(
                                    shape = CircleShape,
                                    color = Color.White.copy(alpha = 0.1f),
                                ) {
                                    Row(
                                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp),
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(4.dp),
                                    ) {
                                        Icon(
                                            imageVector = Icons.Default.Verified,
                                            contentDescription = null,
                                            tint = SecondaryFixedDim,
                                            modifier = Modifier.size(12.dp),
                                        )
                                        Text(
                                            text = "UPI Linked",
                                            style = MaterialTheme.typography.labelSmall,
                                            color = SurfaceBright,
                                        )
                                    }
                                }
                            }

                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.Bottom,
                            ) {
                                Column {
                                    Text(
                                        text = "₹${formatInr(uiState.clearedMonthlyInr)}",
                                        style = MaterialTheme.typography.displayLarge.copy(fontWeight = FontWeight.Black),
                                        color = SurfaceBright,
                                    )
                                    Text(
                                        text = "Cleared to Bank this Month",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = SurfaceVariant,
                                    )
                                }
                                Column(horizontalAlignment = Alignment.End) {
                                    Text(
                                        text = "₹${formatInr(uiState.escrowInr)}",
                                        style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.Bold),
                                        color = TertiaryFixed,
                                    )
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(3.dp),
                                    ) {
                                        Icon(
                                            imageVector = Icons.Default.Lock,
                                            contentDescription = null,
                                            tint = TertiaryFixedDim,
                                            modifier = Modifier.size(13.dp),
                                        )
                                        Text(
                                            text = "In Escrow",
                                            style = MaterialTheme.typography.labelSmall,
                                            color = TertiaryFixedDim,
                                        )
                                    }
                                }
                            }

                            Surface(
                                shape = RoundedCornerShape(10.dp),
                                color = Color.White.copy(alpha = 0.1f),
                            ) {
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(horizontal = 12.dp, vertical = 8.dp),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically,
                                ) {
                                    Text(
                                        text = uiState.upiId,
                                        style = MaterialTheme.typography.bodySmall.copy(fontFamily = FontFamily.Monospace),
                                        color = SurfaceVariant,
                                    )
                                    Row(
                                        modifier = Modifier
                                            .clip(RoundedCornerShape(6.dp))
                                            .testTag("view_ledger_button")
                                            .clickable(onClick = onViewLedgerClick)
                                            .padding(horizontal = 4.dp, vertical = 2.dp),
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(3.dp),
                                    ) {
                                        Text(
                                            text = "View Ledger",
                                            style = MaterialTheme.typography.labelSmall,
                                            color = SecondaryFixed,
                                        )
                                        Icon(
                                            imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                                            contentDescription = null,
                                            tint = SecondaryFixed,
                                            modifier = Modifier.size(14.dp),
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }

        // Segmented Scrollable Pipeline Tabs
        item {
            LazyRow(
                contentPadding = PaddingValues(horizontal = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                item {
                    Surface(
                        shape = CircleShape,
                        color = SurfaceContainer,
                    ) {
                        Row(
                            modifier = Modifier.padding(4.dp),
                            horizontalArrangement = Arrangement.spacedBy(6.dp),
                        ) {
                            CollabPipelineTab.entries.forEach { tab ->
                                val selected = tab == uiState.selectedCollabTab
                                val badgeCount = when (tab) {
                                    CollabPipelineTab.ACTIVE -> uiState.activeCollabs.size
                                    CollabPipelineTab.SHORTLISTED -> uiState.shortlistedOffers.size
                                    CollabPipelineTab.APPLIED -> uiState.appliedCollabs.size
                                    CollabPipelineTab.COMPLETED -> uiState.completedCollabs.size + 6
                                }
                                Surface(
                                    modifier = Modifier
                                        .height(38.dp)
                                        .clip(CircleShape)
                                        .testTag("collab_tab_${tab.name.lowercase()}")
                                        .clickable { onSelectCollabTab(tab) },
                                    shape = CircleShape,
                                    color = if (selected) PrimaryContainer else Color.Transparent,
                                    shadowElevation = if (selected) 2.dp else 0.dp,
                                ) {
                                    Row(
                                        modifier = Modifier.padding(horizontal = 14.dp),
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                                    ) {
                                        if (tab == CollabPipelineTab.ACTIVE) {
                                            Icon(
                                                imageVector = Icons.Default.LocalFireDepartment,
                                                contentDescription = null,
                                                tint = if (selected) OnSecondary else OnSurfaceVariant,
                                                modifier = Modifier.size(15.dp),
                                            )
                                        }
                                        if (tab == CollabPipelineTab.SHORTLISTED && !selected) {
                                            Text(
                                                text = tab.label,
                                                style = MaterialTheme.typography.labelMedium,
                                                color = OnSurfaceVariant,
                                            )
                                            Surface(
                                                shape = CircleShape,
                                                color = TertiaryContainer,
                                            ) {
                                                Text(
                                                    text = badgeCount.toString(),
                                                    style = MaterialTheme.typography.labelSmall,
                                                    color = OnTertiary,
                                                    modifier = Modifier.padding(horizontal = 6.dp, vertical = 1.dp),
                                                )
                                            }
                                        } else {
                                            Text(
                                                text = "${tab.label} ($badgeCount)",
                                                style = MaterialTheme.typography.labelMedium,
                                                color = if (selected) OnSecondary else OnSurfaceVariant,
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }

        // Pipeline Content
        when (uiState.selectedCollabTab) {
            CollabPipelineTab.ACTIVE -> {
                item {
                    CenteredCollabBlock {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(6.dp),
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(8.dp)
                                        .clip(CircleShape)
                                        .background(PrimaryContainer),
                                )
                                Text(
                                    text = "IMMEDIATE DELIVERABLE",
                                    style = MaterialTheme.typography.labelLarge.copy(
                                        fontWeight = FontWeight.ExtraBold,
                                        letterSpacing = 0.7.sp,
                                    ),
                                    color = OnSurface,
                                )
                            }
                            Surface(shape = CircleShape, color = TertiaryFixed) {
                                Row(
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(3.dp),
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.Timer,
                                        contentDescription = null,
                                        tint = Tertiary,
                                        modifier = Modifier.size(13.dp),
                                    )
                                    Text(
                                        text = uiState.activeCollabs.firstOrNull()?.dueBadge ?: "Due in 4 hrs",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = Tertiary,
                                    )
                                }
                            }
                        }
                    }
                }

                items(uiState.activeCollabs, key = { it.id }) { collab ->
                    CenteredCollabBlock {
                        ActiveCollabCard(
                            collab = collab,
                            onUploadDraftClick = { onUploadDraftClick(collab.id) },
                            onChatClick = { onChatWithBrandClick("thread_kaveri") },
                        )
                    }
                }

                // Shortlisted Offers Preview Section (faithful to Stitch Collaborations_Hub.html)
                if (uiState.shortlistedOffers.isNotEmpty()) {
                    item {
                        CenteredCollabBlock {
                            ShortlistedSectionHeader(
                                count = uiState.shortlistedOffers.size,
                                onFilterClick = { onSelectCollabTab(CollabPipelineTab.SHORTLISTED) },
                            )
                        }
                    }
                    items(uiState.shortlistedOffers, key = { "preview_${it.id}" }) { offer ->
                        CenteredCollabBlock {
                            ShortlistedOfferCard(
                                offer = offer,
                                onViewBriefClick = { onViewOfferBriefClick(offer) },
                                onAcceptOfferClick = { onAcceptOfferClick(offer.id) },
                                onRescheduleClick = { onRescheduleCallClick(offer.id) },
                            )
                        }
                    }
                }

                // Applied & In Review Preview Section
                if (uiState.appliedCollabs.isNotEmpty()) {
                    item {
                        CenteredCollabBlock {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically,
                            ) {
                                Text(
                                    text = "Applied & In Review",
                                    style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.Bold),
                                    color = OnSurface,
                                )
                                Text(
                                    text = "View All (${uiState.appliedCollabs.size})",
                                    style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                    color = Primary,
                                    modifier = Modifier
                                        .clip(RoundedCornerShape(6.dp))
                                        .clickable { onSelectCollabTab(CollabPipelineTab.APPLIED) }
                                        .padding(4.dp),
                                )
                            }
                        }
                    }
                    item {
                        CenteredCollabBlock {
                            AppliedCollabRowCard(item = uiState.appliedCollabs.first())
                        }
                    }
                }
            }

            CollabPipelineTab.SHORTLISTED -> {
                item {
                    CenteredCollabBlock {
                        ShortlistedSectionHeader(
                            count = uiState.shortlistedOffers.size,
                            onFilterClick = {},
                        )
                    }
                }
                items(uiState.shortlistedOffers, key = { it.id }) { offer ->
                    CenteredCollabBlock {
                        ShortlistedOfferCard(
                            offer = offer,
                            onViewBriefClick = { onViewOfferBriefClick(offer) },
                            onAcceptOfferClick = { onAcceptOfferClick(offer.id) },
                            onRescheduleClick = { onRescheduleCallClick(offer.id) },
                        )
                    }
                }
            }

            CollabPipelineTab.APPLIED -> {
                items(uiState.appliedCollabs, key = { it.id }) { applied ->
                    CenteredCollabBlock {
                        AppliedCollabRowCard(item = applied)
                    }
                }
            }

            CollabPipelineTab.COMPLETED -> {
                items(uiState.completedCollabs, key = { it.id }) { completed ->
                    CenteredCollabBlock {
                        CompletedCollabRowCard(item = completed)
                    }
                }
            }
        }

        // Creatorhood 100% Escrow Shield Card
        item {
            CenteredCollabBlock {
                Surface(
                    shape = RoundedCornerShape(14.dp),
                    color = SurfaceContainer,
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(14.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                    ) {
                        Box(
                            modifier = Modifier
                                .size(40.dp)
                                .clip(CircleShape)
                                .background(SecondaryFixed),
                            contentAlignment = Alignment.Center,
                        ) {
                            Icon(
                                imageVector = Icons.Default.Gavel,
                                contentDescription = null,
                                tint = Primary,
                                modifier = Modifier.size(20.dp),
                            )
                        }
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "Creatorhood 100% Escrow Shield",
                                style = MaterialTheme.typography.titleMedium.copy(
                                    fontSize = 15.sp,
                                    fontWeight = FontWeight.Bold,
                                ),
                                color = OnSurface,
                            )
                            Text(
                                text = "All collaborations carry guaranteed payouts locked prior to script creation.",
                                style = MaterialTheme.typography.bodySmall,
                                color = OnSurfaceVariant,
                            )
                        }
                        Icon(
                            imageVector = Icons.Default.Shield,
                            contentDescription = null,
                            tint = OnSurfaceVariant,
                            modifier = Modifier.size(20.dp),
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun CenteredCollabBlock(content: @Composable () -> Unit) {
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
private fun ActiveCollabCard(
    collab: ActiveCollab,
    onUploadDraftClick: () -> Unit,
    onChatClick: () -> Unit,
) {
    Surface(
        shape = RoundedCornerShape(16.dp),
        color = SurfaceContainerLowest,
        shadowElevation = 4.dp,
    ) {
        Row(modifier = Modifier.height(IntrinsicSize.Min)) {
            // Left 6.dp Primary Accent Ribbon
            Box(
                modifier = Modifier
                    .width(6.dp)
                    .fillMaxHeight()
                    .background(PrimaryContainer),
            )

            Column(
                modifier = Modifier
                    .weight(1f)
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp),
            ) {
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
                            url = collab.brandLogoUrl,
                            contentDescription = collab.brandName,
                            fallbackName = collab.brandName,
                            modifier = Modifier.size(48.dp),
                        )
                        Column(modifier = Modifier.weight(1f)) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(4.dp),
                            ) {
                                Text(
                                    text = collab.brandName,
                                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                                    color = OnSurface,
                                )
                                if (collab.isVerified) {
                                    Icon(
                                        imageVector = Icons.Default.Verified,
                                        contentDescription = "Verified Brand",
                                        tint = Primary,
                                        modifier = Modifier.size(16.dp),
                                    )
                                }
                            }
                            Text(
                                text = collab.campaignSubtitle,
                                style = MaterialTheme.typography.bodySmall,
                                color = OnSurfaceVariant,
                            )
                        }
                    }

                    Surface(shape = CircleShape, color = SecondaryFixed) {
                        Text(
                            text = "₹${formatInr(collab.payoutInr)}",
                            style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                            color = Primary,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
                        )
                    }
                }

                // Contract Deliverables Roadmap
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Text(
                        text = "CONTRACT DELIVERABLES ROADMAP",
                        style = MaterialTheme.typography.labelSmall,
                        color = OnSurfaceVariant,
                    )
                    collab.milestones.forEachIndexed { index, step ->
                        MilestoneTimelineItem(
                            step = step,
                            isLast = index == collab.milestones.lastIndex,
                        )
                    }
                }

                // Action Buttons
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Button(
                        onClick = onUploadDraftClick,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(48.dp)
                            .testTag("upload_draft_reel_button"),
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = if (collab.draftSubmitted) EmeraldPaidText else PrimaryContainer,
                            contentColor = OnSecondary,
                        ),
                    ) {
                        Icon(
                            imageVector = Icons.Default.UploadFile,
                            contentDescription = null,
                            modifier = Modifier.size(20.dp),
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = if (collab.draftSubmitted) "Update Draft Reel Link" else "Upload Draft Reel",
                            style = MaterialTheme.typography.labelLarge,
                        )
                    }

                    Button(
                        onClick = onChatClick,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(48.dp)
                            .testTag("chat_brand_manager_button"),
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = SurfaceContainerLow,
                            contentColor = Primary,
                        ),
                        elevation = ButtonDefaults.buttonElevation(defaultElevation = 0.dp),
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.Chat,
                            contentDescription = null,
                            modifier = Modifier.size(20.dp),
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "Chat with Brand Manager",
                            style = MaterialTheme.typography.labelLarge,
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun MilestoneTimelineItem(
    step: MilestoneStep,
    isLast: Boolean,
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(IntrinsicSize.Min),
        horizontalArrangement = Arrangement.spacedBy(10.dp),
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.width(22.dp),
        ) {
            val circleColor = when (step.status) {
                MilestoneStatus.COMPLETED -> SecondaryContainer
                MilestoneStatus.URGENT_ACTION -> TertiaryContainer
                MilestoneStatus.PENDING -> SurfaceContainerHighest
            }
            val iconTint = when (step.status) {
                MilestoneStatus.COMPLETED -> OnSecondary
                MilestoneStatus.URGENT_ACTION -> OnTertiary
                MilestoneStatus.PENDING -> OnSurfaceVariant
            }
            val icon = when (step.status) {
                MilestoneStatus.COMPLETED -> Icons.Default.Check
                MilestoneStatus.URGENT_ACTION -> Icons.Default.PriorityHigh
                MilestoneStatus.PENDING -> if (step.stepNumber == 4) Icons.Default.Lock else Icons.Default.Schedule
            }

            Box(
                modifier = Modifier
                    .size(22.dp)
                    .clip(CircleShape)
                    .background(circleColor),
                contentAlignment = Alignment.Center,
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = iconTint,
                    modifier = Modifier.size(13.dp),
                )
            }
            if (!isLast) {
                Box(
                    modifier = Modifier
                        .width(2.dp)
                        .weight(1f)
                        .padding(vertical = 2.dp)
                        .background(SurfaceContainerHighest),
                )
            }
        }

        val isUrgent = step.status == MilestoneStatus.URGENT_ACTION
        val isPending = step.status == MilestoneStatus.PENDING

        Column(
            modifier = Modifier
                .weight(1f)
                .then(
                    if (isUrgent) {
                        Modifier
                            .clip(RoundedCornerShape(10.dp))
                            .background(TertiaryFixed.copy(alpha = 0.45f))
                            .padding(10.dp)
                    } else {
                        Modifier.padding(bottom = if (isLast) 0.dp else 8.dp)
                    },
                ),
            verticalArrangement = Arrangement.spacedBy(2.dp),
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text(
                    text = step.title,
                    style = MaterialTheme.typography.labelMedium.copy(
                        fontWeight = if (isUrgent) FontWeight.ExtraBold else FontWeight.Bold,
                    ),
                    color = when {
                        isUrgent -> Tertiary
                        isPending -> OnSurface.copy(alpha = 0.7f)
                        else -> OnSurface
                    },
                    modifier = Modifier.weight(1f),
                )
                if (isUrgent) {
                    Surface(shape = RoundedCornerShape(4.dp), color = TertiaryFixed) {
                        Text(
                            text = step.dateOrTag,
                            style = MaterialTheme.typography.labelSmall,
                            color = OnTertiaryFixedVariant,
                            modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp),
                        )
                    }
                } else {
                    Text(
                        text = step.dateOrTag,
                        style = MaterialTheme.typography.labelSmall,
                        color = OnSurfaceVariant.copy(alpha = if (isPending) 0.7f else 1f),
                    )
                }
            }
            Text(
                text = step.subtitle,
                style = MaterialTheme.typography.bodySmall,
                color = when {
                    isUrgent -> OnTertiaryFixedVariant
                    isPending -> OnSurfaceVariant.copy(alpha = 0.7f)
                    else -> OnSurfaceVariant
                },
            )
        }
    }
}

@Composable
private fun ShortlistedSectionHeader(
    count: Int,
    onFilterClick: () -> Unit,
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
            Text(
                text = "Shortlisted Offers",
                style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.Bold),
                color = OnSurface,
            )
            Surface(shape = CircleShape, color = TertiaryContainer) {
                Text(
                    text = "$count PENDING",
                    style = MaterialTheme.typography.labelSmall,
                    color = OnTertiary,
                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp),
                )
            }
        }
        Row(
            modifier = Modifier
                .clip(RoundedCornerShape(6.dp))
                .clickable(onClick = onFilterClick)
                .padding(4.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(3.dp),
        ) {
            Text(
                text = "Filter",
                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                color = Primary,
            )
            Icon(
                imageVector = Icons.Default.Tune,
                contentDescription = null,
                tint = Primary,
                modifier = Modifier.size(16.dp),
            )
        }
    }
}

@Composable
private fun ShortlistedOfferCard(
    offer: ShortlistedOffer,
    onViewBriefClick: () -> Unit,
    onAcceptOfferClick: () -> Unit,
    onRescheduleClick: () -> Unit,
) {
    Surface(
        shape = RoundedCornerShape(16.dp),
        color = SurfaceContainerLowest,
        shadowElevation = 2.dp,
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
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
                        url = offer.brandLogoUrl,
                        contentDescription = offer.brandName,
                        fallbackName = offer.brandName,
                        modifier = Modifier.size(48.dp),
                    )
                    Column(modifier = Modifier.weight(1f)) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(4.dp),
                        ) {
                            Text(
                                text = offer.brandName,
                                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                                color = OnSurface,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis,
                            )
                            if (offer.isHot) {
                                Icon(
                                    imageVector = Icons.Default.LocalFireDepartment,
                                    contentDescription = null,
                                    tint = TertiaryContainer,
                                    modifier = Modifier.size(15.dp),
                                )
                            } else if (offer.isVerified) {
                                Icon(
                                    imageVector = Icons.Default.Verified,
                                    contentDescription = "Verified",
                                    tint = Primary,
                                    modifier = Modifier.size(16.dp),
                                )
                            }
                        }
                        Text(
                            text = offer.campaignSummary,
                            style = MaterialTheme.typography.bodySmall,
                            color = OnSurfaceVariant,
                        )
                    }
                }

                Column(horizontalAlignment = Alignment.End) {
                    Text(
                        text = offer.payoutLabel,
                        style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.ExtraBold),
                        color = OnSurface,
                    )
                    Text(
                        text = offer.payoutSubLabel,
                        style = MaterialTheme.typography.labelSmall,
                        color = OnSurfaceVariant,
                    )
                }
            }

            if (!offer.hasCallSlot && offer.urgencyText != null) {
                Surface(
                    shape = RoundedCornerShape(10.dp),
                    color = TertiaryFixed.copy(alpha = 0.65f),
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 10.dp, vertical = 8.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp),
                        ) {
                            Icon(
                                imageVector = Icons.Default.HourglassTop,
                                contentDescription = null,
                                tint = TertiaryContainer,
                                modifier = Modifier.size(16.dp),
                            )
                            Text(
                                text = offer.urgencyText,
                                style = MaterialTheme.typography.labelSmall,
                                color = OnTertiaryFixed,
                            )
                        }
                        Text(
                            text = offer.competingText.orEmpty(),
                            style = MaterialTheme.typography.labelSmall,
                            color = Tertiary,
                        )
                    }
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    Button(
                        onClick = onViewBriefClick,
                        modifier = Modifier
                            .weight(1f)
                            .height(44.dp),
                        shape = RoundedCornerShape(10.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = SurfaceContainerLow,
                            contentColor = OnSurface,
                        ),
                        elevation = ButtonDefaults.buttonElevation(defaultElevation = 0.dp),
                    ) {
                        Icon(
                            imageVector = Icons.Default.Visibility,
                            contentDescription = null,
                            modifier = Modifier.size(16.dp),
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text("View Brief", style = MaterialTheme.typography.labelMedium)
                    }
                    Button(
                        onClick = onAcceptOfferClick,
                        modifier = Modifier
                            .weight(1f)
                            .height(44.dp)
                            .testTag("accept_offer_${offer.id}"),
                        shape = RoundedCornerShape(10.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = TertiaryContainer,
                            contentColor = OnTertiary,
                        ),
                    ) {
                        Icon(
                            imageVector = Icons.Default.TaskAlt,
                            contentDescription = null,
                            modifier = Modifier.size(16.dp),
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text("Accept Offer", style = MaterialTheme.typography.labelMedium)
                    }
                }
            } else {
                Surface(
                    shape = RoundedCornerShape(10.dp),
                    color = SecondaryFixed.copy(alpha = 0.5f),
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 10.dp, vertical = 8.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp),
                            modifier = Modifier.weight(1f),
                        ) {
                            Icon(
                                imageVector = Icons.Default.PhoneInTalk,
                                contentDescription = null,
                                tint = Secondary,
                                modifier = Modifier.size(16.dp),
                            )
                            Text(
                                text = offer.callSlotNote.orEmpty(),
                                style = MaterialTheme.typography.labelSmall,
                                color = OnSecondaryFixed,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis,
                            )
                        }
                        Text(
                            text = offer.callSlotTime.orEmpty(),
                            style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                            color = Primary,
                        )
                    }
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Text(
                        text = offer.deadlineNote.orEmpty(),
                        style = MaterialTheme.typography.bodySmall,
                        color = OnSurfaceVariant,
                    )
                    Button(
                        onClick = onRescheduleClick,
                        modifier = Modifier
                            .height(40.dp)
                            .testTag("reschedule_${offer.id}"),
                        shape = RoundedCornerShape(10.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = SurfaceContainer,
                            contentColor = Primary,
                        ),
                        elevation = ButtonDefaults.buttonElevation(defaultElevation = 0.dp),
                    ) {
                        Text(
                            text = "Reschedule Call",
                            style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun AppliedCollabRowCard(item: AppliedCollab) {
    Surface(
        shape = RoundedCornerShape(16.dp),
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
                    url = item.brandLogoUrl,
                    contentDescription = item.brandName,
                    fallbackName = item.brandName,
                    modifier = Modifier.size(44.dp),
                )
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = item.brandName,
                        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                        color = OnSurface,
                    )
                    Text(
                        text = item.subtitle,
                        style = MaterialTheme.typography.bodySmall,
                        color = OnSurfaceVariant,
                    )
                    Row(
                        modifier = Modifier.padding(top = 3.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(5.dp),
                    ) {
                        Box(
                            modifier = Modifier
                                .size(6.dp)
                                .clip(CircleShape)
                                .background(Outline),
                        )
                        Text(
                            text = item.statusNote,
                            style = MaterialTheme.typography.labelSmall,
                            color = OnSurfaceVariant,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                        )
                    }
                }
            }

            Column(
                horizontalAlignment = Alignment.End,
                verticalArrangement = Arrangement.spacedBy(4.dp),
            ) {
                Text(
                    text = item.payoutLabel,
                    style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                    color = OnSurface,
                )
                Surface(shape = CircleShape, color = SurfaceContainerHigh) {
                    Text(
                        text = item.stageBadge,
                        style = MaterialTheme.typography.labelSmall,
                        color = OnSurfaceVariant,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp),
                    )
                }
            }
        }
    }
}

@Composable
private fun CompletedCollabRowCard(item: CompletedCollab) {
    Surface(
        shape = RoundedCornerShape(16.dp),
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
                    url = item.brandLogoUrl,
                    contentDescription = item.brandName,
                    fallbackName = item.brandName,
                    modifier = Modifier.size(44.dp),
                )
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = item.brandName,
                        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                        color = OnSurface,
                    )
                    Text(
                        text = "${item.campaignTitle} • ${item.completedDate}",
                        style = MaterialTheme.typography.bodySmall,
                        color = OnSurfaceVariant,
                    )
                }
            }
            Column(horizontalAlignment = Alignment.End, verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Text(
                    text = item.payoutLabel,
                    style = MaterialTheme.typography.labelLarge,
                    color = EmeraldPaidText,
                )
                Surface(shape = CircleShape, color = EmeraldPaidBg) {
                    Text(
                        text = "Paid • ${item.rating}",
                        style = MaterialTheme.typography.labelSmall,
                        color = EmeraldPaidText,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp),
                    )
                }
            }
        }
    }
}
