package com.restu.firebase.view.controlNavigasi

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.restu.firebase.view.EntrySiswaScreen
import com.restu.firebase.view.HomeScreen
import com.restu.firebase.view.route.DestinasiDetail
import com.restu.firebase.view.route.DestinasiEntry
import com.restu.firebase.view.route.DestinasiHome

@Composable
fun DataSiswaApp(
    navController: NavHostController = rememberNavController(),
    modifier: Modifier = Modifier
) {
    HostNavigasi(navController = navController, modifier = modifier)
}
