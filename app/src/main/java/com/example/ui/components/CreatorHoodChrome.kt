package com.example.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ChatBubble
import androidx.compose.material.icons.filled.Explore
import androidx.compose.material.icons.filled.Forum
import androidx.compose.material.icons.filled.Handshake
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.outlined.Explore
import androidx.compose.material.icons.outlined.Forum
import androidx.compose.material.icons.outlined.Handshake
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.NavigationRailItemDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.SubcomposeAsyncImage
import com.example.R
import com.example.data.CreatorHoodRepository
import com.example.model.MainTab
import com.example.ui.theme.HotPink
import com.example.ui.theme.OnSurface
import com.example.ui.theme.OnSurfaceVariant
import com.example.ui.theme.Outline
import com.example.ui.theme.Primary
import com.example.ui.theme.PrimaryContainer
import com.example.ui.theme.SoftLavenderPill
import com.example.ui.theme.SunsetOrange
import com.example.ui.theme.SurfaceContainerHigh
import com.example.ui.theme.SurfaceContainerLowest

@Composable
fun BrandLogoImage(
    url: String,
    contentDescription: String,
    fallbackName: String,
    modifier: Modifier = Modifier,
    cornerRadius: Dp = 12.dp,
) {
    SubcomposeAsyncImage(
        model = url,
        contentDescription = contentDescription,
        contentScale = ContentScale.Crop,
        modifier = modifier
            .clip(RoundedCornerShape(cornerRadius))
            .background(SurfaceContainerHigh),
        loading = {
            MonogramPlaceholder(fallbackName)
        },
        error = {
            MonogramPlaceholder(fallbackName)
        },
    )
}

@Composable
private fun MonogramPlaceholder(name: String) {
    val initials = name.split(" ")
        .filter { it.isNotBlank() }
        .take(2)
        .joinToString("") { it.first().uppercase() }
        .ifEmpty { "CH" }
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.linearGradient(
                    listOf(SoftLavenderPill, SurfaceContainerHigh),
                ),
            ),
        contentAlignment = Alignment.Center,
    ) {
        Text(
            text = initials,
            style = MaterialTheme.typography.labelLarge,
            color = Primary,
            fontWeight = FontWeight.ExtraBold,
        )
    }
}

@Composable
fun CreatorhoodBrandMark(
    url: String,
    modifier: Modifier = Modifier,
) {
    SubcomposeAsyncImage(
        model = url,
        contentDescription = "Creatorhood logo",
        contentScale = ContentScale.Fit,
        modifier = modifier,
        loading = {
            Image(
                painter = painterResource(id = R.drawable.creatorhood_mark),
                contentDescription = "Creatorhood logo",
                contentScale = ContentScale.Fit,
                modifier = Modifier.fillMaxSize(),
            )
        },
        error = {
            Image(
                painter = painterResource(id = R.drawable.creatorhood_mark),
                contentDescription = "Creatorhood logo",
                contentScale = ContentScale.Fit,
                modifier = Modifier.fillMaxSize(),
            )
        },
    )
}

@Composable
fun UserAvatarImage(
    url: String,
    contentDescription: String?,
    initials: String,
    modifier: Modifier = Modifier,
) {
    SubcomposeAsyncImage(
        model = url,
        contentDescription = contentDescription,
        contentScale = ContentScale.Crop,
        modifier = modifier
            .clip(CircleShape)
            .background(SoftLavenderPill),
        loading = {
            Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Text(
                    text = initials,
                    style = MaterialTheme.typography.labelMedium,
                    color = Primary,
                    fontWeight = FontWeight.Bold,
                )
            }
        },
        error = {
            Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Text(
                    text = initials,
                    style = MaterialTheme.typography.labelMedium,
                    color = Primary,
                    fontWeight = FontWeight.Bold,
                )
            }
        },
    )
}

@Composable
fun CreatorHoodTopBar(
    logoUrl: String,
    unreadNotifications: Int,
    unreadMessages: Int,
    onNotificationsClick: () -> Unit,
    onMessagesClick: () -> Unit,
    onProfileClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Surface(
        modifier = modifier.fillMaxWidth(),
        color = MaterialTheme.colorScheme.surface.copy(alpha = 0.94f),
        shadowElevation = 2.dp,
    ) {
        Column(modifier = Modifier.statusBarsPadding()) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(64.dp)
                    .padding(horizontal = 16.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.clickable(onClick = onProfileClick),
                ) {
                    CreatorhoodBrandMark(
                        url = logoUrl,
                        modifier = Modifier.size(32.dp),
                    )
                    Spacer(modifier = Modifier.width(10.dp))
                    Text(
                        text = "Creatorhood",
                        style = MaterialTheme.typography.headlineSmall.copy(
                            fontSize = 20.sp,
                            fontWeight = FontWeight.ExtraBold,
                        ),
                        color = Primary,
                    )
                }

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(2.dp),
                ) {
                    Box(
                        modifier = Modifier
                            .size(48.dp)
                            .clip(CircleShape)
                            .testTag("top_notifications_button")
                            .clickable(onClick = onNotificationsClick),
                        contentAlignment = Alignment.Center,
                    ) {
                        Icon(
                            imageVector = Icons.Default.Notifications,
                            contentDescription = "Notifications",
                            tint = OnSurfaceVariant,
                            modifier = Modifier.size(24.dp),
                        )
                        if (unreadNotifications > 0) {
                            Box(
                                modifier = Modifier
                                    .align(Alignment.TopEnd)
                                    .offset(x = (-10).dp, y = 10.dp)
                                    .size(10.dp)
                                    .clip(CircleShape)
                                    .background(SunsetOrange)
                                    .border(1.5.dp, MaterialTheme.colorScheme.surface, CircleShape),
                            )
                        }
                    }

                    Box(
                        modifier = Modifier
                            .size(48.dp)
                            .clip(CircleShape)
                            .testTag("top_messages_button")
                            .clickable(onClick = onMessagesClick),
                        contentAlignment = Alignment.Center,
                    ) {
                        Icon(
                            imageVector = Icons.Default.ChatBubble,
                            contentDescription = "Messages",
                            tint = OnSurfaceVariant,
                            modifier = Modifier.size(22.dp),
                        )
                        if (unreadMessages > 0) {
                            Box(
                                modifier = Modifier
                                    .align(Alignment.TopEnd)
                                    .offset(x = (-6).dp, y = 7.dp)
                                    .size(18.dp)
                                    .clip(CircleShape)
                                    .background(HotPink)
                                    .border(1.5.dp, MaterialTheme.colorScheme.surface, CircleShape),
                                contentAlignment = Alignment.Center,
                            ) {
                                Text(
                                    text = unreadMessages.toString(),
                                    style = MaterialTheme.typography.labelSmall.copy(fontSize = 10.sp),
                                    color = Color.White,
                                    fontWeight = FontWeight.Bold,
                                )
                            }
                        }
                    }

                    Box(
                        modifier = Modifier
                            .size(48.dp)
                            .clip(CircleShape)
                            .testTag("top_profile_avatar")
                            .clickable(onClick = onProfileClick),
                        contentAlignment = Alignment.Center,
                    ) {
                        UserAvatarImage(
                            url = CreatorHoodRepository.RIYA_AVATAR_URL,
                            contentDescription = "Riya Sharma profile",
                            initials = "RS",
                            modifier = Modifier
                                .size(32.dp)
                                .border(2.dp, Primary.copy(alpha = 0.2f), CircleShape),
                        )
                    }
                }
            }
            HorizontalDivider(
                thickness = 0.5.dp,
                color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.35f),
            )
        }
    }
}

@Composable
fun CreatorHoodBottomBar(
    currentTab: MainTab,
    showCollabsDot: Boolean,
    onTabSelected: (MainTab) -> Unit,
    modifier: Modifier = Modifier,
) {
    Surface(
        modifier = modifier.fillMaxWidth(),
        color = MaterialTheme.colorScheme.surface.copy(alpha = 0.96f),
        shadowElevation = 10.dp,
    ) {
        Column(modifier = Modifier.navigationBarsPadding()) {
            HorizontalDivider(
                thickness = 0.5.dp,
                color = PrimaryContainer.copy(alpha = 0.08f),
            )
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(74.dp)
                    .padding(horizontal = 4.dp),
                horizontalArrangement = Arrangement.SpaceAround,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                MainTab.entries.forEach { tab ->
                    val selected = tab == currentTab
                    val tint = if (selected) PrimaryContainer else OnSurfaceVariant
                    Column(
                        modifier = Modifier
                            .weight(1f)
                            .height(58.dp)
                            .clip(RoundedCornerShape(14.dp))
                            .testTag("nav_${tab.route}")
                            .clickable { onTabSelected(tab) }
                            .semantics { contentDescription = tab.label },
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center,
                    ) {
                        Box(
                            modifier = Modifier
                                .width(58.dp)
                                .height(32.dp)
                                .clip(CircleShape)
                                .background(if (selected) SoftLavenderPill else Color.Transparent),
                            contentAlignment = Alignment.Center,
                        ) {
                            when (tab) {
                                MainTab.HOME -> Icon(
                                    imageVector = if (selected) Icons.Filled.Home else Icons.Outlined.Home,
                                    contentDescription = null,
                                    tint = tint,
                                    modifier = Modifier.size(23.dp),
                                )
                                MainTab.EXPLORE -> Icon(
                                    imageVector = if (selected) Icons.Filled.Explore else Icons.Outlined.Explore,
                                    contentDescription = null,
                                    tint = tint,
                                    modifier = Modifier.size(23.dp),
                                )
                                MainTab.COLLABS -> Box(contentAlignment = Alignment.Center) {
                                    Icon(
                                        imageVector = if (selected) Icons.Filled.Handshake else Icons.Outlined.Handshake,
                                        contentDescription = null,
                                        tint = tint,
                                        modifier = Modifier.size(23.dp),
                                    )
                                    if (showCollabsDot) {
                                        Box(
                                            modifier = Modifier
                                                .align(Alignment.TopEnd)
                                                .offset(x = 4.dp, y = (-2).dp)
                                                .size(8.dp)
                                                .clip(CircleShape)
                                                .background(SunsetOrange),
                                        )
                                    }
                                }
                                MainTab.COMMUNITY -> Icon(
                                    imageVector = if (selected) Icons.Filled.Forum else Icons.Outlined.Forum,
                                    contentDescription = null,
                                    tint = tint,
                                    modifier = Modifier.size(22.dp),
                                )
                                MainTab.PROFILE -> UserAvatarImage(
                                    url = CreatorHoodRepository.RIYA_AVATAR_URL,
                                    contentDescription = null,
                                    initials = "RS",
                                    modifier = Modifier
                                        .size(24.dp)
                                        .border(
                                            width = if (selected) 2.dp else 1.dp,
                                            color = if (selected) PrimaryContainer else Outline.copy(alpha = 0.45f),
                                            shape = CircleShape,
                                        ),
                                )
                            }
                        }
                        Spacer(modifier = Modifier.height(2.dp))
                        Text(
                            text = tab.label,
                            style = MaterialTheme.typography.labelSmall.copy(
                                fontSize = 10.sp,
                                fontWeight = if (selected) FontWeight.Bold else FontWeight.SemiBold,
                            ),
                            color = tint,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun CreatorHoodNavRail(
    currentTab: MainTab,
    showCollabsDot: Boolean,
    onTabSelected: (MainTab) -> Unit,
    modifier: Modifier = Modifier,
) {
    NavigationRail(
        modifier = modifier,
        containerColor = MaterialTheme.colorScheme.surface,
        windowInsets = WindowInsets(0, 0, 0, 0),
    ) {
        Spacer(modifier = Modifier.height(12.dp))
        MainTab.entries.forEach { tab ->
            val selected = tab == currentTab
            NavigationRailItem(
                selected = selected,
                onClick = { onTabSelected(tab) },
                modifier = Modifier.testTag("rail_${tab.route}"),
                colors = NavigationRailItemDefaults.colors(
                    indicatorColor = SoftLavenderPill,
                    selectedIconColor = PrimaryContainer,
                    selectedTextColor = PrimaryContainer,
                    unselectedIconColor = OnSurfaceVariant,
                    unselectedTextColor = OnSurfaceVariant,
                ),
                icon = {
                    when (tab) {
                        MainTab.HOME -> Icon(
                            if (selected) Icons.Filled.Home else Icons.Outlined.Home,
                            contentDescription = tab.label,
                        )
                        MainTab.EXPLORE -> Icon(
                            if (selected) Icons.Filled.Explore else Icons.Outlined.Explore,
                            contentDescription = tab.label,
                        )
                        MainTab.COLLABS -> Box {
                            Icon(
                                if (selected) Icons.Filled.Handshake else Icons.Outlined.Handshake,
                                contentDescription = tab.label,
                            )
                            if (showCollabsDot) {
                                Box(
                                    modifier = Modifier
                                        .align(Alignment.TopEnd)
                                        .size(8.dp)
                                        .clip(CircleShape)
                                        .background(SunsetOrange),
                                )
                            }
                        }
                        MainTab.COMMUNITY -> Icon(
                            if (selected) Icons.Filled.Forum else Icons.Outlined.Forum,
                            contentDescription = tab.label,
                        )
                        MainTab.PROFILE -> UserAvatarImage(
                            url = CreatorHoodRepository.RIYA_AVATAR_URL,
                            contentDescription = tab.label,
                            initials = "RS",
                            modifier = Modifier.size(24.dp),
                        )
                    }
                },
                label = { Text(tab.label, style = MaterialTheme.typography.labelSmall) },
            )
        }
    }
}
