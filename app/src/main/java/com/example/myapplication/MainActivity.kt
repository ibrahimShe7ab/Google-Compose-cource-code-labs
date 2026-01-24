package com.example.myapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.sp
import com.example.myapplication.ui.theme.MyApplicationTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {

            MyApplicationTheme {
                Surface(
                    modifier = Modifier,
                ) {
                    LemonadeApp()
                }
            }

        }
    }
}

@Composable
fun LemonadeApp(modifier: Modifier = Modifier) {
    LemonadeImageAndText(modifier)

}

@Composable
fun LemonadeImageAndText(modifier: Modifier) {
    var result by rememberSaveable { mutableIntStateOf(0) }
    var resultText by rememberSaveable { mutableIntStateOf(0) }


    val image = when (result) {
        0 -> painterResource(R.drawable.lemon_tree)
        1 -> painterResource(R.drawable.lemon_squeeze)
        2 -> painterResource(R.drawable.lemon_drink)
        3 -> painterResource(R.drawable.lemon_restart)
        else -> painterResource(R.drawable.lemon_restart)
    }

    val text = when (resultText) {
        0 -> stringResource(R.string.Lemon_tree)
        1 -> stringResource(R.string.Lemon)
        2 -> stringResource(R.string.Glass_of_lemonade)
        3 -> stringResource(R.string.Empty_glass)
        else -> stringResource(R.string.Empty_glass)

    }
    Text(
        text = stringResource(R.string.lemonade),
        modifier
            .fillMaxWidth()
            .background(colorResource(R.color.yellow)),
        textAlign = TextAlign.Center,
        fontSize = 21.sp,
        fontWeight = FontWeight.Bold,
        lineHeight = 100.sp,


        )

    Column(
        modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {


        Image(painter = image, contentDescription = image.toString(), modifier.clickable {

            resultText = (resultText + 1) % 4
            result = (result + 1) % 4
        })
        Text(text = text, modifier)
    }
}




