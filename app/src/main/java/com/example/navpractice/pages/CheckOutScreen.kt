package com.example.navpractice.pages

import ads_mobile_sdk.bo
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun CheckOut(){
    Column(Modifier.fillMaxSize().safeDrawingPadding(), horizontalAlignment = Alignment.CenterHorizontally) {
        Column(Modifier.fillMaxWidth().padding(16.dp)) {
            Text(text = "Order Summary", modifier = Modifier.padding(bottom = 16.dp), fontSize = 28.sp, fontWeight = FontWeight.Bold)
            Row(Modifier.fillMaxWidth().padding(bottom = 8.dp), horizontalArrangement = Arrangement.SpaceBetween) {

                Text(text = "BBB", fontSize = 24.sp)
                Text(text = "$$$$", fontSize = 24.sp)
            }
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Text(text = "BBB", fontSize = 24.sp)
                Text(text = "$$$$", fontSize = 24.sp)
            }
        }
        Card(Modifier.padding(12.dp).fillMaxWidth(0.95f)) {
            Column(Modifier.fillMaxWidth().padding(16.dp)) {
                Row(
                    Modifier.fillMaxWidth().padding(bottom = 8.dp),
                    horizontalArrangement = Arrangement.End
                ) {
                    Text(text = "BBB", fontSize = 24.sp)
                    Text(text = "$$$$", fontSize = 24.sp)
                }
                Row(
                    Modifier.fillMaxWidth().padding(bottom = 8.dp),
                    horizontalArrangement = Arrangement.End
                ) {
                    Text(text = "BBB", fontSize = 24.sp)
                    Text(text = "$$$$", fontSize = 24.sp)
                }
                Row(
                    Modifier.fillMaxWidth().padding(bottom = 8.dp),
                    horizontalArrangement = Arrangement.End
                ) {
                    Text(text = "BBB", fontSize = 24.sp, fontWeight = FontWeight.Bold)
                    Text(text = "$$$$", fontSize = 24.sp, fontWeight = FontWeight.Bold)
                }
            }
        }

        BottomBar()
    }

}