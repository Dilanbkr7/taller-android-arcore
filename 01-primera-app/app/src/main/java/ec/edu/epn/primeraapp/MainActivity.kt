package ec.edu.epn.primeraapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import ec.edu.epn.primeraapp.pantallas.PantallaDetalle
import ec.edu.epn.primeraapp.pantallas.PantallaInicio
import ec.edu.epn.primeraapp.ui.theme.PrimeraAppTheme

// Nombre de cada pantalla dentro de la navegación.
private const val RUTA_INICIO = "inicio"
private const val RUTA_DETALLE = "detalle"

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PrimeraAppTheme {
                AppNavegacion()
            }
        }
    }
}

@Composable
fun AppNavegacion() {
    val navController = rememberNavController()

    // Se guarda aquí porque lo usan las dos pantallas.
    var saludo by rememberSaveable { mutableStateOf("") }

    Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = RUTA_INICIO,
            modifier = Modifier.padding(innerPadding)
        ) {
            composable(RUTA_INICIO) {
                PantallaInicio(
                    saludo = saludo,
                    onSaludar = { nombre -> saludo = "¡Hola, $nombre!" },
                    onIrADetalle = {
                        navController.navigate(RUTA_DETALLE) { launchSingleTop = true }
                    }
                )
            }
            composable(RUTA_DETALLE) {
                PantallaDetalle(
                    saludo = saludo,
                    onVolver = { navController.popBackStack(RUTA_INICIO, inclusive = false) }
                )
            }
        }
    }
}
