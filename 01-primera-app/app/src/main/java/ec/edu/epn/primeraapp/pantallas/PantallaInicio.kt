package ec.edu.epn.primeraapp.pantallas

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import ec.edu.epn.primeraapp.R
import ec.edu.epn.primeraapp.ui.theme.PrimeraAppTheme

@Composable
fun PantallaInicio(
    saludo: String,
    onSaludar: (String) -> Unit,
    onIrADetalle: () -> Unit
) {
    // Lo que el usuario escribe. rememberSaveable lo conserva al girar el teléfono.
    var nombre by rememberSaveable { mutableStateOf("") }
    var mostrarError by rememberSaveable { mutableStateOf(false) }
    val focusManager = LocalFocusManager.current

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Image(
            painter = painterResource(R.drawable.imagen_estudiante),
            contentDescription = stringResource(R.string.descripcion_imagen),
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .size(160.dp)
                .clip(CircleShape)
        )
        Text(
            text = stringResource(R.string.nombre_estudiante),
            style = MaterialTheme.typography.headlineSmall,
            textAlign = TextAlign.Center
        )
        Text(
            text = stringResource(R.string.materia),
            style = MaterialTheme.typography.bodyMedium,
            textAlign = TextAlign.Center
        )

        OutlinedTextField(
            value = nombre,
            onValueChange = {
                nombre = it
                mostrarError = false
            },
            label = { Text(stringResource(R.string.etiqueta_nombre)) },
            singleLine = true,
            isError = mostrarError,
            supportingText = {
                if (mostrarError) Text(stringResource(R.string.error_nombre))
            },
            modifier = Modifier.fillMaxWidth()
        )

        Button(
            onClick = {
                if (nombre.isBlank()) {
                    mostrarError = true
                } else {
                    onSaludar(nombre.trim())
                    focusManager.clearFocus() // Oculta el teclado.
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(stringResource(R.string.boton_saludar))
        }

        // La acción visible del botón: el saludo aparece aquí.
        if (saludo.isNotEmpty()) {
            Text(
                text = saludo,
                style = MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.primary,
                textAlign = TextAlign.Center
            )
        }

        OutlinedButton(
            onClick = onIrADetalle,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(stringResource(R.string.boton_detalle))
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun PantallaInicioPreview() {
    PrimeraAppTheme(dynamicColor = false) {
        PantallaInicio(saludo = "¡Hola, Ana!", onSaludar = {}, onIrADetalle = {})
    }
}
