package com.example.navpractice.pages

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.selection.selectable
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.navpractice.data.Data

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun SelectFood(){
    val foodOption = Data.foodOption

    var selectedOption by remember { mutableStateOf(foodOption[0]) }

    LazyColumn(Modifier.fillMaxSize().safeDrawingPadding()) {
        items(foodOption){
            food->
            Card(Modifier.padding(12.dp).selectable(
                selected = (food == selectedOption),
                onClick = {selectedOption = food}
            )) {
                Row(Modifier.padding(8.dp), verticalAlignment = Alignment.CenterVertically) {
                    RadioButton(
                        selected = (selectedOption == food),
                        onClick = null,
                        Modifier.padding(end = 12.dp)
                    )
                    Column{
                        Text(
                            text = food.name, fontWeight = FontWeight.Bold,
                            fontFamily = FontFamily.Cursive,
                            fontSize = 30.sp, modifier = Modifier.padding(4.dp)
                        )
                        Text(text = food.about, fontFamily = FontFamily.Serif,
                            fontSize = 15.sp, modifier = Modifier.padding(bottom = 8.dp))
                        Text(
                            text = "₹${food.price}", // This adds the symbol only in the UI
                            style = MaterialTheme.typography.bodyLarge,
                            color = Color(0xFF388E3C) // A nice green color for the price
                        )
                        
                    }
                }
            }

        }
        item { BottomBar() }
    }
}