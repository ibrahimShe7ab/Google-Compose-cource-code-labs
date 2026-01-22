package com.example.myapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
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
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    GreetingImage(
                        massage = stringResource(R.string.happy_birthday),
                        from = stringResource(R.string.from),
                        modifier = Modifier
                    )
                }
            }
        }
    }
}


@Composable
fun GreetingImage(massage: String, from: String, modifier: Modifier = Modifier) {

    val image = painterResource(R.drawable.androidparty)

    Box(modifier.fillMaxSize()) {
        Image(
            painter = image,
            null,
            modifier.alpha(.9F),
            contentScale = ContentScale.Crop,


        )


        Column(verticalArrangement = Arrangement.Center, modifier = modifier.fillMaxSize()) {
            Text(massage, fontSize = 50.sp, lineHeight = 100.sp, textAlign = TextAlign.Center)
            Text(text = from, modifier
                .align(Alignment.CenterHorizontally)
                .padding(5.dp), fontSize = 21.sp)


        }


    }
}


//@Composable
//@Preview
//fun GreetingImagePrev(modifier: Modifier = Modifier) {
//    GreetingImage("h b d", "dad")
//}









