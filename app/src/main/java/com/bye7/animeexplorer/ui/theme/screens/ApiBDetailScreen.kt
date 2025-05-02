package com.bye7.animeexplorer.ui.theme.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import com.bye7.animeexplorer.R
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
    val detailState = vm.detail.collectAsState()
    val detail = detailState.value

    if (detail == null) {
        Text(
            text = stringResource(R.string.loading),
            modifier = Modifier.padding(16.dp),
            style = MaterialTheme.typography.bodyLarge
        )
    } else {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = detail.title ?: stringResource(R.string.no_title),
                style = MaterialTheme.typography.titleLarge
            )
            Text(
                text = detail.synopsis ?: stringResource(R.string.no_synopsis),
                style = MaterialTheme.typography.bodyLarge,
                modifier = Modifier.padding(top = 8.dp)
            )
        }
    }
}
