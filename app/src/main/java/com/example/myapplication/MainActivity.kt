package com.example.myapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.myapplication.data.Datasource
import com.example.myapplication.model.Affirmation
import com.example.myapplication.ui.theme.MyApplicationTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)


        setContent {
            MyApplicationTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    AffirmationsApp()



                }
            }
        }
    }


}

@Composable
fun AffirmationsApp(modifier: Modifier = Modifier) {
    AffirmationsLayout(modifier)
}

@Composable
fun AffirmationsLayout(modifier: Modifier) {
    val affirmationList: List<Affirmation> = Datasource().loadSources()
        LazyColumn(modifier)
        {

            items(affirmationList) { aa ->

                ViewCard(modifier, aa)
            }
        }
}

@Composable
fun ViewCard(modifier: Modifier, affirmation: Affirmation) {

    Card(modifier) {

        Column(modifier) {
            Image(painter = painterResource(affirmation.imgId),stringResource(affirmation.textId) )
            Text(text = stringResource(affirmation.textId), modifier.padding(12.dp))

        }

    }
}


@Preview(showBackground = true)
@Composable
fun PreviewArtSpace() {
    MyApplicationTheme {
        AffirmationsApp()
    }
}










