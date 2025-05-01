package com.bye7.animeexplorer.ui.theme.screens

import android.os.Build
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.bye7.animeexplorer.R
import com.bye7.animeexplorer.ui.theme.AnimeExplorerTheme
import androidx.compose.foundation.Image
import androidx.compose.ui.res.painterResource
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun InfoScreen(navController: NavHostController) {
    val context = LocalContext.current
    val pkg = context.packageName
    val info = context.packageManager.getPackageInfo(pkg, 0)
    val version = info.versionName
    val code = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.P) {
        info.longVersionCode.toString()
    } else {
        @Suppress("DEPRECATION")
        info.versionCode.toString()
    }

    Scaffold(topBar = {
        TopAppBar(
            title = { Text("About") },
            navigationIcon = {
                IconButton(onClick = { navController.popBackStack() }) {
                    Icon(Icons.Default.ArrowBack, contentDescription = null)
                }
            }
        )
    }) { innerPadding ->
        Column(
            Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Image(
                painter = painterResource(R.drawable.ic_launcher_foreground),
                contentDescription = null,
                modifier = Modifier.size(64.dp)
            )
            Text("Package: $pkg", style = androidx.compose.material3.MaterialTheme.typography.bodyLarge)
            Text("Version: $version ($code)", style = androidx.compose.material3.MaterialTheme.typography.bodyLarge)
            Text("Build time: 2025/4/30", style = androidx.compose.material3.MaterialTheme.typography.bodyLarge)
        }
    }
}

@Preview(showBackground = true)
@Composable
fun InfoScreenPreview() {
    AnimeExplorerTheme {
        InfoScreen(rememberNavController())
    }
}
