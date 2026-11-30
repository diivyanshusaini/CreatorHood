package com.example.ui.screens

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.Campaign
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Groups
import androidx.compose.material.icons.filled.Handshake
import androidx.compose.material.icons.filled.Palette
import androidx.compose.material.icons.filled.Verified
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.CreatorHoodRepository
import com.example.model.UserRole
import com.example.ui.components.CreatorhoodBrandMark
import com.example.ui.theme.AmberDarkPillBg
import com.example.ui.theme.AmberLightPillText
import com.example.ui.theme.CosmicBadgeBg
import com.example.ui.theme.CosmicCardBg
import com.example.ui.theme.CosmicDarkBg
import com.example.ui.theme.CosmicInputBg
import com.example.ui.theme.CosmicInputCardBg
import com.example.ui.theme.CosmicRoleSelectedBg
import com.example.ui.theme.CosmicRoleUnselectedBg
import com.example.ui.theme.EmeraldBright
import com.example.ui.theme.EmeraldDarkPillBg
import com.example.ui.theme.Outline
import com.example.ui.theme.OutlineVariant
import com.example.ui.theme.PrimaryContainer
import com.example.ui.theme.PrimaryFixed
import com.example.ui.theme.PurpleDarkPillBg
import com.example.ui.theme.PurpleLightPillText
import com.example.ui.theme.SecondaryContainer
import com.example.ui.theme.SecondaryFixed
import com.example.ui.theme.SunsetOrange
import com.example.ui.theme.SunsetOrangeBright
import com.example.ui.theme.SurfaceBright
import com.example.ui.theme.SurfaceVariant
import com.example.ui.theme.TertiaryFixed
import com.example.ui.theme.WarmCreamText
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@Composable
fun OnboardingScreen(
    selectedRole: UserRole,
    phoneNumber: String,
    onSelectRole: (UserRole) -> Unit,
    onPhoneChange: (String) -> Unit,
    onContinueOtp: () -> Unit,
    onContinueGoogle: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val slides = CreatorHoodRepository.onboardingSlides
    val pagerState = rememberPagerState(initialPage = 0, pageCount = { slides.size })
    val coroutineScope = rememberCoroutineScope()

    LaunchedEffect(Unit) {
        while (true) {
            delay(4500)
            val next = (pagerState.currentPage + 1) % slides.size
            pagerState.animateScrollToPage(next)
        }
    }

    val pulseTransition = rememberInfiniteTransition(label = "live_dot")
    val pulseAlpha by pulseTransition.animateFloat(
        initialValue = 0.45f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(900),
            repeatMode = RepeatMode.Reverse,
        ),
        label = "pulse_alpha",
    )

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(CosmicDarkBg),
    ) {
        // Ambient radial glow layers
        Canvas(modifier = Modifier.fillMaxSize()) {
            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(PrimaryContainer.copy(alpha = 0.24f), Color.Transparent),
                    center = Offset(size.width * 0.1f, size.height * 0.06f),
                    radius = size.width * 0.72f,
                ),
            )
            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(SunsetOrange.copy(alpha = 0.18f), Color.Transparent),
                    center = Offset(size.width * 0.96f, size.height * 0.36f),
                    radius = size.width * 0.68f,
                ),
            )
            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(SecondaryContainer.copy(alpha = 0.16f), Color.Transparent),
                    center = Offset(size.width * 0.5f, size.height * 0.85f),
                    radius = size.width * 0.75f,
                ),
            )
        }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .navigationBarsPadding()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp, vertical = 20.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Column(
                modifier = Modifier.widthIn(max = 520.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {
                // Live Network Badge
                Surface(
                    shape = CircleShape,
                    color = CosmicBadgeBg,
                    border = BorderStroke(1.dp, PrimaryContainer.copy(alpha = 0.35f)),
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                    ) {
                        Box(
                            modifier = Modifier
                                .size(8.dp)
                                .alpha(pulseAlpha)
                                .clip(CircleShape)
                                .background(SunsetOrange),
                        )
                        Text(
                            text = "INDIA'S LARGEST CREATOR NETWORK",
                            style = MaterialTheme.typography.labelSmall.copy(
                                letterSpacing = 0.8.sp,
                            ),
                            color = TertiaryFixed,
                        )
                    }
                }

                Spacer(modifier = Modifier.height(20.dp))

                // Official Brand Lockup
                CreatorhoodBrandMark(
                    url = CreatorHoodRepository.LOGO_URL_SPLASH,
                    modifier = Modifier.size(92.dp),
                )

                Spacer(modifier = Modifier.height(14.dp))

                Text(
                    text = "CONNECT • COLLABORATE • GROW",
                    style = MaterialTheme.typography.labelMedium.copy(
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 2.6.sp,
                    ),
                    color = WarmCreamText,
                    textAlign = TextAlign.Center,
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = "India's premier creator-first community & brand collaboration network.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = SurfaceVariant.copy(alpha = 0.88f),
                    textAlign = TextAlign.Center,
                    modifier = Modifier.widthIn(max = 310.dp),
                )

                Spacer(modifier = Modifier.height(22.dp))

                // Interactive Value Props Carousel
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(18.dp),
                    color = CosmicCardBg.copy(alpha = 0.88f),
                    border = BorderStroke(1.dp, Color.White.copy(alpha = 0.08f)),
                    shadowElevation = 8.dp,
                ) {
                    Column(modifier = Modifier.padding(18.dp)) {
                        HorizontalPager(
                            state = pagerState,
                            modifier = Modifier.fillMaxWidth(),
                        ) { page ->
                            val slide = slides[page]
                            val (iconBg, iconTint, pillBg, pillText, icon) = when (page) {
                                0 -> SlideVisuals(
                                    iconBg = PrimaryContainer.copy(alpha = 0.22f),
                                    iconTint = SecondaryFixed,
                                    pillBg = EmeraldDarkPillBg,
                                    pillText = EmeraldBright,
                                    icon = Icons.Default.Verified,
                                )
                                1 -> SlideVisuals(
                                    iconBg = SunsetOrange.copy(alpha = 0.22f),
                                    iconTint = SunsetOrangeBright,
                                    pillBg = PurpleDarkPillBg,
                                    pillText = PurpleLightPillText,
                                    icon = Icons.Default.Handshake,
                                )
                                else -> SlideVisuals(
                                    iconBg = SecondaryContainer.copy(alpha = 0.22f),
                                    iconTint = PrimaryFixed,
                                    pillBg = AmberDarkPillBg,
                                    pillText = AmberLightPillText,
                                    icon = Icons.Default.Groups,
                                )
                            }

                            Column(modifier = Modifier.fillMaxWidth()) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically,
                                ) {
                                    Box(
                                        modifier = Modifier
                                            .size(40.dp)
                                            .clip(RoundedCornerShape(12.dp))
                                            .background(iconBg),
                                        contentAlignment = Alignment.Center,
                                    ) {
                                        Icon(
                                            imageVector = icon,
                                            contentDescription = null,
                                            tint = iconTint,
                                            modifier = Modifier.size(21.dp),
                                        )
                                    }
                                    Surface(
                                        shape = CircleShape,
                                        color = pillBg,
                                    ) {
                                        Text(
                                            text = slide.badgeText,
                                            style = MaterialTheme.typography.labelSmall,
                                            color = pillText,
                                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                                        )
                                    }
                                }

                                Spacer(modifier = Modifier.height(12.dp))

                                Text(
                                    text = slide.title,
                                    style = MaterialTheme.typography.headlineSmall.copy(
                                        fontWeight = FontWeight.Bold,
                                    ),
                                    color = SurfaceBright,
                                )

                                Spacer(modifier = Modifier.height(4.dp))

                                Text(
                                    text = slide.description,
                                    style = MaterialTheme.typography.bodySmall.copy(lineHeight = 18.sp),
                                    color = SurfaceVariant.copy(alpha = 0.85f),
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(14.dp))
                        HorizontalDivider(color = Color.White.copy(alpha = 0.07f))
                        Spacer(modifier = Modifier.height(10.dp))

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.Center,
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            repeat(slides.size) { index ->
                                val isSelected = pagerState.currentPage == index
                                val dotWidth by animateDpAsState(
                                    targetValue = if (isSelected) 24.dp else 8.dp,
                                    label = "dot_width",
                                )
                                Box(
                                    modifier = Modifier
                                        .padding(horizontal = 4.dp)
                                        .height(6.dp)
                                        .width(dotWidth)
                                        .clip(CircleShape)
                                        .background(
                                            if (isSelected) PrimaryContainer else Color.White.copy(alpha = 0.22f),
                                        )
                                        .clickable {
                                            coroutineScope.launch { pagerState.animateScrollToPage(index) }
                                        },
                                )
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(20.dp))

                // Role Selector Form
                Text(
                    text = "CHOOSE YOUR PATH",
                    style = MaterialTheme.typography.labelSmall.copy(letterSpacing = 0.9.sp),
                    color = OutlineVariant,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 4.dp),
                )

                Spacer(modifier = Modifier.height(8.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                ) {
                    RoleSelectorCard(
                        role = UserRole.CREATOR,
                        selected = selectedRole == UserRole.CREATOR,
                        accentColor = PrimaryContainer,
                        onClick = { onSelectRole(UserRole.CREATOR) },
                        modifier = Modifier
                            .weight(1f)
                            .testTag("role_creator_card"),
                    )
                    RoleSelectorCard(
                        role = UserRole.BRAND,
                        selected = selectedRole == UserRole.BRAND,
                        accentColor = SunsetOrange,
                        onClick = { onSelectRole(UserRole.BRAND) },
                        modifier = Modifier
                            .weight(1f)
                            .testTag("role_brand_card"),
                    )
                }

                Spacer(modifier = Modifier.height(18.dp))

                // Quick Indian Mobile Auth Card
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(18.dp),
                    color = CosmicInputCardBg,
                    border = BorderStroke(1.dp, Color.White.copy(alpha = 0.08f)),
                    shadowElevation = 12.dp,
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp),
                    ) {
                        Text(
                            text = "QUICK INDIAN MOBILE LOGIN",
                            style = MaterialTheme.typography.labelSmall.copy(letterSpacing = 0.9.sp),
                            color = OutlineVariant,
                        )

                        // +91 Phone Input
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(50.dp)
                                .clip(RoundedCornerShape(12.dp))
                                .background(CosmicInputBg)
                                .border(
                                    width = 1.dp,
                                    color = if (phoneNumber.length == 10) PrimaryContainer else Color.White.copy(alpha = 0.12f),
                                    shape = RoundedCornerShape(12.dp),
                                )
                                .padding(horizontal = 14.dp),
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            Text(text = "🇮🇳", fontSize = 16.sp)
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = "+91",
                                style = MaterialTheme.typography.titleMedium.copy(fontSize = 14.sp),
                                color = SurfaceBright,
                            )
                            Spacer(modifier = Modifier.width(10.dp))
                            Box(
                                modifier = Modifier
                                    .width(1.dp)
                                    .height(22.dp)
                                    .background(Color.White.copy(alpha = 0.15f)),
                            )
                            Spacer(modifier = Modifier.width(12.dp))
                            Box(
                                modifier = Modifier.weight(1f),
                                contentAlignment = Alignment.CenterStart,
                            ) {
                                if (phoneNumber.isEmpty()) {
                                    Text(
                                        text = "Enter 10-digit number",
                                        style = MaterialTheme.typography.titleMedium.copy(
                                            fontSize = 14.sp,
                                            fontWeight = FontWeight.Medium,
                                        ),
                                        color = Outline.copy(alpha = 0.7f),
                                    )
                                }
                                BasicTextField(
                                    value = phoneNumber,
                                    onValueChange = onPhoneChange,
                                    singleLine = true,
                                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                                    textStyle = TextStyle(
                                        color = SurfaceBright,
                                        fontSize = 14.sp,
                                        fontWeight = FontWeight.SemiBold,
                                        letterSpacing = 1.sp,
                                    ),
                                    cursorBrush = SolidColor(PrimaryFixed),
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .testTag("onboarding_phone_input"),
                                )
                            }
                            if (phoneNumber.length == 10) {
                                Icon(
                                    imageVector = Icons.Default.Verified,
                                    contentDescription = "Valid number",
                                    tint = EmeraldBright,
                                    modifier = Modifier.size(18.dp),
                                )
                            }
                        }

                        // Continue with OTP button
                        Button(
                            onClick = onContinueOtp,
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(50.dp)
                                .shadow(12.dp, RoundedCornerShape(12.dp), ambientColor = PrimaryContainer)
                                .testTag("continue_otp_button"),
                            shape = RoundedCornerShape(12.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = PrimaryContainer,
                                contentColor = Color.White,
                            ),
                        ) {
                            Text(
                                text = "Continue with OTP",
                                style = MaterialTheme.typography.labelLarge,
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                                contentDescription = null,
                                modifier = Modifier.size(18.dp),
                            )
                        }

                        // OR Divider
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            HorizontalDivider(
                                modifier = Modifier.weight(1f),
                                color = Color.White.copy(alpha = 0.12f),
                            )
                            Text(
                                text = "OR",
                                style = MaterialTheme.typography.labelSmall,
                                color = Outline,
                                modifier = Modifier.padding(horizontal = 12.dp),
                            )
                            HorizontalDivider(
                                modifier = Modifier.weight(1f),
                                color = Color.White.copy(alpha = 0.12f),
                            )
                        }

                        // Continue with Google button
                        OutlinedButton(
                            onClick = onContinueGoogle,
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(50.dp)
                                .testTag("continue_google_button"),
                            shape = RoundedCornerShape(12.dp),
                            border = BorderStroke(1.dp, Color.White.copy(alpha = 0.2f)),
                            colors = ButtonDefaults.outlinedButtonColors(
                                contentColor = SurfaceBright,
                            ),
                        ) {
                            GoogleMarkIcon(modifier = Modifier.size(18.dp))
                            Spacer(modifier = Modifier.width(10.dp))
                            Text(
                                text = "Continue with Google",
                                style = MaterialTheme.typography.labelMedium.copy(fontSize = 13.sp),
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(22.dp))

                // Trust Metric & Footer
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    Box(modifier = Modifier.width(44.dp).height(22.dp)) {
                        TrustAvatarCircle("A", Color(0xFF9333EA), Modifier.offset(x = 0.dp))
                        TrustAvatarCircle("R", SunsetOrange, Modifier.offset(x = 12.dp))
                        TrustAvatarCircle("P", Color(0xFF059669), Modifier.offset(x = 24.dp))
                    }
                    Text(
                        text = "Empowering 50,000+ creators across India",
                        style = MaterialTheme.typography.labelMedium,
                        color = TertiaryFixed,
                    )
                }

                Spacer(modifier = Modifier.height(6.dp))

                Text(
                    text = "Made for Creators, by Creators • Terms & Privacy apply",
                    style = MaterialTheme.typography.bodySmall.copy(fontSize = 11.sp),
                    color = Outline,
                    textAlign = TextAlign.Center,
                )

                Spacer(modifier = Modifier.height(12.dp))
            }
        }
    }
}

@Composable
private fun RoleSelectorCard(
    role: UserRole,
    selected: Boolean,
    accentColor: Color,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val bgColor by animateColorAsState(
        targetValue = if (selected) CosmicRoleSelectedBg else CosmicRoleUnselectedBg,
        label = "role_bg",
    )
    val borderColor by animateColorAsState(
        targetValue = if (selected) accentColor else Color.Transparent,
        label = "role_border",
    )

    Surface(
        modifier = modifier
            .clip(RoundedCornerShape(16.dp))
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(16.dp),
        color = bgColor,
        border = BorderStroke(2.dp, borderColor),
        shadowElevation = if (selected) 8.dp else 0.dp,
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Icon(
                    imageVector = if (role == UserRole.CREATOR) Icons.Default.Palette else Icons.Default.Campaign,
                    contentDescription = null,
                    tint = if (selected) {
                        if (role == UserRole.CREATOR) PrimaryFixed else SunsetOrange
                    } else OutlineVariant,
                    modifier = Modifier.size(24.dp),
                )
                if (selected) {
                    Icon(
                        imageVector = Icons.Default.CheckCircle,
                        contentDescription = "Selected",
                        tint = if (role == UserRole.CREATOR) PrimaryFixed else SunsetOrange,
                        modifier = Modifier.size(16.dp),
                    )
                }
            }
            Spacer(modifier = Modifier.height(10.dp))
            Text(
                text = role.title,
                style = MaterialTheme.typography.titleMedium.copy(
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold,
                ),
                color = if (selected) SurfaceBright else SurfaceVariant,
            )
            Spacer(modifier = Modifier.height(2.dp))
            Text(
                text = role.subtitle,
                style = MaterialTheme.typography.bodySmall.copy(fontSize = 11.sp),
                color = OutlineVariant,
            )
        }
    }
}

@Composable
private fun TrustAvatarCircle(
    initial: String,
    color: Color,
    modifier: Modifier = Modifier,
) {
    Box(
        modifier = modifier
            .size(20.dp)
            .clip(CircleShape)
            .background(color)
            .border(1.5.dp, CosmicDarkBg, CircleShape),
        contentAlignment = Alignment.Center,
    ) {
        Text(
            text = initial,
            style = MaterialTheme.typography.labelSmall.copy(fontSize = 9.sp),
            color = Color.White,
        )
    }
}

@Composable
private fun GoogleMarkIcon(modifier: Modifier = Modifier) {
    Canvas(modifier = modifier) {
        val strokeWidth = size.minDimension * 0.22f
        val inset = strokeWidth / 2f
        val arcSize = Size(size.width - strokeWidth, size.height - strokeWidth)
        val topLeft = Offset(inset, inset)
        drawArc(
            color = Color(0xFFEA4335),
            startAngle = -140f,
            sweepAngle = 95f,
            useCenter = false,
            topLeft = topLeft,
            size = arcSize,
            style = Stroke(width = strokeWidth, cap = StrokeCap.Butt),
        )
        drawArc(
            color = Color(0xFFFBBC05),
            startAngle = 140f,
            sweepAngle = 80f,
            useCenter = false,
            topLeft = topLeft,
            size = arcSize,
            style = Stroke(width = strokeWidth, cap = StrokeCap.Butt),
        )
        drawArc(
            color = Color(0xFF34A853),
            startAngle = 45f,
            sweepAngle = 95f,
            useCenter = false,
            topLeft = topLeft,
            size = arcSize,
            style = Stroke(width = strokeWidth, cap = StrokeCap.Butt),
        )
        drawArc(
            color = Color(0xFF4285F4),
            startAngle = -45f,
            sweepAngle = 90f,
            useCenter = false,
            topLeft = topLeft,
            size = arcSize,
            style = Stroke(width = strokeWidth, cap = StrokeCap.Butt),
        )
        drawLine(
            color = Color(0xFF4285F4),
            start = Offset(size.width * 0.52f, size.height * 0.5f),
            end = Offset(size.width - inset, size.height * 0.5f),
            strokeWidth = strokeWidth,
        )
    }
}

private data class SlideVisuals(
    val iconBg: Color,
    val iconTint: Color,
    val pillBg: Color,
    val pillText: Color,
    val icon: androidx.compose.ui.graphics.vector.ImageVector,
)
