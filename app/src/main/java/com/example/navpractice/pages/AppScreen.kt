package com.example.navpractice.pages

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.navpractice.R
import com.example.navpractice.model.OrderViewModel

enum class Screen(){
    Start(),
    Food(),
    Dessert(),
    CheckOut()
}

@Composable
fun StartScreen(modifier: Modifier= Modifier){
    Column(verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)) {
        Image(painter = painterResource(R.drawable.logo), contentDescription = null,
            modifier.clip(CircleShape), contentScale = ContentScale.Fit)
        Spacer(modifier.padding(bottom = 28.dp))
        Text(text = "HOYSALA RESORT", fontSize = 36.sp,
            fontWeight = FontWeight.Bold
        , fontFamily = FontFamily.Serif, color = MaterialTheme.colorScheme.onBackground
        )
        Button(onClick = {},modifier
            .fillMaxWidth(0.9f)
            .padding(top = 36.dp)) {
            Text(text = "Start")
        }
    }
}

@Composable
fun AppLayout(modifier: Modifier= Modifier){
    val viewModel : OrderViewModel = viewModel()
    val state  by viewModel.uiState.collectAsState()
    val navController :NavHostController = rememberNavController()

    NavHost(navController = navController, startDestination = Screen.Start,){
        composable(route = Screen.Start.toString()){
            StartScreen()
        }
    }


}

@Preview(showSystemUi = true, showBackground = true)
@Composable
fun App(){
    AppLayout()
}