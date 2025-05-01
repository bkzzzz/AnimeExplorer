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
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.bye7.animeexplorer.ui.theme.AnimeExplorerTheme
import com.bye7.animeexplorer.ui.theme.viewmodel.SettingsViewModel
import com.bye7.animeexplorer.ui.theme.viewmodel.SettingsViewModelFactory

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingsScreen(navController: NavHostController) {
    val context = LocalContext.current
    val viewModel: SettingsViewModel = viewModel(factory = SettingsViewModelFactory(context))
    val state by viewModel.uiState.collectAsState()
    var dropdownExpanded by remember { mutableStateOf(false) }
    var showDialog by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Settings") },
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
                Text("Dark Theme")
                Spacer(Modifier.weight(1f))
                Switch(checked = state.darkTheme, onCheckedChange = viewModel::setDarkTheme)
            }

            Text("Font Size")
            Row {
                listOf("Small", "Medium", "Large").forEach { size ->
                    RadioButton(
                        selected = state.fontSize == size,
                        onClick = { viewModel.setFontSize(size) }
                    )
                    Text(size, Modifier.padding(end = 8.dp))
                }
            }

            ExposedDropdownMenuBox(
                expanded = dropdownExpanded,
                onExpandedChange = { dropdownExpanded = !dropdownExpanded }
            ) {
                TextField(
                    value = state.fontSize,
                    onValueChange = {},
                    readOnly = true,
                    label = { Text("Font Size Picker") },
                    trailingIcon = {
                        ExposedDropdownMenuDefaults.TrailingIcon(expanded = dropdownExpanded)
                    },
                    modifier = Modifier.fillMaxWidth(),
                    colors = ExposedDropdownMenuDefaults.textFieldColors()
                )
                ExposedDropdownMenu(
                    expanded = dropdownExpanded,
                    onDismissRequest = { dropdownExpanded = false }
                ) {
                    listOf("Small", "Medium", "Large").forEach { option ->
                        DropdownMenuItem(
                            text = { Text(option) },
                            onClick = {
                                viewModel.setFontSize(option)
                                dropdownExpanded = false
                            }
                        )
                    }
                }
            }

            Row(verticalAlignment = Alignment.CenterVertically) {
                Text("From File")
                Spacer(Modifier.weight(1f))
                Switch(checked = state.fromFile, onCheckedChange = viewModel::setFromFile)
            }

            Button(
                onClick = { showDialog = true },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Open Options Dialog")
            }

            if (showDialog) {
                AlertDialog(
                    onDismissRequest = { showDialog = false },
                    title = { Text("Select Action") },
                    text = { Text("Choose an option below:") },
                    confirmButton = {
                        TextButton(onClick = {
                            viewModel.setDarkTheme(!state.darkTheme)
                            showDialog = false
                        }) {
                            Text(if (state.darkTheme) "Disable Dark Theme" else "Enable Dark Theme")
                        }
                    },
                    dismissButton = {
                        TextButton(onClick = {
                            viewModel.setFromFile(!state.fromFile)
                            showDialog = false
                        }) {
                            Text(if (state.fromFile) "Disable From File" else "Enable From File")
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
