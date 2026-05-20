package com.example.pm_sfp.interfaces

import android.widget.Button
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.ElevatedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.LineHeightStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController


@Composable
fun HomeScreen(navController: NavHostController){
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Proyecto PM", fontSize = 28.sp)


        ElevatedButton (onClick = { navController.navigate(Routes.AUDIO) },
            modifier = Modifier
                .width(200.dp)
                .height(60.dp)
        ) {
            Text("Ir a Audio", fontSize = 18.sp)
        }
        ElevatedButton (onClick = { navController.navigate(Routes.IMAGE) },
            modifier = Modifier
                .width(200.dp)
                .height(60.dp)
        ) {
            Text("Ir a Imagen", fontSize = 18.sp)
        }
        ElevatedButton (onClick = { navController.navigate(Routes.CAMERA) },
            modifier = Modifier
                .width(200.dp)
                .height(60.dp)
        ) {
            Text("Ir a Camara", fontSize = 18.sp)
        }
        ElevatedButton (onClick = { navController.navigate(Routes.VIDEO) },
            modifier = Modifier
                .width(200.dp)
                .height(60.dp)
        ) {
            Text("Ir a Video", fontSize = 18.sp)
        }
    }
}