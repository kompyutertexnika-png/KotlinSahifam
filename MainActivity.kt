package com.example.lesson10

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.* // ✅ Column, Row, Box uchun kerak
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.* // ✅ Material3 komponentlari uchun
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.sp
import com.example.lesson10.ui.theme.Lesson10Theme
import androidx.compose.foundation.lazy.items // ✅ LazyColumn/LazyRow bilan ishlaydi
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.layout.ModifierInfo
import androidx.compose.runtime.*
import androidx.compose.foundation.verticalScroll

import androidx.compose.foundation.rememberScrollState





class MainActivity : ComponentActivity(){
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            Column{
                funksiya1()
            }
        }
    }
}

@Composable


fun funksiya1() {
    Text(
        text = "10-mavzu: LazyColumn, LazyRow, items()",
        modifier = Modifier.padding(all = 20.dp),
        fontSize = 25.sp,
        color = Color.Blue
    )

    Spacer(modifier = Modifier.padding(all = 30.dp))

    val mevalar = listOf("Olma", "Anor", "Banan", "Nok", "Shaftoli", "Uzum")

   Column(modifier = Modifier.padding(bottom = 40.dp).verticalScroll(rememberScrollState() )) {
//        items(100) { index ->
//            Text(
//                text = "Item ${index+1}",
//                fontSize = 20.sp,
//                modifier = Modifier
//                    .padding(10.dp)
//            )
//        }
//    }

       //var son by remember { mutableStateOf(0) }

       for (son in 1..100) {
           Text(text = "$son - Savol")
       }


   }}
