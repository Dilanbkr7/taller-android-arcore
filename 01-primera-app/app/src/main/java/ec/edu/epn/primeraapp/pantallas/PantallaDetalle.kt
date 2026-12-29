package ec.edu.epn.primeraapp.pantallas

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import ec.edu.epn.primeraapp.R
import ec.edu.epn.primeraapp.ui.theme.PrimeraAppTheme

@Composable
fun PantallaDetalle(
    saludo: String,
    onVolver: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            text = stringResource(R.string.titulo_detalle),
            style = MaterialTheme.typography.headlineSmall
        )

        // Muestra el saludo creado en la primera pantalla.
        Text(
            text = saludo.ifEmpty { stringResource(R.string.sin_saludo) },
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.primary
        )

        Card(modifier = Modifier.fillMaxWidth()) {
            Text(
                text = stringResource(R.string.texto_detalle),
                style = MaterialTheme.typography.bodyLarge,
                modifier = Modifier.padding(16.dp)
            )
        }

        Button(
            onClick = onVolver,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(stringResource(R.string.boton_volver))
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun PantallaDetallePreview() {
    PrimeraAppTheme(dynamicColor = false) {
        PantallaDetalle(saludo = "¡Hola, Ana!", onVolver = {})
    }
}
