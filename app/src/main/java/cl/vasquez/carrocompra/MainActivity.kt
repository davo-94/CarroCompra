package cl.vasquez.carrocompra

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.viewmodel.compose.viewModel
import cl.vasquez.carrocompra.ui.theme.CarroCompraTheme
import cl.vasquez.carrocompra.view.LoginScreen
import cl.vasquez.carrocompra.viewmodel.LoginViewModel

/**
 * Activity principal de la app
 * Punto de entrada de la app
 *
 * ComponentActivity es la clase base para activities que usan jetpack
 */
class MainActivity : ComponentActivity() {
    //onCreate se ejecuta cuando se crea la Activity
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CarroCompraTheme {
                MainScreen() //Pantalla principal
            }
        }
    }
}

/**
 * Pantalla principal que contiene el Scaffold y LoginScreen
 *
 * Scaffold proporciona la estructura básica de Material3
 */
@Composable
fun MainScreen(
    //viewModel crea o recupera el viewModel
    //sobrevive a cambios de rotación
    viewModel: LoginViewModel = viewModel()
) {
    //LocalContext.current obtiene el Context actual
    //Necesario para Toast, navegación, acceso a recursos
    val context = LocalContext.current

    //Scaffold: estructura base de Material3. maneja el padding para barras del sistema auto
    Scaffold(
        modifier = Modifier.fillMaxSize() //Ocupa toda la pantalla
    ) { innerPadding ->
        //innerPadding: padding calculado por Scaffold
        //evita que el cont quede detrás de las barras del sistema

        LoginScreen(
            viewModel = viewModel,
            modifier = Modifier.padding(innerPadding),
            onLoginSuccess = {
                //Callback que se ejecuta cuando el login es exitoso
                //Aquí se podría navegar a otra pantalla con NavController
                //Toast: mensaje temporal que aparece en la pantalla
                Toast.makeText(
                    context,                                            //context de la app
                    "¡Login exitoso! Bienvenido",                 //Mensaje a mostrar
                    Toast.LENGTH_LONG                          //Duración (Long = 3.5 seg)
                ).show()                                                 //Muestra el toast
            }
        )
    }
}

@Preview(showBackground = true)
@Composable
fun MainScreenPreview() {
    CarroCompraTheme {
        MainScreen()
    }
}