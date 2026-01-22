package com.example.myapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.myapplication.ui.theme.MyApplicationTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {

            MyApplicationTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    GreetingText(
                        massage = "Happy Birthday Shehab Eldin!",
                        from = "From Grand Fa.",
                        modifier = Modifier.padding(8.dp)
                    )
                }
            }
        }
    }
}


@Composable
fun GreetingText(massage: String, from: String, modifier: Modifier = Modifier) {
    Birthday(massage, from, modifier)

}


@Composable
fun Birthday(massage: String, from: String, modifier: Modifier = Modifier) {
    Column(
        verticalArrangement = Arrangement.Center,
        modifier = modifier.fillMaxSize(),

        ) {

        Text(
            massage, modifier,
            fontSize = 80.sp,
            lineHeight = 100.sp,
            color = Color.Blue,
            textAlign = TextAlign.Center

        )
        Text(
            from,
            modifier.align(Alignment.End),
            fontSize = 21.sp,
            color = Color.Green,
            lineHeight = 100.sp
        )
    }
}

@Composable
@Preview
fun BirthdayPrev(modifier: Modifier = Modifier) {

    Birthday("H B D,Shehab Eldin", "From: grand Father", modifier)
}









