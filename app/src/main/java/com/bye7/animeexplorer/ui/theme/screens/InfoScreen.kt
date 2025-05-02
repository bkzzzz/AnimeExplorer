package com.bye7.animeexplorer.ui.theme.screens

import android.os.Build
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.bye7.animeexplorer.R
import com.bye7.animeexplorer.ui.theme.AnimeExplorerTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun InfoScreen(navController: NavHostController) {
    val ctx    = LocalContext.current
    val name   = stringResource(R.string.app_name)
    val pkg    = ctx.packageName
    val info   = ctx.packageManager.getPackageInfo(pkg, 0)
    val ver    = info.versionName.orEmpty()
    val code   = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.P) info.longVersionCode.toString()
    else @Suppress("DEPRECATION") info.versionCode.toString()
    val sdk    = Build.VERSION.SDK_INT.toString()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(stringResource(R.string.about)) },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = stringResource(R.string.back))
                    }
                }
            )
        }
    ) { innerPadding ->
        Column(
            Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Image(
                painter = painterResource(R.drawable.ic_launche_new),
                contentDescription = null,
                modifier = Modifier.size(64.dp)
            )
            Text(stringResource(R.string.app_name_label, name), style = MaterialTheme.typography.bodyLarge)
            Text(stringResource(R.string.package_label, pkg), style = MaterialTheme.typography.bodyLarge)
            Text(stringResource(R.string.version_label, ver, code), style = MaterialTheme.typography.bodyLarge)
            Text(stringResource(R.string.sdk_label, sdk), style = MaterialTheme.typography.bodyLarge)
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
