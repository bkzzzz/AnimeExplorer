package com.bye7.animeexplorer.ui.theme.screens

import android.content.Context
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.bye7.animeexplorer.R
import com.bye7.animeexplorer.ui.theme.AnimeExplorerTheme
import com.bye7.animeexplorer.ui.theme.viewmodel.SettingsViewModel
import com.bye7.animeexplorer.ui.theme.viewmodel.SettingsViewModelFactory

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingsScreen(navController: NavHostController) {
    val context = LocalContext.current
    val viewModel: SettingsViewModel =
        viewModel(factory = SettingsViewModelFactory(context))
    val state by viewModel.uiState.collectAsState()
    var showDialog by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(stringResource(R.string.settings)) },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = null)
                    }
                }
            )
        }
    ) { padding ->
        Column(
            Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(stringResource(R.string.dark_theme))
                Spacer(Modifier.weight(1f))
                Switch(
                    checked = state.darkTheme,
                    onCheckedChange = viewModel::setDarkTheme
                )
            }

            Text(stringResource(R.string.font_size))
            Row {
                val sizes = listOf(
                    stringResource(R.string.small),
                    stringResource(R.string.medium),
                    stringResource(R.string.large)
                )
                sizes.forEach { size ->
                    RadioButton(
                        selected = state.fontSize == size,
                        onClick = { viewModel.setFontSize(size) }
                    )
                    Text(size, Modifier.padding(end = 8.dp))
                }
            }

            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(stringResource(R.string.from_file))
                Spacer(Modifier.weight(1f))
                Switch(
                    checked = state.fromFile,
                    onCheckedChange = viewModel::setFromFile
                )
            }

            Button(
                onClick = { showDialog = true },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(stringResource(R.string.open_options_dialog))
            }

            if (showDialog) {
                AlertDialog(
                    onDismissRequest = { showDialog = false },
                    title = { Text(stringResource(R.string.select_action)) },
                    text = { Text(stringResource(R.string.choose_option)) },
                    confirmButton = {
                        TextButton(onClick = {
                            viewModel.setDarkTheme(!state.darkTheme)
                            showDialog = false
                        }) {
                            Text(
                                if (state.darkTheme)
                                    stringResource(R.string.disable_dark_theme)
                                else
                                    stringResource(R.string.enable_dark_theme)
                            )
                        }
                    },
                    dismissButton = {
                        TextButton(onClick = {
                            viewModel.setFromFile(!state.fromFile)
                            showDialog = false
                        }) {
                            Text(
                                if (state.fromFile)
                                    stringResource(R.string.disable_from_file)
                                else
                                    stringResource(R.string.enable_from_file)
                            )
                        }
                    }
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun SettingsScreenPreview() {
    AnimeExplorerTheme {
        SettingsScreen(rememberNavController())
    }
}
