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
    val vm: SettingsViewModel = viewModel(factory = SettingsViewModelFactory(context))
    val state by vm.uiState.collectAsState()
    var expanded by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Settings") },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Default.ArrowBack, null)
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
            // Dark theme switch
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text("Dark Theme")
                Spacer(Modifier.weight(1f))
                Switch(state.darkTheme, vm::setDarkTheme)
            }

            // Font-size radio buttons
            Text("Font Size")
            Row {
                listOf("Small", "Medium", "Large").forEach { size ->
                    RadioButton(state.fontSize == size, onClick = { vm.setFontSize(size) })
                    Text(size, Modifier.padding(end = 8.dp))
                }
            }

            // Exposed dropdown
            ExposedDropdownMenuBox(
                expanded = expanded,
                onExpandedChange = { expanded = !expanded }
            ) {
                TextField(
                    value = state.fontSize,
                    onValueChange = {},
                    readOnly = true,
                    label = { Text("Font Size Picker") },
                    trailingIcon = {
                        ExposedDropdownMenuDefaults.TrailingIcon(expanded)
                    },
                    modifier = Modifier
                        .menuAnchor()   // ← this call requires material3 ≥1.3.2
                        .fillMaxWidth(),
                    colors = ExposedDropdownMenuDefaults.textFieldColors()
                )
                ExposedDropdownMenu(
                    expanded = expanded,
                    onDismissRequest = { expanded = false }
                ) {
                    listOf("Small", "Medium", "Large").forEach { option ->
                        DropdownMenuItem(
                            text = { Text(option) },
                            onClick = {
                                vm.setFontSize(option)
                                expanded = false
                            }
                        )
                    }
                }
            }

            // From-file switch
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text("From File")
                Spacer(Modifier.weight(1f))
                Switch(state.fromFile, vm::setFromFile)
            }
        }
    }
}

@Preview
@Composable
fun PreviewSettings() {
    AnimeExplorerTheme {
        SettingsScreen(rememberNavController())
    }
}