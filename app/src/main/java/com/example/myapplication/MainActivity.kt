package com.example.myapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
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
                    TaskManager(modifier = Modifier)
                }
            }
        }
    }
}


@Composable
fun TaskManager(
    modifier: Modifier = Modifier

) {
    Column(modifier.fillMaxSize(), verticalArrangement = Arrangement.Center) {

        val img = painterResource(R.drawable.ic_task_completed)
        Image(painter = img, null, modifier.align(Alignment.CenterHorizontally))
        Text(
            stringResource(R.string.tasks_completed),
            modifier
                .align(Alignment.CenterHorizontally)
                .padding(top = 24.dp, bottom = 8.dp),
            fontWeight = FontWeight.Bold
        )
        Text(
            stringResource(R.string.nice_work),
            modifier.align(Alignment.CenterHorizontally),
            fontSize = 16.sp
        )
    }

}


@Composable
@Preview
fun GreetingImagePrev(modifier: Modifier = Modifier) {
    TaskManager()
}









