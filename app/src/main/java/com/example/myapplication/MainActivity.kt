package com.example.myapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.myapplication.ui.theme.MyApplicationTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            MyApplicationTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    ArtSpaceApp()
                }
            }
        }
    }
}

@Composable
fun ArtSpaceApp(modifier: Modifier = Modifier) {
    var result by remember { mutableIntStateOf(1) }

    val input = when (result) {
        0 -> painterResource(R.drawable.ph1)
        1 -> painterResource(R.drawable.ph2)
        2 -> painterResource(R.drawable.ph3)
        3 -> painterResource(R.drawable.ph4)
        4 -> painterResource(R.drawable.ph5)
        else -> painterResource(R.drawable.ph6)
    }

    var resultText by remember { mutableIntStateOf(1) }
    val content = when (resultText) {
        0 -> stringResource(R.string.desc_museum_horse_painting)
        1 -> stringResource(R.string.desc_colorful_swirl_fluid_art)
        2 -> stringResource(R.string.desc_museum_horse_painting)
       3 -> stringResource(R.string.desc_green_white_fluid_art)
       4 -> stringResource(R.string.desc_colorful_swirl_fluid_art)
        else -> stringResource(R.string.desc_surreal_studio_painting)
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.SpaceBetween, // صورة + نص في النص و أزرار تحت
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
            modifier = Modifier.weight(1f)
        ) {
            Image(
                painter = input,
                contentDescription = content,
                modifier = Modifier.size(200.dp)
            )
            Spacer(modifier = Modifier.height(16.dp))
            Text(text = content)
        }

        Control(
            prevOnClick = {
                resultText = (resultText - 1 + 6) % 6
                result = (result - 1 + 3) % 3
            },
            nextOnClick = {
                resultText = (resultText + 1) % 6
                result = (result + 1) % 6
            }
        )
    }
}

@Composable
fun Control(prevOnClick: () -> Unit, nextOnClick: () -> Unit) {
    Row(
        horizontalArrangement = Arrangement.SpaceEvenly,
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier.fillMaxWidth()
    ) {
        Button(onClick = { prevOnClick() }) { Text("Prev") }
        Button(onClick = { nextOnClick() }) { Text("Next") }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewArtSpace() {
    MyApplicationTheme {
        ArtSpaceApp()
    }
}
