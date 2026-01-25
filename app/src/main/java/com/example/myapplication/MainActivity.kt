package com.example.myapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.myapplication.ui.theme.MyApplicationTheme
import java.text.NumberFormat

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {

            MyApplicationTheme {

                Surface(
                    modifier = Modifier,
                ) {
                    TipTimeApp()

                }
            }

        }
    }
}

@Composable
fun TipTimeApp(modifier: Modifier = Modifier) {


    TipCalculator(modifier)

}

@Composable
fun TipCalculator(modifier: Modifier) {

    var inputMount by remember { mutableStateOf( "") }
    val amount = inputMount.toDoubleOrNull() ?: 0.0
    val tip = calculateTip(amount)

    Column(
        modifier
            .statusBarsPadding()
            .safeDrawingPadding()
            .padding(horizontal = 40.dp)
            .verticalScroll(
                rememberScrollState()
            ),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally

    ) {

        Text(
            stringResource(R.string.calculate_tip),
            modifier
                .padding(bottom = 16.dp, top = 40.dp)
                .align(Alignment.Start)

        )
        EditTextField(inputMount, { inputMount = it }, modifier)
        Text(
            stringResource(R.string.tip_amount, tip),


            style = MaterialTheme.typography.displaySmall
        )
    }
}

@Composable
fun EditTextField(value: String, onValueCheck: (String) -> Unit, modifier: Modifier) {

    TextField(
        value = value,
        onValueChange = onValueCheck,
        singleLine = true,
        label = { Text(text = stringResource(R.string.bill_amount)) },
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
        modifier = modifier
    )

}


@Preview(showBackground = true)
@Composable
fun TipCalculatorPreview() {
    TipCalculator(
        modifier = Modifier
    )
}

private fun calculateTip(count: Double, tipPercentage: Double = .15): String {

    val tip = tipPercentage * count
    return NumberFormat.getCurrencyInstance().format(tip)


}
