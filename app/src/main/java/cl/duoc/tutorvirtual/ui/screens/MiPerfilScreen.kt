package cl.duoc.tutorvirtual.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Error
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import cl.duoc.tutorvirtual.viewmodel.TutorViewModel

@Composable
fun MiPerfilScreen(viewModel: TutorViewModel) {
    val context = LocalContext.current
    val nombre = viewModel.nombreEstudiante.value
    val error = viewModel.errorNombre.value
    val perfilGuardado = viewModel.perfilGuardado.value

    // Carga el nombre guardado al entrar a la pantalla
    LaunchedEffect(Unit) {
        viewModel.cargarPerfil(context)
    }

    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text("Mi Perfil", style = MaterialTheme.typography.headlineSmall)
        Text("Actualiza tus datos para personalizar el Tutor Virtual.")

        OutlinedTextField(
            value = nombre,
            onValueChange = { viewModel.onNombreChanged(it) },
            label = { Text("Nombre completo") },
            leadingIcon = { Icon(Icons.Default.Person, contentDescription = "Icono perfil") },
            isError = error,
            trailingIcon = {
                if (error) {
                    Icon(
                        Icons.Default.Error,
                        contentDescription = "Error",
                        tint = MaterialTheme.colorScheme.error
                    )
                }
            },
            supportingText = {
                if (error) {
                    Text("El nombre es obligatorio", color = MaterialTheme.colorScheme.error)
                }
            },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )

        Button(
            onClick = { viewModel.guardarPerfil(context) },
            modifier = Modifier.fillMaxWidth(),
            enabled = !error && nombre.isNotBlank()
        ) {
            Text("Guardar perfil")
        }

        if (perfilGuardado) {
            Card(
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer
                ),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier.padding(12.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Icon(
                        Icons.Default.CheckCircle,
                        contentDescription = "Guardado",
                        tint = MaterialTheme.colorScheme.primary
                    )
                    Text(
                        text = "Perfil guardado: $nombre",
                        color = MaterialTheme.colorScheme.onPrimaryContainer
                    )
                }
            }
        }
    }
}