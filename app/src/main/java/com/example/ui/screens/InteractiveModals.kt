package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Send
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material.icons.filled.Verified
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.ui.components.BrandLogoImage
import com.example.ui.state.ActiveModal
import com.example.ui.state.CreatorHoodUiState
import com.example.ui.state.ExploreFilterChip
import com.example.ui.state.formatInr
import com.example.ui.theme.EmeraldPaidBg
import com.example.ui.theme.EmeraldPaidText
import com.example.ui.theme.OnSurface
import com.example.ui.theme.OnSurfaceVariant
import com.example.ui.theme.OutlineVariant
import com.example.ui.theme.Primary
import com.example.ui.theme.PrimaryContainer
import com.example.ui.theme.SecondaryFixed
import com.example.ui.theme.SoftLavenderPill
import com.example.ui.theme.SunsetOrange
import com.example.ui.theme.Surface
import com.example.ui.theme.SurfaceContainer
import com.example.ui.theme.SurfaceContainerLow
import com.example.ui.theme.SurfaceContainerLowest
import com.example.ui.theme.Tertiary
import com.example.ui.theme.TertiaryFixed

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun CreatorHoodModals(
    uiState: CreatorHoodUiState,
    onDismiss: () -> Unit,
    onVerifyOtp: () -> Unit,
    onSubmitApplication: (campaignId: String, pitch: String) -> Unit,
    onOpenApplyFromBrief: (com.example.model.Campaign) -> Unit,
    onSubmitDraftReel: (collabId: String, link: String) -> Unit,
    onSendChatMessage: (threadId: String, text: String) -> Unit,
    onOpenChatThread: (threadId: String) -> Unit,
    onCompleteMediaKit: (reelUrl: String) -> Unit,
    onRescheduleCall: (offerId: String, newSlot: String) -> Unit,
    onToggleFilterChip: (ExploreFilterChip) -> Unit,
    onResetFilters: () -> Unit,
    onAddReply: (postId: String, text: String) -> Unit,
    onCreatePost: (podName: String, question: String) -> Unit,
    onMarkNotificationsRead: () -> Unit,
) {
    val modal = uiState.activeModal
    if (modal == ActiveModal.None) return

    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = sheetState,
        containerColor = Surface,
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .navigationBarsPadding()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp)
                .padding(bottom = 24.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp),
        ) {
            when (modal) {
                ActiveModal.None -> Unit

                ActiveModal.OtpVerify -> {
                    var otp by remember { mutableStateOf("4829") }
                    SheetHeader(
                        title = "Verify +91 ${uiState.phoneNumber}",
                        subtitle = "Enter the 4-digit OTP sent to your WhatsApp / SMS",
                        onDismiss = onDismiss,
                    )
                    OutlinedTextField(
                        value = otp,
                        onValueChange = { otp = it.filter { ch -> ch.isDigit() }.take(4) },
                        label = { Text("4-digit OTP") },
                        singleLine = true,
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("otp_code_input"),
                    )
                    Button(
                        onClick = onVerifyOtp,
                        enabled = otp.length == 4,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(50.dp)
                            .testTag("verify_otp_submit_button"),
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = PrimaryContainer),
                    ) {
                        Text("Verify & Enter Creatorhood", style = MaterialTheme.typography.labelLarge)
                    }
                }

                is ActiveModal.CampaignBrief -> {
                    val c = modal.campaign
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                    ) {
                        BrandLogoImage(
                            url = c.brandLogoUrl,
                            contentDescription = c.brandName,
                            fallbackName = c.brandName,
                            modifier = Modifier.size(48.dp),
                        )
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = c.brandName,
                                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                                color = OnSurface,
                            )
                            Text(
                                text = c.brandSubtitle,
                                style = MaterialTheme.typography.bodySmall,
                                color = OnSurfaceVariant,
                            )
                        }
                        IconButton(onClick = onDismiss) {
                            Icon(Icons.Default.Close, contentDescription = "Close")
                        }
                    }

                    Text(
                        text = c.title,
                        style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.ExtraBold),
                        color = OnSurface,
                    )

                    Surface(shape = RoundedCornerShape(12.dp), color = SurfaceContainerLow) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(14.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp),
                        ) {
                            Text("Deliverables: ${c.deliverableBadge}", style = MaterialTheme.typography.labelLarge, color = OnSurface)
                            Text("Payout: ${c.compensationLabel} (${c.compensationSubLabel})", style = MaterialTheme.typography.labelMedium, color = EmeraldPaidText)
                            Text("Min Engagement: ${c.minEngagementRate} • Target: ${c.followerTargetBadge}", style = MaterialTheme.typography.bodySmall, color = OnSurfaceVariant)
                        }
                    }

                    Text(
                        text = "Creative Brief",
                        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                        color = OnSurface,
                    )
                    Text(
                        text = c.briefNotes.ifBlank { "Create an authentic vertical Reel highlighting product experience in natural lighting with crisp audio." },
                        style = MaterialTheme.typography.bodyMedium,
                        color = OnSurfaceVariant,
                    )

                    Button(
                        onClick = { onOpenApplyFromBrief(c) },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(50.dp),
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = if (c.hasApplied) EmeraldPaidText else PrimaryContainer,
                        ),
                    ) {
                        Text(
                            text = if (c.hasApplied) "Already Applied ✓" else "Apply with Media Kit",
                            style = MaterialTheme.typography.labelLarge,
                        )
                    }
                }

                is ActiveModal.ApplyPitch -> {
                    val c = modal.campaign
                    var pitch by remember {
                        mutableStateOf("Hi ${c.brandName} team! I'm Riya from Pune (18.4K, 4.6% ER) and would love to shoot this Reel with a quick 48h draft turnaround.")
                    }
                    SheetHeader(
                        title = "Apply to ${c.brandName}",
                        subtitle = "${c.title} • ${c.compensationLabel}",
                        onDismiss = onDismiss,
                    )
                    OutlinedTextField(
                        value = pitch,
                        onValueChange = { pitch = it },
                        label = { Text("Your 2-line pitch note") },
                        minLines = 3,
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("apply_pitch_input"),
                    )
                    Surface(shape = RoundedCornerShape(10.dp), color = SoftLavenderPill) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(12.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                        ) {
                            Icon(Icons.Default.Verified, contentDescription = null, tint = Primary)
                            Text(
                                text = "Creatorhood Media Kit (${uiState.creatorFollowers} • ${uiState.creatorEngagementRate} ER) attached automatically.",
                                style = MaterialTheme.typography.bodySmall,
                                color = Primary,
                            )
                        }
                    }
                    Button(
                        onClick = { onSubmitApplication(c.id, pitch) },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(50.dp)
                            .testTag("submit_application_button"),
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = PrimaryContainer),
                    ) {
                        Text("Send Pitch & Apply", style = MaterialTheme.typography.labelLarge)
                    }
                }

                is ActiveModal.DraftUpload -> {
                    var link by remember { mutableStateOf("https://drive.google.com/file/d/riya-monsoon-reel-v1") }
                    SheetHeader(
                        title = "Upload Draft Reel",
                        subtitle = "Submit unlisted Drive/Instagram draft link before 6:00 PM IST",
                        onDismiss = onDismiss,
                    )
                    OutlinedTextField(
                        value = link,
                        onValueChange = { link = it },
                        label = { Text("Unlisted Reel / MP4 Link") },
                        singleLine = true,
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("draft_link_input"),
                    )
                    Button(
                        onClick = { onSubmitDraftReel(modal.collabId, link) },
                        enabled = link.isNotBlank(),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(50.dp)
                            .testTag("submit_draft_button"),
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = PrimaryContainer),
                    ) {
                        Text("Submit Draft to Brand", style = MaterialTheme.typography.labelLarge)
                    }
                }

                is ActiveModal.BrandChat -> {
                    val thread = uiState.brandThreads.find { it.id == modal.threadId }
                        ?: uiState.brandThreads.first()
                    var draftMessage by remember { mutableStateOf("") }
                    SheetHeader(
                        title = thread.brandName,
                        subtitle = thread.managerName,
                        onDismiss = onDismiss,
                    )

                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        thread.messages.forEach { msg ->
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = if (msg.isFromCreator) Arrangement.End else Arrangement.Start,
                            ) {
                                Surface(
                                    shape = RoundedCornerShape(14.dp),
                                    color = if (msg.isFromCreator) PrimaryContainer else SurfaceContainer,
                                ) {
                                    Column(modifier = Modifier.padding(12.dp)) {
                                        Text(
                                            text = msg.text,
                                            style = MaterialTheme.typography.bodyMedium,
                                            color = if (msg.isFromCreator) Color.White else OnSurface,
                                        )
                                        Text(
                                            text = msg.timeLabel,
                                            style = MaterialTheme.typography.labelSmall,
                                            color = if (msg.isFromCreator) Color.White.copy(alpha = 0.75f) else OnSurfaceVariant,
                                        )
                                    }
                                }
                            }
                        }
                    }

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        OutlinedTextField(
                            value = draftMessage,
                            onValueChange = { draftMessage = it },
                            placeholder = { Text("Reply to ${thread.managerName.substringBefore(" •")}...") },
                            singleLine = true,
                            modifier = Modifier.weight(1f),
                        )
                        Button(
                            onClick = {
                                onSendChatMessage(thread.id, draftMessage)
                                draftMessage = ""
                            },
                            modifier = Modifier.height(52.dp),
                            shape = RoundedCornerShape(12.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = PrimaryContainer),
                        ) {
                            Icon(Icons.AutoMirrored.Filled.Send, contentDescription = "Send")
                        }
                    }
                }

                ActiveModal.PayoutLedger -> {
                    SheetHeader(
                        title = "UPI Payout Ledger",
                        subtitle = "Linked UPI: ${uiState.upiId} • Zero Creator Fees",
                        onDismiss = onDismiss,
                    )
                    uiState.payoutLedger.forEach { tx ->
                        val isEscrow = tx.status == "In Escrow"
                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = SurfaceContainerLowest,
                            shadowElevation = 1.dp,
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(12.dp),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically,
                            ) {
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = tx.brandName,
                                        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                                        color = OnSurface,
                                    )
                                    Text(
                                        text = "${tx.campaignTitle} • ${tx.date}",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = OnSurfaceVariant,
                                    )
                                    Text(
                                        text = tx.utrRef,
                                        style = MaterialTheme.typography.labelSmall.copy(fontFamily = FontFamily.Monospace),
                                        color = OnSurfaceVariant,
                                    )
                                }
                                Column(horizontalAlignment = Alignment.End) {
                                    Text(
                                        text = "₹${formatInr(tx.amountInr)}",
                                        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.ExtraBold),
                                        color = if (isEscrow) Tertiary else EmeraldPaidText,
                                    )
                                    Surface(
                                        shape = CircleShape,
                                        color = if (isEscrow) TertiaryFixed else EmeraldPaidBg,
                                    ) {
                                        Row(
                                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp),
                                            verticalAlignment = Alignment.CenterVertically,
                                            horizontalArrangement = Arrangement.spacedBy(3.dp),
                                        ) {
                                            if (isEscrow) {
                                                Icon(Icons.Default.Lock, contentDescription = null, tint = Tertiary, modifier = Modifier.size(11.dp))
                                            }
                                            Text(
                                                text = tx.status,
                                                style = MaterialTheme.typography.labelSmall,
                                                color = if (isEscrow) Tertiary else EmeraldPaidText,
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }
                }

                ActiveModal.MediaKitBoost -> {
                    var reelUrl by remember { mutableStateOf("https://instagram.com/reel/riya-ceramide-glow") }
                    SheetHeader(
                        title = "Complete Your Media Kit",
                        subtitle = "Add 1 recent Reel deliverable to reach 100% strength & unlock your Verified badge.",
                        onDismiss = onDismiss,
                    )
                    OutlinedTextField(
                        value = reelUrl,
                        onValueChange = { reelUrl = it },
                        label = { Text("Recent Instagram Reel URL") },
                        singleLine = true,
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("media_kit_reel_input"),
                    )
                    Button(
                        onClick = { onCompleteMediaKit(reelUrl) },
                        enabled = reelUrl.isNotBlank(),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(50.dp)
                            .testTag("save_media_kit_button"),
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = PrimaryContainer),
                    ) {
                        Text("Unlock Verified Badge (100%)", style = MaterialTheme.typography.labelLarge)
                    }
                }

                ActiveModal.EngagementCalculator -> {
                    var followersText by remember { mutableStateOf("18400") }
                    var avgLikesText by remember { mutableStateOf("720") }
                    var avgCommentsText by remember { mutableStateOf("126") }

                    val followers = followersText.toDoubleOrNull()?.coerceAtLeast(1.0) ?: 18400.0
                    val likes = avgLikesText.toDoubleOrNull() ?: 0.0
                    val comments = avgCommentsText.toDoubleOrNull() ?: 0.0
                    val er = ((likes + comments) / followers) * 100.0

                    SheetHeader(
                        title = "Engagement Rate Calculator",
                        subtitle = "Brands on Creatorhood prioritize 5%+ ER for top skincare & lifestyle drops.",
                        onDismiss = onDismiss,
                    )
                    OutlinedTextField(
                        value = followersText,
                        onValueChange = { followersText = it.filter { c -> c.isDigit() } },
                        label = { Text("Total Followers") },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth(),
                    )
                    Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        OutlinedTextField(
                            value = avgLikesText,
                            onValueChange = { avgLikesText = it.filter { c -> c.isDigit() } },
                            label = { Text("Avg Likes") },
                            singleLine = true,
                            modifier = Modifier.weight(1f),
                        )
                        OutlinedTextField(
                            value = avgCommentsText,
                            onValueChange = { avgCommentsText = it.filter { c -> c.isDigit() } },
                            label = { Text("Avg Comments") },
                            singleLine = true,
                            modifier = Modifier.weight(1f),
                        )
                    }
                    Surface(shape = RoundedCornerShape(14.dp), color = SoftLavenderPill) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(16.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            Column {
                                Text("Your Real Engagement Rate", style = MaterialTheme.typography.labelMedium, color = Primary)
                                Text(
                                    text = if (er >= 5.0) "Top 10% Tier • High Brand Match" else "Strong Micro-Creator Tier",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = OnSurfaceVariant,
                                )
                            }
                            Text(
                                text = String.format("%.2f%%", er),
                                style = MaterialTheme.typography.headlineMedium.copy(fontWeight = FontWeight.ExtraBold),
                                color = PrimaryContainer,
                            )
                        }
                    }
                }

                is ActiveModal.RescheduleCall -> {
                    val slots = listOf("Tomorrow 3:00 PM", "Tomorrow 5:30 PM", "Thu 11:30 AM", "Thu 4:00 PM")
                    var selectedSlot by remember { mutableStateOf(slots.first()) }
                    SheetHeader(
                        title = "Reschedule Intro Brand Call",
                        subtitle = "Pick a 10-minute slot for FitLife Protein Bars",
                        onDismiss = onDismiss,
                    )
                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp),
                    ) {
                        slots.forEach { slot ->
                            FilterChip(
                                selected = selectedSlot == slot,
                                onClick = { selectedSlot = slot },
                                label = { Text(slot) },
                                leadingIcon = {
                                    Icon(Icons.Default.Schedule, contentDescription = null, modifier = Modifier.size(16.dp))
                                },
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = PrimaryContainer,
                                    selectedLabelColor = Color.White,
                                    selectedLeadingIconColor = Color.White,
                                ),
                            )
                        }
                    }
                    Button(
                        onClick = { onRescheduleCall(modal.offerId, selectedSlot) },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(48.dp),
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = PrimaryContainer),
                    ) {
                        Text("Confirm Slot", style = MaterialTheme.typography.labelLarge)
                    }
                }

                ActiveModal.ExploreFilters -> {
                    SheetHeader(
                        title = "Campaign Filters",
                        subtitle = "Refine gigs by payout format, city, and niche",
                        onDismiss = onDismiss,
                    )
                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp),
                    ) {
                        ExploreFilterChip.entries.forEach { chip ->
                            val selected = chip in uiState.selectedExploreFilters
                            FilterChip(
                                selected = selected,
                                onClick = { onToggleFilterChip(chip) },
                                label = { Text(chip.label) },
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = PrimaryContainer,
                                    selectedLabelColor = Color.White,
                                ),
                            )
                        }
                    }
                    Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        Button(
                            onClick = onResetFilters,
                            modifier = Modifier.weight(1f),
                            colors = ButtonDefaults.buttonColors(containerColor = SurfaceContainer, contentColor = OnSurface),
                        ) {
                            Text("Reset All")
                        }
                        Button(
                            onClick = onDismiss,
                            modifier = Modifier.weight(1f),
                            colors = ButtonDefaults.buttonColors(containerColor = PrimaryContainer),
                        ) {
                            Text("Show ${uiState.filteredExploreCampaigns.size} Gigs")
                        }
                    }
                }

                ActiveModal.Notifications -> {
                    SheetHeader(
                        title = "Notifications",
                        subtitle = "Campaign deadlines & shortlist alerts",
                        onDismiss = onDismiss,
                    )
                    uiState.notifications.forEach { item ->
                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = if (item.isUnread) SoftLavenderPill.copy(alpha = 0.6f) else SurfaceContainerLowest,
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(12.dp),
                                horizontalArrangement = Arrangement.spacedBy(10.dp),
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Notifications,
                                    contentDescription = null,
                                    tint = if (item.isUnread) SunsetOrange else OnSurfaceVariant,
                                )
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(item.title, style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold))
                                    Text(item.body, style = MaterialTheme.typography.bodySmall, color = OnSurfaceVariant)
                                    Text(item.timeAgo, style = MaterialTheme.typography.labelSmall, color = Primary)
                                }
                            }
                        }
                    }
                    if (uiState.unreadNotificationCount > 0) {
                        Button(
                            onClick = onMarkNotificationsRead,
                            modifier = Modifier.fillMaxWidth(),
                            colors = ButtonDefaults.buttonColors(containerColor = PrimaryContainer),
                        ) {
                            Text("Mark All as Read")
                        }
                    }
                }

                ActiveModal.Messages -> {
                    SheetHeader(
                        title = "Brand Messages",
                        subtitle = "Direct chats with verified brand managers",
                        onDismiss = onDismiss,
                    )
                    uiState.brandThreads.forEach { thread ->
                        Surface(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(14.dp))
                                .clickable { onOpenChatThread(thread.id) },
                            shape = RoundedCornerShape(14.dp),
                            color = SurfaceContainerLowest,
                            shadowElevation = 1.dp,
                        ) {
                            Row(
                                modifier = Modifier.padding(12.dp),
                                horizontalArrangement = Arrangement.spacedBy(12.dp),
                                verticalAlignment = Alignment.CenterVertically,
                            ) {
                                BrandLogoImage(
                                    url = thread.brandLogoUrl,
                                    contentDescription = thread.brandName,
                                    fallbackName = thread.brandName,
                                    modifier = Modifier.size(44.dp),
                                )
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(thread.brandName, style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold))
                                    Text(
                                        text = thread.messages.lastOrNull()?.text.orEmpty(),
                                        style = MaterialTheme.typography.bodySmall,
                                        color = OnSurfaceVariant,
                                        maxLines = 1,
                                    )
                                }
                                if (thread.unreadCount > 0) {
                                    Box(
                                        modifier = Modifier
                                            .size(22.dp)
                                            .clip(CircleShape)
                                            .background(PrimaryContainer),
                                        contentAlignment = Alignment.Center,
                                    ) {
                                        Text(
                                            text = thread.unreadCount.toString(),
                                            style = MaterialTheme.typography.labelSmall,
                                            color = Color.White,
                                        )
                                    }
                                }
                            }
                        }
                    }
                }

                is ActiveModal.PostReplies -> {
                    val post = uiState.communityPosts.find { it.id == modal.postId }
                        ?: uiState.communityPosts.first()
                    var replyInput by remember { mutableStateOf("") }
                    SheetHeader(
                        title = post.podName,
                        subtitle = "${post.repliesCount} replies from verified creators",
                        onDismiss = onDismiss,
                    )
                    Text(
                        text = post.question,
                        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                        color = OnSurface,
                    )
                    HorizontalDivider(color = OutlineVariant.copy(alpha = 0.4f))
                    post.sampleReplies.forEach { (author, text) ->
                        Surface(shape = RoundedCornerShape(12.dp), color = SurfaceContainerLow) {
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(12.dp),
                                verticalArrangement = Arrangement.spacedBy(2.dp),
                            ) {
                                Text(author, style = MaterialTheme.typography.labelMedium, color = Primary)
                                Text(text, style = MaterialTheme.typography.bodyMedium, color = OnSurface)
                            }
                        }
                    }
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        OutlinedTextField(
                            value = replyInput,
                            onValueChange = { replyInput = it },
                            placeholder = { Text("Share your rate or tip...") },
                            singleLine = true,
                            modifier = Modifier.weight(1f),
                        )
                        Button(
                            onClick = {
                                onAddReply(post.id, replyInput)
                                replyInput = ""
                            },
                            modifier = Modifier.height(52.dp),
                            shape = RoundedCornerShape(12.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = PrimaryContainer),
                        ) {
                            Icon(Icons.AutoMirrored.Filled.Send, contentDescription = "Reply")
                        }
                    }
                }

                ActiveModal.NewCommunityPost -> {
                    var selectedPod by remember { mutableStateOf("Pune Creators Pod") }
                    var question by remember { mutableStateOf("") }
                    SheetHeader(
                        title = "Ask a Creator Pod",
                        subtitle = "Get real rate benchmarks or script critiques",
                        onDismiss = onDismiss,
                    )
                    FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        listOf("Pune Creators Pod", "Mumbai UGC Collective", "D2C Pitch Clinic").forEach { pod ->
                            FilterChip(
                                selected = selectedPod == pod,
                                onClick = { selectedPod = pod },
                                label = { Text(pod) },
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = PrimaryContainer,
                                    selectedLabelColor = Color.White,
                                ),
                            )
                        }
                    }
                    OutlinedTextField(
                        value = question,
                        onValueChange = { question = it },
                        label = { Text("Your question for the pod") },
                        minLines = 3,
                        modifier = Modifier.fillMaxWidth(),
                    )
                    Button(
                        onClick = { onCreatePost(selectedPod, question) },
                        enabled = question.isNotBlank(),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(48.dp),
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = PrimaryContainer),
                    ) {
                        Text("Post to Pod", style = MaterialTheme.typography.labelLarge)
                    }
                }
            }
        }
    }
}

@Composable
private fun SheetHeader(
    title: String,
    subtitle: String,
    onDismiss: () -> Unit,
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.Top,
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = title,
                style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.ExtraBold),
                color = OnSurface,
            )
            Text(
                text = subtitle,
                style = MaterialTheme.typography.bodySmall,
                color = OnSurfaceVariant,
            )
        }
        IconButton(onClick = onDismiss) {
            Icon(Icons.Default.Close, contentDescription = "Close")
        }
    }
}
