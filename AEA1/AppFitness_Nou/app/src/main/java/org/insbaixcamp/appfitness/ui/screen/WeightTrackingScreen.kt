package org.insbaixcamp.appfitness.ui.screen


import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.text.isDigitsOnly
import org.insbaixcamp.appfitness.data.WeightTracking
import org.insbaixcamp.appfitness.ui.component.WeightTrackingItem
import org.insbaixcamp.appfitness.ui.theme.AppFitnessTheme
import org.insbaixcamp.appfitness.utils.CalculadoraIMC


@Composable
fun WeightTrackingScreen(pes: Double, pesObjectiu: Double, alçada: Int) {
    val TAG = "WeightTrackingScreen"
    var listPes = remember { mutableStateListOf<WeightTracking>() }

    var pesNou: Double by remember { mutableStateOf(pes) }
    var _pes: Double by remember { mutableStateOf(pes) }
    var _pesTemporal: Double by remember { mutableStateOf(pes) }

    Column() {
        Row(Modifier.padding(all = 4.dp)) {
            Card(Modifier.padding(all = 4.dp)) {
                Column(modifier = Modifier
                    .weight(1f)
                    .padding(4.dp).align(Alignment.CenterHorizontally)) {
                    Text("Pes actual")
                    Text("$_pes kg", fontSize = 20.sp, fontWeight = FontWeight.Bold)
                }
            }
            Card(Modifier.padding(all = 4.dp)){
                Column(modifier = Modifier.weight(1f).padding(4.dp)) {
                    Text("Pes objectiu")
                    Text("$pesObjectiu kg")
                }
            }
            Card(Modifier.padding(all = 4.dp)) {
                Column(modifier = Modifier.weight(1f).padding(4.dp)) {
                    Text("IMC")
                    var imc = CalculadoraIMC.calcularImc(_pes, alçada)
                    Text("$imc")
                }
            }
        }
        Text(
            text = "Registrar un nou pes")
            Modifier.padding(top = 16.dp, bottom = 16.dp
            )

        OutlinedTextField(
            label = { Text(text= "Nou pes (kg)") },
            onValueChange = {
                if ( it.isDigitsOnly()) {
                    _pesTemporal = it.toDouble()
                }else{
                    _pesTemporal = 0.0}
            },
            value = _pesTemporal.toString(),
            modifier = Modifier.padding(all = 8.dp).fillMaxWidth()
        )

        Button(onClick = {
            var data = System.currentTimeMillis()
            _pes = _pesTemporal
            listPes.add(WeightTracking(pesNou, data))
        },
            modifier = Modifier
                .fillMaxWidth()
                .padding(all = 8.dp)
        ) {
            Text(text = "Guardar Pes")
        }

        Text(
            text = "Evolució de pes")
            Modifier.padding(top = 16.dp, bottom = 16.dp
        )
        Card(Modifier.padding(all = 4.dp)) {
            Box(modifier = Modifier.fillMaxWidth().height(150.dp))
        }
        Text(
            text = "Ultims registres",
            Modifier.padding(top = 16.dp)
        )
        LazyColumn(Modifier.fillMaxWidth().fillMaxHeight()){
            items(items = listPes,
                key = { weightTracking -> weightTracking.data }) {
                    weightTracking -> WeightTrackingItem(weightTracking)
            }
        }

    }
}

@Preview(showBackground = true)
@Composable
fun WeightTrackingScreenPreview() {
    AppFitnessTheme{
        WeightTrackingScreen(pes = 75.0, pesObjectiu = 70.0, alçada = 175)
    }
}
