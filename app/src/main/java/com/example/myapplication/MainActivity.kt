package com.example.myapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Call
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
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
                    modifier = Modifier
                ) {
                    BusinessCard(modifier = Modifier)
                }
            }

        }
    }
}


@Composable
fun BusinessCard(
    modifier: Modifier = Modifier


) {

    Column(
        modifier = modifier
            .background(Color(0xFFD0E6D2))
            .fillMaxSize()
    ) {
        Banner(modifier)
        Spacer(modifier.height(200.dp))

        ConnectCardInfo(
            modifier.align(Alignment.CenterHorizontally),
            Icons.Default.Call,
            "call me ",
            "010222200000 "
        )
        ConnectCardInfo(
            modifier.align(Alignment.CenterHorizontally),
            Icons.Default.Share,
            "share  ",
            "@shehab eldin   "
        )
        ConnectCardInfo(
            modifier.align(Alignment.CenterHorizontally),
            Icons.Default.Email,
            "call me ",
            "@shehab.com"
        )

    }

}

@Composable
fun Banner(modifier: Modifier) {
    Column(modifier.padding(start = 70.dp, top = 75.dp)) {
        val image = painterResource(R.drawable.androidlogo)
        Image(
            painter = image, "android logo",
            modifier
                .background(Color(0xFF073042))
                .size(150.dp)
                .align(Alignment.CenterHorizontally),
            contentScale = ContentScale.FillWidth
        )
        Text(
            text = "Ibrahim Shehab Eldin",
            modifier
                .align(Alignment.CenterHorizontally)
                .padding(top = 16.dp, bottom = 16.dp),
            fontFamily = FontFamily.Monospace,

            fontSize = 21.sp,

            )
        Text(
            "Android Developer ",
            modifier.align(Alignment.CenterHorizontally),
            color = colorResource(R.color.green),
            fontWeight = FontWeight.Bold,
            fontSize = 18.sp
        )
    }

}

@Composable
fun ConnectCardInfo(
    modifier: Modifier = Modifier,
    icon: ImageVector,
    description: String,
    text: String
) {
    Row(modifier) {
        Icon(
            imageVector = icon,
            contentDescription = description,
            modifier = modifier.size(21.dp),
            tint = colorResource(R.color.green)

        )

        Spacer(modifier.padding(20.dp))
        Text(text)
    }
}

@Composable
@Preview(showBackground = true)
fun GreetingImagePrev(modifier: Modifier = Modifier) {
    BusinessCard(modifier)
}









