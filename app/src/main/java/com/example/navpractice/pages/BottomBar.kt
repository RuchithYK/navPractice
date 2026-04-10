package com.example.navpractice.pages

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun BottomBar() {
    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceAround) {

        OutlinedButton(onClick = {}) {
            Text(text = "Cancel")
        }
        Button(onClick = {}) {
            Text(text = "Submit")
        }
    }

}