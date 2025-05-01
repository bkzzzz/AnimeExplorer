package com.bye7.animeexplorer.ui.theme.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import com.bye7.animeexplorer.ui.theme.viewmodel.AnimeViewModel

@Composable
fun ApiAListScreen(navController: NavHostController, vm: AnimeViewModel = viewModel()) {
    LaunchedEffect(Unit) { vm.loadList() }
    val items by vm.list.collectAsState()
    LazyColumn {
        items(items) { item ->
            Text(
                item.title,
                Modifier
                    .clickable { navController.navigate("detail/${item.mal_id}") }
                    .padding(16.dp),
                style = androidx.compose.material3.MaterialTheme.typography.bodyLarge
            )
        }
    }
}
