package com.example.myapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.annotation.StringRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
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
                    modifier = Modifier
                ) {
                    Article(R.string.title, R.string.content_part1, R.string.content_part2)
                }
            }
        }
    }
}


@Composable
fun Article(
    @StringRes title: Int,

    @StringRes content1: Int,

    @StringRes content2: Int,

    modifier: Modifier = Modifier
) {


    Column(modifier, verticalArrangement = Arrangement.Center) {

        val image = painterResource(R.drawable.bg_compose_background)
        Image(
            painter = image,
            contentDescription = "image header",
            modifier,
            contentScale = ContentScale.Fit
        )

        Text(text = stringResource(title), modifier.padding(16.dp), fontSize = 24.sp)
        Text(
            stringResource(content1),
            modifier.padding(16.dp),
            textAlign = TextAlign.Justify
        )
        Text(
            stringResource(content2),
            modifier.padding(16.dp),
            textAlign = TextAlign.Justify
        )


    }

}

@Composable
@Preview
fun GreetingImagePrev(modifier: Modifier = Modifier) {
    Article(R.string.title, R.string.content_part1, R.string.content_part2)
}









