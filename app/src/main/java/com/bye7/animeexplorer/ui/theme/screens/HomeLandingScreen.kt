package com.bye7.animeexplorer.ui.theme.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import com.bye7.animeexplorer.ui.theme.viewmodel.WeatherViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeLandingScreen(
    navController: NavHostController
) {
    val vm: WeatherViewModel = viewModel()
    val temp by vm.temp.collectAsState()
    LaunchedEffect(Unit) {
        vm.load(35.68, 139.76)
    }
    Scaffold(
        topBar = {
            TopAppBar(title = { Text("Landing") })
        }
    ) { padding ->
        Column(
            Modifier
                .fillMaxSize()
                .padding(padding),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            if (temp == null) {
                Text("Loading temperature…")
            } else {
                Text(
                    "Current temperature: ${"%.1f".format(temp)}°C",
                    style = MaterialTheme.typography.headlineSmall
                )
            }
            Spacer(Modifier.height(24.dp))
            Button(onClick = { navController.navigate("home") }) {
                Text("Go to Main")
            }
        }
    }
}
