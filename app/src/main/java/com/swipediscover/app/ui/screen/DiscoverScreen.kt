package com.swipediscover.app.ui.screen

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.Replay
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.AssistChip
import androidx.compose.material3.AssistChipDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.FilledIconButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.swipediscover.app.model.Venue
import com.swipediscover.app.ui.theme.Indigo
import com.swipediscover.app.ui.theme.IndigoLight
import com.swipediscover.app.ui.theme.Orange
import com.swipediscover.app.ui.theme.Slate
import com.swipediscover.app.viewmodel.AppViewModel
import kotlinx.coroutines.launch
import kotlin.math.abs
import kotlin.math.roundToInt

@Composable
fun DiscoverScreen(viewModel: AppViewModel) {
    val venueQueue by viewModel.venueQueue.collectAsState()
    var dropdownExpanded by remember { mutableStateOf(false) }
    var selectedFilter by remember { mutableStateOf("All Venues") }

    val filterOptions = listOf("All Venues", "Restaurants", "Bars", "Cafes", "Activities")

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        // Header
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp, vertical = 16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column {
                Text(
                    text = "Discover",
                    fontSize = 28.sp,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onBackground
                )
                Text(
                    text = "Edinburgh · Festival Fringe 2026",
                    fontSize = 13.sp,
                    color = Slate
                )
            }

            Box {
                Surface(
                    shape = RoundedCornerShape(50),
                    color = MaterialTheme.colorScheme.surface,
                    shadowElevation = 2.dp,
                    onClick = { dropdownExpanded = true }
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = selectedFilter,
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Medium,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Icon(
                            imageVector = Icons.Filled.KeyboardArrowDown,
                            contentDescription = "Dropdown",
                            modifier = Modifier.size(16.dp),
                            tint = Slate
                        )
                    }
                }
                DropdownMenu(
                    expanded = dropdownExpanded,
                    onDismissRequest = { dropdownExpanded = false }
                ) {
                    filterOptions.forEach { option ->
                        DropdownMenuItem(
                            text = { Text(option) },
                            onClick = {
                                selectedFilter = option
                                dropdownExpanded = false
                            }
                        )
                    }
                }
            }
        }

        // Card stack area
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
                .padding(horizontal = 16.dp),
            contentAlignment = Alignment.Center
        ) {
            if (venueQueue.isEmpty()) {
                EmptyDiscoverState()
            } else {
                // Show up to 3 cards in the stack
                val stackSize = minOf(venueQueue.size, 3)
                for (i in stackSize - 1 downTo 0) {
                    val venue = venueQueue[i]
                    if (i == 0) {
                        SwipeableCard(
                            venue = venue,
                            onSwipeLeft = { viewModel.nopeVenue(venue) },
                            onSwipeRight = { viewModel.likeVenue(venue) },
                            zIndex = stackSize.toFloat()
                        )
                    } else {
                        // Background cards in the stack
                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(480.dp)
                                .graphicsLayer {
                                    scaleX = 1f - (i * 0.03f)
                                    scaleY = 1f - (i * 0.03f)
                                    translationY = (i * 12).dp.toPx()
                                },
                            shape = RoundedCornerShape(24.dp),
                            colors = CardDefaults.cardColors(
                                containerColor = MaterialTheme.colorScheme.surface
                            ),
                            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                        ) {}
                    }
                }
            }
        }

        // Action buttons
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 40.dp, vertical = 24.dp),
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Rewind button (Slate)
            FilledIconButton(
                onClick = { viewModel.rewindLastSwipe() },
                modifier = Modifier.size(56.dp),
                colors = IconButtonDefaults.filledIconButtonColors(
                    containerColor = Slate.copy(alpha = 0.2f),
                    contentColor = Slate
                )
            ) {
                Icon(
                    imageVector = Icons.Filled.Replay,
                    contentDescription = "Rewind",
                    modifier = Modifier.size(24.dp)
                )
            }

            // Nope button (Orange) - larger
            FilledIconButton(
                onClick = {
                    if (venueQueue.isNotEmpty()) {
                        viewModel.nopeVenue(venueQueue[0])
                    }
                },
                modifier = Modifier.size(72.dp),
                colors = IconButtonDefaults.filledIconButtonColors(
                    containerColor = Orange,
                    contentColor = Color.White
                )
            ) {
                Icon(
                    imageVector = Icons.Filled.Close,
                    contentDescription = "Nope",
                    modifier = Modifier.size(32.dp)
                )
            }

            // Like button (Indigo) - larger
            FilledIconButton(
                onClick = {
                    if (venueQueue.isNotEmpty()) {
                        viewModel.likeVenue(venueQueue[0])
                    }
                },
                modifier = Modifier.size(72.dp),
                colors = IconButtonDefaults.filledIconButtonColors(
                    containerColor = Indigo,
                    contentColor = Color.White
                )
            ) {
                Icon(
                    imageVector = Icons.Filled.Favorite,
                    contentDescription = "Like",
                    modifier = Modifier.size(32.dp)
                )
            }

            // Placeholder for symmetry (star/super like)
            FilledIconButton(
                onClick = { },
                modifier = Modifier.size(56.dp),
                colors = IconButtonDefaults.filledIconButtonColors(
                    containerColor = Color(0xFFFBBF24).copy(alpha = 0.2f),
                    contentColor = Color(0xFFFBBF24)
                )
            ) {
                Icon(
                    imageVector = Icons.Filled.Star,
                    contentDescription = "Super Like",
                    modifier = Modifier.size(24.dp)
                )
            }
        }
    }
}

@Composable
fun SwipeableCard(
    venue: Venue,
    onSwipeLeft: () -> Unit,
    onSwipeRight: () -> Unit,
    zIndex: Float
) {
    val scope = rememberCoroutineScope()
    val offsetX = remember { Animatable(0f) }
    val offsetY = remember { Animatable(0f) }

    val swipeThreshold = 300f
    val rotation = (offsetX.value / 20f).coerceIn(-15f, 15f)
    val likeAlpha = (offsetX.value / swipeThreshold).coerceIn(0f, 1f)
    val nopeAlpha = (-offsetX.value / swipeThreshold).coerceIn(0f, 1f)

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(480.dp)
            .offset { IntOffset(offsetX.value.roundToInt(), offsetY.value.roundToInt()) }
            .rotate(rotation)
            .graphicsLayer { this.shadowElevation = 8.dp.toPx() }
            .pointerInput(Unit) {
                detectDragGestures(
                    onDragEnd = {
                        when {
                            offsetX.value > swipeThreshold -> {
                                scope.launch {
                                    offsetX.animateTo(
                                        targetValue = 1000f,
                                        animationSpec = tween(300)
                                    )
                                    onSwipeRight()
                                    offsetX.snapTo(0f)
                                    offsetY.snapTo(0f)
                                }
                            }
                            offsetX.value < -swipeThreshold -> {
                                scope.launch {
                                    offsetX.animateTo(
                                        targetValue = -1000f,
                                        animationSpec = tween(300)
                                    )
                                    onSwipeLeft()
                                    offsetX.snapTo(0f)
                                    offsetY.snapTo(0f)
                                }
                            }
                            else -> {
                                scope.launch {
                                    offsetX.animateTo(
                                        targetValue = 0f,
                                        animationSpec = spring(
                                            dampingRatio = Spring.DampingRatioMediumBouncy,
                                            stiffness = Spring.StiffnessLow
                                        )
                                    )
                                    offsetY.animateTo(
                                        targetValue = 0f,
                                        animationSpec = spring(
                                            dampingRatio = Spring.DampingRatioMediumBouncy,
                                            stiffness = Spring.StiffnessLow
                                        )
                                    )
                                }
                            }
                        }
                    },
                    onDrag = { change, dragAmount ->
                        change.consume()
                        scope.launch {
                            offsetX.snapTo(offsetX.value + dragAmount.x)
                            offsetY.snapTo(offsetY.value + dragAmount.y)
                        }
                    }
                )
            }
    ) {
        Card(
            modifier = Modifier.fillMaxSize(),
            shape = RoundedCornerShape(24.dp),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.surface
            ),
            elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
        ) {
            Box(modifier = Modifier.fillMaxSize()) {
                // Card background gradient (simulating venue color/image)
                val venueGradient = Brush.verticalGradient(
                    colors = listOf(
                        Indigo.copy(alpha = 0.15f),
                        Indigo.copy(alpha = 0.05f)
                    )
                )
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(240.dp)
                        .clip(RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp))
                        .background(
                            brush = Brush.verticalGradient(
                                colors = listOf(
                                    Indigo.copy(alpha = 0.3f),
                                    Orange.copy(alpha = 0.2f),
                                    Color(0xFF1E293B)
                                )
                            )
                        )
                ) {
                    // Venue initial/monogram as placeholder
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = venue.name.first().toString(),
                            fontSize = 80.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.White.copy(alpha = 0.3f)
                        )
                    }
                    // Overlay gradient at bottom of image
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(80.dp)
                            .align(Alignment.BottomCenter)
                            .background(
                                brush = Brush.verticalGradient(
                                    colors = listOf(
                                        Color.Transparent,
                                        MaterialTheme.colorScheme.surface
                                    )
                                )
                            )
                    )
                }

                // Content below image
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .align(Alignment.BottomCenter)
                        .padding(20.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = venue.name,
                            fontSize = 22.sp,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSurface,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                            modifier = Modifier.weight(1f)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = venue.price,
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Medium,
                            color = Slate
                        )
                    }

                    Spacer(modifier = Modifier.height(4.dp))

                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Filled.Star,
                            contentDescription = null,
                            tint = Color(0xFFFBBF24),
                            modifier = Modifier.size(16.dp)
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            text = venue.rating.toString(),
                            fontSize = 14.sp,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    // Tags
                    Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        venue.tags.take(3).forEach { tag ->
                            AssistChip(
                                onClick = {},
                                label = {
                                    Text(
                                        text = tag,
                                        fontSize = 11.sp,
                                        fontWeight = FontWeight.Medium
                                    )
                                },
                                colors = AssistChipDefaults.assistChipColors(
                                    containerColor = Indigo.copy(alpha = 0.1f),
                                    labelColor = Indigo
                                ),
                                border = AssistChipDefaults.assistChipBorder(
                                    enabled = true,
                                    borderColor = Indigo.copy(alpha = 0.3f)
                                )
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(10.dp))

                    Text(
                        text = venue.description,
                        fontSize = 13.sp,
                        color = Slate,
                        maxLines = 3,
                        overflow = TextOverflow.Ellipsis,
                        lineHeight = 18.sp
                    )
                }

                // LIKE stamp overlay
                if (likeAlpha > 0f) {
                    Box(
                        modifier = Modifier
                            .align(Alignment.TopStart)
                            .padding(24.dp)
                            .rotate(-15f)
                            .border(
                                width = 3.dp,
                                color = Color(0xFF22C55E).copy(alpha = likeAlpha),
                                shape = RoundedCornerShape(8.dp)
                            )
                            .padding(horizontal = 12.dp, vertical = 6.dp)
                    ) {
                        Text(
                            text = "LIKE",
                            fontSize = 28.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = Color(0xFF22C55E).copy(alpha = likeAlpha)
                        )
                    }
                }

                // NOPE stamp overlay
                if (nopeAlpha > 0f) {
                    Box(
                        modifier = Modifier
                            .align(Alignment.TopEnd)
                            .padding(24.dp)
                            .rotate(15f)
                            .border(
                                width = 3.dp,
                                color = Orange.copy(alpha = nopeAlpha),
                                shape = RoundedCornerShape(8.dp)
                            )
                            .padding(horizontal = 12.dp, vertical = 6.dp)
                    ) {
                        Text(
                            text = "NOPE",
                            fontSize = 28.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = Orange.copy(alpha = nopeAlpha)
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun EmptyDiscoverState() {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
        modifier = Modifier.padding(32.dp)
    ) {
        Text(
            text = "You've seen all venues!",
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onBackground
        )
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = "Use the rewind button to revisit venues, or check your Trip Board.",
            fontSize = 14.sp,
            color = Slate,
            lineHeight = 20.sp
        )
    }
}
