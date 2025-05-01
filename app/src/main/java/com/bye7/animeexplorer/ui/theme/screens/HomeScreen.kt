package com.bye7.animeexplorer.ui.theme.screens

import androidx.compose.foundation.clickable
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
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import coil.compose.AsyncImage
import com.bye7.animeexplorer.ui.theme.viewmodel.AnimeViewModel
import com.bye7.animeexplorer.ui.theme.viewmodel.AnimeViewModelFactory
import com.bye7.animeexplorer.ui.theme.viewmodel.SettingsViewModel
import com.bye7.animeexplorer.ui.theme.viewmodel.SettingsViewModelFactory

@OptIn(ExperimentalMaterial3Api::class)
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
                title = { Text("Home") },
                actions = {
                    IconButton(onClick = { navController.navigate("settings") }) {
                        Icon(Icons.Default.Settings, contentDescription = "Settings")
                    }
                    IconButton(onClick = { navController.navigate("info") }) {
                        Icon(Icons.Default.Info, contentDescription = "Info")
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
                Row(
                    Modifier
                        .fillMaxWidth()
                        .clickable {
                            navController.navigate(
                                "detail/${item.mal_id}?fromFile=${settings.fromFile}"
                            )
                        }
                        .padding(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    AsyncImage(
                        model = item.images.jpg.image_url,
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
                                text = full,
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
