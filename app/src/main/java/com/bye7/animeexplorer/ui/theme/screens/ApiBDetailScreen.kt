package com.bye7.animeexplorer.ui.theme.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import com.bye7.animeexplorer.ui.theme.viewmodel.AnimeViewModel
import com.bye7.animeexplorer.ui.theme.viewmodel.AnimeViewModelFactory

@Composable
fun ApiBDetailScreen(
    navController: NavHostController,
    id: Int,
    fromFile: Boolean,
    vm: AnimeViewModel = viewModel(factory = AnimeViewModelFactory(LocalContext.current))
) {
    LaunchedEffect(id, fromFile) {
        vm.loadDetail(id, fromFile)
    }
    val detail by vm.detail.collectAsState()
    val current = detail
    if (current == null) {
        Text(
            "Loading…",
            modifier = Modifier.padding(16.dp),
            style = androidx.compose.material3.MaterialTheme.typography.bodyLarge
        )
    } else {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                current.title ?: "[No Title]",
                style = androidx.compose.material3.MaterialTheme.typography.titleLarge
            )
            Text(
                current.synopsis ?: "[No Synopsis Available]",
                style = androidx.compose.material3.MaterialTheme.typography.bodyLarge,
                modifier = Modifier.padding(top = 8.dp)
            )
        }
    }
}
