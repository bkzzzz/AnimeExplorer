package com.bye7.animeexplorer.ui.theme.screens

import android.content.Context
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.ExperimentalAnimationApi
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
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
import androidx.compose.animation.core.Spring.DampingRatioNoBouncy
import androidx.compose.animation.core.Spring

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

@OptIn(ExperimentalMaterial3Api::class, ExperimentalAnimationApi::class)
@Composable
fun HomeScreen(navController: NavHostController) {
    val context    = LocalContext.current
    val settingsVm: SettingsViewModel = viewModel(factory = SettingsViewModelFactory(context))
    val settings   by settingsVm.uiState.collectAsState()
    val animeVm: AnimeViewModel       = viewModel(factory = AnimeViewModelFactory(context))
    var query by remember { mutableStateOf("") }

    LaunchedEffect(settings.fromFile) {
        animeVm.loadList(fromFile = settings.fromFile)
    }
    val allItems by animeVm.list.collectAsState()
    val items = remember(allItems, query) {
        if (query.isBlank()) allItems else allItems.filter {
            it.title.contains(query, ignoreCase = true)
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(stringResource(R.string.home)) },
                actions = {
                    val sSource = remember { MutableInteractionSource() }
                    IconButton(
                        onClick = { navController.navigate("settings") },
                        modifier = Modifier.pressScale(sSource),
                        interactionSource = sSource
                    ) {
                        Icon(Icons.Default.Settings, contentDescription = stringResource(R.string.settings))
                    }
                    val iSource = remember { MutableInteractionSource() }
                    IconButton(
                        onClick = { navController.navigate("info") },
                        modifier = Modifier.pressScale(iSource),
                        interactionSource = iSource
                    ) {
                        Icon(Icons.Default.Info, contentDescription = stringResource(R.string.info))
                    }
                }
            )
        }
    ) { innerPadding ->
        Column(Modifier.fillMaxSize().padding(innerPadding)) {
            OutlinedTextField(
                value = query,
                onValueChange = { query = it },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(8.dp),
                label = { Text(stringResource(R.string.search)) },
                singleLine = true,
                trailingIcon = {
                    if (query.isNotEmpty()) {
                        val cSource = remember { MutableInteractionSource() }
                        IconButton(
                            onClick = { query = "" },
                            modifier = Modifier.pressScale(cSource),
                            interactionSource = cSource
                        ) {
                            Icon(Icons.Default.Close, contentDescription = stringResource(R.string.clear))
                        }
                    }
                }
            )
            LazyColumn(Modifier.fillMaxSize()) {
                items(items) { item ->
                    var visible by remember { mutableStateOf(false) }
                    LaunchedEffect(Unit) { visible = true }
                    AnimatedVisibility(visible = visible, enter = fadeIn(tween(500))) {
                        val rSource = remember { MutableInteractionSource() }
                        Row(
                            Modifier
                                .fillMaxWidth()
                                .pressScale(rSource)
                                .padding(8.dp)
                                .clickable { navController.navigate("detail/${item.mal_id}") },
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            AsyncImage(
                                model = ImageRequest.Builder(context)
                                    .data(item.images.jpg.image_url)
                                    .crossfade(500)
                                    .build(),
                                contentDescription = item.title,
                                modifier = Modifier.size(64.dp)
                            )
                            Column(Modifier.weight(1f).padding(start = 8.dp)) {
                                Text(item.title, style = MaterialTheme.typography.titleMedium)
                                //item.synopsis?.let {
                                  //  Text(
                                    //    it,
                                      //  style = MaterialTheme.typography.bodySmall,
                                        //maxLines = 2,
                                        //overflow = TextOverflow.Ellipsis
//                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
