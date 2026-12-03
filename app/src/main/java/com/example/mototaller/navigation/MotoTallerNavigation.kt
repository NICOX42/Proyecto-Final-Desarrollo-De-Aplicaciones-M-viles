package com.example.mototaller.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.example.mototaller.R
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.mototaller.view.IngresoMotoView
import com.example.mototaller.view.ReporteView
import com.example.mototaller.view.SensorView

private enum class Pestana(val titulo: String, val icono: String) {
    Ingresos("Ingresos", "▤"),
    Sensores("Sensores", "↔"),
    Reportes("Reportes", "↑")
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MotoTallerNavigation() {
    val nav = rememberNavController()
    val entrada by nav.currentBackStackEntryAsState()
    Scaffold(
        topBar = { TopAppBar(title = { Text(stringResource(R.string.app_name)) }) },
        bottomBar = {
            NavigationBar {
                Pestana.entries.forEach { pestana ->
                    NavigationBarItem(
                        selected = entrada?.destination?.route == pestana.name,
                        onClick = {
                            nav.navigate(pestana.name) {
                                popUpTo(Pestana.Ingresos.name) { saveState = true }
                                launchSingleTop = true
                                restoreState = true
                            }
                        },
                        icon = { Text(pestana.icono) },
                        label = { Text(pestana.titulo) }
                    )
                }
            }
        }
    ) { padding ->
        NavHost(nav, startDestination = Pestana.Ingresos.name, modifier = Modifier.padding(padding)) {
            composable(Pestana.Ingresos.name) { IngresoMotoView() }
            composable(Pestana.Sensores.name) { SensorView() }
            composable(Pestana.Reportes.name) { ReporteView() }
        }
    }
}
