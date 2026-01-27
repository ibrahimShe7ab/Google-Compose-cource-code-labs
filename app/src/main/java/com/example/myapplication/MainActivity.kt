package com.example.myapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.Card
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.myapplication.data.Datasource
import com.example.myapplication.model.Topic
import com.example.myapplication.ui.theme.MyApplicationTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)


        setContent {
            MyApplicationTheme {
                Surface(modifier = Modifier.fillMaxSize()) {

                    CoursesApp(Modifier)

                }
            }
        }
    }


}
@Composable
fun CoursesApp(modifier: Modifier= Modifier) {
    val items = Datasource.loadTopics
    LazyVerticalGrid(columns = GridCells.Fixed(2)) {

        items(items) {

            TopicCardView(modifier, it)
        }
    }

}

@Composable
fun TopicCardView(modifier: Modifier = Modifier, topic: Topic) {
    Card(
        modifier = modifier
            .fillMaxSize()  .padding( 1.dp)
    ) {
        Row(modifier = Modifier.padding(16.dp)) {

            Image(
                painter = painterResource(topic.imgId),
                contentDescription = "",
                modifier = Modifier
                    .height(68.dp)
                    .width(68.dp)
                    .padding(end = 16.dp)
            )

            Column(
                verticalArrangement = Arrangement.Center
            ) {
                Text(
                    text = stringResource(topic.textId),
                    fontSize = 16.sp
                )
                Text(
                    text = "${topic.count} courses",
                    fontSize = 14.sp
                )
            }
        }
    }
}









