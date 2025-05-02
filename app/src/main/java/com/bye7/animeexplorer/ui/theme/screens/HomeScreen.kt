package com.bye7.animeexplorer.ui.theme.screens
//animation included
import android.content.Context
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.ExperimentalAnimationApi
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import coil.compose.AsyncImage
import coil.request.ImageRequest
import com.bye7.animeexplorer.R
import com.bye7.animeexplorer.ui.theme.viewmodel.*

@Composable
fun Modifier.pressScale(
    interactionSource: MutableInteractionSource = remember { MutableInteractionSource() },
    pressedScale: Float = 0.2f
): Modifier {
    val isPressed by interactionSource.collectIsPressedAsState()
    val scale by animateFloatAsState(
        targetValue = if (isPressed) pressedScale else 1f,
        animationSpec = spring(dampingRatio = Spring.DampingRatioNoBouncy)
    )
    return this
        .graphicsLayer { scaleX = scale; scaleY = scale }
        .clickable(interactionSource = interactionSource, indication = null) {}
}

@OptIn(ExperimentalAnimationApi::class, ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(navController: NavHostController) {
    val context = LocalContext.current
    val settingsVm: SettingsViewModel = viewModel(factory = SettingsViewModelFactory(context))
    val settings by settingsVm.uiState.collectAsState()
    val animeVm: AnimeViewModel = viewModel(factory = AnimeViewModelFactory(context))

    LaunchedEffect(settings.fromFile) {
        animeVm.loadList(fromFile = settings.fromFile)
    }
    val items by animeVm.list.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(stringResource(R.string.home)) },
                actions = {
                    val settingsSource = remember { MutableInteractionSource() }
                    IconButton(
                        onClick = { navController.navigate("settings") },
                        modifier = Modifier.pressScale(settingsSource),
                        interactionSource = settingsSource
                    ) {
                        Icon(
                            Icons.Default.Settings,
                            contentDescription = stringResource(R.string.settings)
                        )
                    }
                    val infoSource = remember { MutableInteractionSource() }
                    IconButton(
                        onClick = { navController.navigate("info") },
                        modifier = Modifier.pressScale(infoSource),
                        interactionSource = infoSource
                    ) {
                        Icon(
                            Icons.Default.Info,
                            contentDescription = stringResource(R.string.info)
                        )
                    }
                }
            )
        }
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            items(items) { item ->
                var visible by remember { mutableStateOf(false) }
                LaunchedEffect(Unit) { visible = true }
                AnimatedVisibility(
                    visible = visible,
                    enter = fadeIn(animationSpec = tween(1000))
                ) {
                    Row(
                        Modifier
                            .fillMaxWidth()
                            .clickable { navController.navigate("detail/${item.mal_id}") }
                            .padding(8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        AsyncImage(
                            model = ImageRequest.Builder(LocalContext.current)
                                .data(item.images.jpg.image_url)
                                .crossfade(1000)
                                .build(),
                            contentDescription = item.title,
                            modifier = Modifier.size(64.dp)
                        )
                        Column(
                            Modifier
                                .weight(1f)
                                .padding(start = 8.dp)
                        ) {
                            Text(item.title, style = MaterialTheme.typography.titleMedium)
                            item.synopsis?.let { full ->
                                Text(
                                    full,
                                    style = MaterialTheme.typography.bodySmall,
                                    maxLines = 2,
                                    overflow = TextOverflow.Ellipsis
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
