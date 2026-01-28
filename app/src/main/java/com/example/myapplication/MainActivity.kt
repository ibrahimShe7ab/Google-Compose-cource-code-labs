package com.example.myapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ExpandLess
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.myapplication.data.Datasource
import com.example.myapplication.model.SuperHero
import com.example.myapplication.ui.theme.SuperheroesTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)


        setContent {
            SuperheroesTheme() {
                Scaffold(modifier = Modifier, topBar = { TopBar() }) {


                    SupperHeroesApp(Modifier.padding(it))

                }
            }
        }
    }


}
@Composable
fun SupperHeroesApp(modifier: Modifier = Modifier) {

    val itemsList = Datasource.loadTopics
//    Scaffold(topBar = {}, modifier = modifier.padding(8.dp)) {}

    LazyColumn(modifier) {
        items(itemsList) {
            SuperHeroCardView(modifier, it)
        }

        }


}

@Composable
fun SuperHeroCardView(
    modifier: Modifier = Modifier, superHero: SuperHero
) {
    var expended by remember { mutableStateOf(false) }

    Card(
        modifier = modifier
            .padding(16.dp)
            .height(72.dp),
        shape = MaterialTheme.shapes.medium,
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = 16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {

            // النصوص
            Column(
                modifier = Modifier
                    .weight(1f)
                    .padding(end = 16.dp)
            ) {
                Text(
                    text = stringResource(superHero.textId),
                    style = MaterialTheme.typography.displaySmall
                )

                Text(
                    text = stringResource(superHero.subTextId),
                    style = MaterialTheme.typography.bodyLarge
                )
            }
            Icon(
                imageVector = if (expended) Icons.Filled.ExpandLess else Icons.Filled.ExpandMore,
                contentDescription = "",
                Modifier.clickable {
                    expended = !expended
                }

            )
            AnimatedVisibility(expended) {

                Text(text="more information about  ${stringResource(superHero.textId)}")
            }

             Box(
                modifier = Modifier
                    .size(72.dp)
                    .padding(4.dp)
            ) {
                Image(
                    painter = painterResource(superHero.imgId),
                    contentDescription = stringResource(superHero.subTextId),
                    modifier = Modifier
                        .clip(MaterialTheme.shapes.small)
                        .fillMaxSize()
                )

            }
        }
    }
}


@Composable
fun TopBar(modifier: Modifier = Modifier) {
    Text(
        stringResource(R.string.app_name),
        modifier.fillMaxWidth(),
        textAlign = TextAlign.Center,
        fontSize = 21.sp
    )
}


@Preview(showBackground = true)
@Composable
private fun re() {
    SupperHeroesApp(Modifier)

}













