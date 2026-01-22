package com.example.myapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.myapplication.ui.theme.MyApplicationTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {

            MyApplicationTheme {
                Surface(
                    modifier = Modifier
                ) {
                    ComposeQuadrant(modifier = Modifier)
                }
            }

        }
    }
}


@Composable
fun ComposeQuadrant(
    modifier: Modifier = Modifier

) {
    Column(modifier.fillMaxSize()) {

        Row(Modifier.weight(1f)) {

            CardInfo(
                modifier.weight(1f).background(Color(0xFFEADDFF)),
                stringResource(R.string.Text_composable),
                stringResource(R.string.Displays_text)
            )
            CardInfo(
                modifier.weight(1f).background(Color(0xFFD0BCFF)),
                stringResource(R.string.Image_composable),
                stringResource(R.string.Creates_composable)
            )

        }

        Row(Modifier.weight(1f)) {

            CardInfo(
                modifier.weight(1f).background(Color(0xFFB69DF8)),
                stringResource(R.string.Row_composable),
                stringResource(R.string.layout_composables)
            )
            CardInfo(
                modifier.weight(1f).background(Color(0xFFF6EDFF)),
                stringResource(R.string.column_description),
                stringResource(R.string.layout_composable_description)
            )

        }


    }

}

@Composable
fun CardInfo(modifier: Modifier = Modifier, title: String, subject: String) {
    Column(
        modifier,
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text(text = title, modifier.padding(16.dp), fontWeight = FontWeight.Bold)
        Text(text = subject, modifier.padding( 5.dp), textAlign = TextAlign.Justify)


    }


}


@Composable
@Preview(showBackground = true)
fun GreetingImagePrev(modifier: Modifier = Modifier) {
    ComposeQuadrant(modifier)

}









