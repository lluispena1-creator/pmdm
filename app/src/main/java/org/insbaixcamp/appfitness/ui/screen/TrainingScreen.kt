package org.insbaixcamp.appfitness.ui.screen



import android.annotation.SuppressLint
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import coil3.compose.AsyncImage
import org.insbaixcamp.appfitness.FitnessApp
import org.insbaixcamp.appfitness.ui.component.ExerciseItem
import org.insbaixcamp.appfitness.ui.theme.AppFitnessTheme
import org.insbaixcamp.appfitness.ui.vm.TrainingViewModel


@Composable
fun TrainingScreen(
    viewModel: TrainingViewModel = viewModel()
) {
    val exercises = viewModel.exercises
    val isLoading = viewModel.isLoading
    val error = viewModel.error
    var cercar by remember { mutableStateOf("") }

    Column(Modifier.fillMaxWidth()) {

        OutlinedTextField(
            value = cercar,
            onValueChange = { cercar = it
                            viewModel.findExercises(query = cercar)},
            label = { Text("Cercar") },
            modifier = Modifier.fillMaxWidth().padding(top = 16.dp, bottom = 8.dp , start = 16.dp, end = 16.dp)
            )

        LazyColumn(
            verticalArrangement = Arrangement.spacedBy(12.dp),
            contentPadding = PaddingValues(bottom = 16.dp)
        ) {

            items(
                items = exercises,
                key = { it.exerciseId }
            ) { exercise -> ExerciseItem(exercise)
            }
        }

    }
}

@SuppressLint("ViewModelConstructorInComposable")
@Preview (showBackground = true)
@Composable
fun TrainingScreenPreview(){
    AppFitnessTheme {
        TrainingScreen(TrainingViewModel())
    }
}