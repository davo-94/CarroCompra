package cl.vasquez.carrocompra.view

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.runtime.collectAsState
import cl.vasquez.carrocompra.model.LoginResult
import cl.vasquez.carrocompra.viewmodel.LoginViewModel

/**
 * Pantalla principal de Login con Jetpack Compose y Material3
 *
 * @param viewModel ViewModel que maneja el estado y la lógica de presentación
 * @param modifier Modificar para personalizar el layout(tamaño, padding, etc.)
 * @param onLoginSuccess Callback (función) que se ejecuta cuando el login es exitoso
 *
 * ¿Qué es @Composable?
 * - Marca funciones que pueden generar UI (elementos visuales)
 * - Solo pueden ser llamadas desde otras funciones @Composable
 * - Se 'recomponen' (vuelven a ejecutarse) cuando dambia el estado que observan
 */

/*@Composable
fun LoginScreen(
    viewModel: LoginViewModel,      //ViewModel que contiene el estado y la lógica
    modifier: Modifier = Modifier,  //Moficiador con valor defecto (vacío)
    onLoginSuccess : () -> Unit = {} //lambda opcional con implementación vacía x defecto
) {
    //Observamos el estado del ViewModel usando collectAsState()
    // -> Convierte StateFlow en State de Compose
    // -> Cada vez que el ViewModel actualiza uiState, esta función se recompone
    // - "by" es una delegación: accedemos directamente a uiState sin .value
    val uiState by viewModel.uiState.collectAsState()

    //rememberScrollState() recuerda la posición del scroll entre recomposiciones
    //Sin "remember", la posición se reseatearía cada vez que se recompone
    val scrollState = rememberScrollState()

    //LaunchedEffect ejecuta código con efectos secundarios (side effects)
    //Side effect:
    // -> Operación que afecta algo fuera de la función
    // -> No debe ejecutarse en el cuerpo de @Composable
    LaunchedEffect(uiState.loginResult) {
        //Este bloque se ejecuta cada vez que loginResult cambia
        when (uiState.loginResult) {
            is LoginResult.Success -> {
                //Login exitoso: ejecutamos el callback
                onLoginSuccess() // Aquí MainActivity mostrará un toast
            }
            else -> {
                //Para otros estados (Loading, Error, Idle) no hacemos nada
            }
        }
    }

    //UI principal: Column organiza elementos verticalmente (uno debajo del otro)
    Column(
        //Modifier: permite encadenar modificaciones visuales y de comportamiento
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp)
            .verticalScroll(scrollState),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        //Componente : Logo y título de la app
        //Encabezado con logo y subtítulos
        //Función PRIVADA: solo se usa dentro de este archivo
        //Componente STATELESS: no tiene estado propio, solo muestra UI estática

        */
@Composable
fun LoginScreen(
    viewModel: LoginViewModel,          // ViewModel que contiene el estado y la lógica
    modifier: Modifier = Modifier,      // Modificador con valor por defecto (vacío)
    onLoginSuccess: () -> Unit = {}     // Lambda opcional con implementación vacía por defecto
) {
    // Observamos el estado del ViewModel usando collectAsState()
    // ¿Qué hace collectAsState()?
    // - Convierte StateFlow en State de Compose
    // - Cada vez que el ViewModel actualiza uiState, esta función se recompone
    // - "by" es una delegación: accedemos directamente a uiState sin .value
    val uiState by viewModel.uiState.collectAsState()

    // rememberScrollState() recuerda la posición del scroll entre recomposiciones
    // Sin "remember", la posición se resetearía cada vez que se recompone
    val scrollState = rememberScrollState()

    // LaunchedEffect ejecuta código con efectos secundarios (side effects)
    // Se ejecuta cuando cambia la clave especificada (uiState.loginResult)
    //
    // ¿Qué es un side effect?
    // - Una operación que afecta algo fuera de la función (navegar, mostrar Toast, etc.)
    // - No debe ejecutarse en el cuerpo principal de @Composable
    LaunchedEffect(uiState.loginResult) {
        // Este bloque se ejecuta cada vez que loginResult cambia
        when (uiState.loginResult) {
            is LoginResult.Success -> {
                // Login exitoso: ejecutamos el callback
                onLoginSuccess()  // Aquí MainActivity mostrará un Toast
            }
            else -> {
                // Para otros estados (Loading, Error, Idle) no hacemos nada
            }
        }
    }

    // UI principal: Column organiza elementos verticalmente (uno debajo del otro)
    Column(
        // Modifier: permite encadenar modificaciones visuales y de comportamiento
        modifier = modifier                      // Aplicamos el modifier recibido por parámetro
            .fillMaxSize()                       // Ocupa todo el tamaño disponible (ancho y alto)
            .padding(24.dp)                      // Padding interno de 24dp en todos los lados
            .verticalScroll(scrollState),        // Permite hacer scroll vertical
        horizontalAlignment = Alignment.CenterHorizontally, // Centra horizontalmente los hijos
        verticalArrangement = Arrangement.Center             // Centra verticalmente los hijos
    ) {

        // Componente: Logo y título de la app
        LoginHeader()

        // Spacer crea espacio vacío entre componentes
        Spacer(modifier = Modifier.height(40.dp))

        // Componente: Formulario con campos de email y password
        // Este componente es STATELESS: no tiene estado propio, recibe todo por parámetros
        LoginForm(
            // Pasamos datos del estado
            email = uiState.email,
            password = uiState.password,
            emailError = uiState.emailError,
            passwordError = uiState.passwordError,
            passwordVisible = uiState.passwordVisible,
            isLoading = uiState.isLoading,
            // Pasamos callbacks (funciones) del ViewModel usando referencias (::)
            // viewModel::onEmailChange es lo mismo que { email -> viewModel.onEmailChange(email) }
            onEmailChange = viewModel::onEmailChange,
            onPasswordChange = viewModel::onPasswordChange,
            onPasswordVisibilityToggle = viewModel::togglePasswordVisibility,
            onLoginClick = viewModel::onLoginClick
        )

        Spacer(modifier = Modifier.height(16.dp))

        // AnimatedVisibility muestra/oculta contenido con animación
        // visible: controla si el contenido es visible o no
        // enter: animación al aparecer (fadeIn = desvanecerse entrando)
        // exit: animación al desaparecer (fadeOut = desvanecerse saliendo)
        AnimatedVisibility(
            visible = uiState.loginResult is LoginResult.Error, // Visible solo si hay error
            enter = fadeIn(),    // Animación suave al aparecer
            exit = fadeOut()     // Animación suave al desaparecer
        ) {
            // Mensaje de error que aparece solo cuando hay error
            ErrorMessage(
                // as? LoginResult.Error intenta convertir (cast seguro)
                // Si no es Error, devuelve null, por eso usamos ?: "" como fallback
                message = (uiState.loginResult as? LoginResult.Error)?.message ?: "",
                onDismmis = viewModel::resetLoginResult // Callback para cerrar el mensaje
            )
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Información de usuarios de prueba para facilitar el testing
        TestUsersInfo()
    }
}
    @Composable
    private fun LoginHeader() {
        //Icon: componente de Compose para mostrar iconos de Material design
        Icon(
            imageVector = Icons.Default.ShoppingCart,       //Icono vectorial de Material Icons
            contentDescription = "Logo",                    //Para accesibilidad (lectores de pantalla)
            modifier = Modifier.size(80.dp),          //Tamaño del ícono: 80dp x 80dp
            tint = MaterialTheme.colorScheme.primary        //Color del tema (cambia según claro / oscuro)
        )
        Spacer(modifier = Modifier.height(16.dp))
        //Text
        Text(
            text = "CarroCompra",
            style = MaterialTheme.typography.headlineLarge.copy(
                // MaterialTheme.typography: estilos de texto predefinidos de Material3
                // headlineLarge: estilo para títulos grandes
                // .copy() permite modificar el estilo base
                fontWeight = FontWeight.Bold // Hacemos el texto en negrita
            ),
            color = MaterialTheme.colorScheme.primary   //Color del tema principal
        )
            Spacer(modifier = Modifier.height(8.dp))

        //Subtítulo: texto más pequeño
        Text(
            text = "Bienvenido de nuevo",
            style = MaterialTheme.typography.bodyLarge, //bodyLarge: texto de cuerpo grande
            color = MaterialTheme.colorScheme.onSurfaceVariant //color para texto secundario
            )
        }

        //Spacer crea espacio vacío entre componentes
//Spacer(modifier = Modifier.height(40.dp))

        /**
         * Componente: Formulario con campos de email y password
         * Este componente es STATELESS: No tiene estado proopio, recibe todo por parámetros
         * * ¿Por qué stateless?
         *  * - Facilita la reutilización
         *  * - Fácil de testear (solo pasas parámetros y verificas el resultado)
         *  * - El estado vive en el ViewModel (single source of truth)
         *  */

        @Composable
        private fun LoginForm(
            //Pasamos datos del estado
            email: String,
            password: String,
            emailError: String?,    //null = sin error; String= mensaje de error
            passwordError: String?,
            passwordVisible: Boolean,
            isLoading: Boolean,
            //Callbacks (funciones que se ejecutan cuando el usuario interactúa)
            onEmailChange: (String) -> Unit,
            onPasswordChange: (String) -> Unit,
            onPasswordVisibilityToggle: () -> Unit,
            onLoginClick: () -> Unit
        ) {
            //Card: Componente de material3 para tarjetas con elevación
            Card(
                modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp),
                elevation = CardDefaults.cardElevation(defaultElevation = 4.dp), //sombra de 4 dp
                shape = RoundedCornerShape(16.dp) //esquinas redondeadas con radio de 16dp
            ) {
                //Column dentro del card para organizar los campos verticalmente
                Column(
                    modifier = Modifier.fillMaxWidth().padding(24.dp)
                ) {
                    //Campo de email con OutlinedTextField
                    //OutlinedTextField es un componente de material3 para entradacon texto con borde
                    OutlinedTextField(
                        value = email,                          //valor actual del campo
                        onValueChange = onEmailChange,          //Se ejecuta cada vez que el usuario escribe
                        //onEmailChange recibe el nuevo texto completo
                        label = { Text("Email") },        //Etiqueta flotante que sube al escribir
                        placeholder = { Text("ejemplo@correo.com") }, //Texto de ayuda (gris claro)
                        leadingIcon = {                         //Icono al inicio del campo (izquierda)
                            Icon(
                                imageVector = Icons.Default.Email, //Icono de sobre de material icons
                                contentDescription = "Email"        //Para accesibilidad
                            )
                        },
                        modifier = Modifier.fillMaxWidth(),         //Campo ocupa todo el ancho
                        isError = emailError != null,               //true = borde rojo, false = borde normal
                        supportingText = {                          //Texto debajo del campo
                            if (emailError != null) {
                                Text(
                                    text = emailError,              //Muestra el mensaje de error
                                    color = MaterialTheme.colorScheme.error // Color rojo del tema
                                )
                            }
                            //Si emailError es null, no muestra nada
                        },
                        keyboardOptions = KeyboardOptions(
                            keyboardType = KeyboardType.Email, //Teclado optimizado para email
                            imeAction = ImeAction.Next         //Botón siguiente en el teclado
                        ),
                        singleLine = true,                      //Solo una línea (no permite enter)
                        enabled = !isLoading                    //Si está loading, el campo se deshabilita
                    )
                    Spacer(modifier = Modifier.height(16.dp))

                    //Campo de contraseña (similar al email, pero con características especiales)
                    OutlinedTextField(
                        value = password,
                        onValueChange = onPasswordChange,
                        label = { Text("Contraseña") },
                        placeholder = { Text("Mínimo 6 caracteres") },
                        leadingIcon = {
                            Icon(
                                imageVector = Icons.Default.Lock, //icono de candado
                                contentDescription = "Contraseña"
                            )
                        },
                        trailingIcon = {        //Ícono al final (ojo para mostrar/ocultar)
                            //IconButton: botón clickeable que contiene un icono
                            IconButton(onClick = onPasswordVisibilityToggle) {
                                Icon(
                                    //Cambia el ícono según passwordVisible
                                    imageVector = if (passwordVisible)
                                        Icons.Default.Visibility //ojo abierto
                                    else
                                        Icons.Default.VisibilityOff, //ojo tachado
                                    contentDescription = if (passwordVisible)
                                        "Ocultar contraseña"
                                    else
                                        "Mostrar contraseña"

                                )
                            }
                        },
                        //visualTransformation controla cómo se muestra el texto
                        visualTransformation = if (passwordVisible)
                            VisualTransformation.None
                        else
                            PasswordVisualTransformation(),
                        modifier = Modifier.fillMaxWidth(),
                        isError = passwordError != null,
                        supportingText = {
                            if (passwordError != null) {
                                Text(
                                    text = passwordError,
                                    color = MaterialTheme.colorScheme.error
                                )
                            }
                        },
                        keyboardOptions = KeyboardOptions(
                            keyboardType = KeyboardType.Password,
                            imeAction = ImeAction.Done
                        ),
                        singleLine = true,
                        enabled = !isLoading
                    )

                    Spacer(modifier = Modifier.height(24.dp))

                    //Botón de Login con estado de Loading
                    Button(
                        onClick = onLoginClick,     //se ejecuta al hacer click
                        modifier = Modifier.fillMaxWidth().height(56.dp),
                        enabled = !isLoading, //Deshabilitado mientras carga,
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        //Contenido del botón cambia según el estado isLoading
                        if (isLoading) {
                            //Mientras esté cargando, muestra un spinner circular
                            CircularProgressIndicator(
                                modifier = Modifier.size(24.dp),
                                color = MaterialTheme.colorScheme.onPrimary
                            )
                            //onPrimary = color que contrasta con primary
                        } else {
                            //Cuando no esté cargando, muestra texto normal
                            Text(
                                text = "Iniciar sesión",
                                style = MaterialTheme.typography.bodyLarge.copy(
                                    fontWeight = FontWeight.Bold //Txt en negrita para resaltar
                                )
                            )
                        }
                    }
                }
            }
        }
@Composable
private fun ErrorMessage(
    message: String,            //Mensaje de error a mostrar
    onDismmis: () -> Unit       //Callback para cerrar el mensaje
) {
    //Card con color de error al tema Material3
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            //errorContainer: color de fondo para errores
            containerColor = MaterialTheme.colorScheme.errorContainer
        ),
        shape = RoundedCornerShape(12.dp)
    ){
        //Row: Organiza elementos horizontalmente
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = message,
                //onErrorContainer: color que contrasta con errorContainer
                color = MaterialTheme.colorScheme.onErrorContainer,
                modifier = Modifier.weight(1f)
            )
            TextButton(onClick = onDismmis) {
                Text("OK")
            }
        }
    }
}

/**
 * Card con información de usuarios de prueba
 * Este componente muestra los usuarios de prueba disponibles
 * Facilita el testing durante el desarrollo
 */

@Composable
private fun TestUsersInfo() {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            //secondaryContainer: color secundario del tema
            //.copy(alpha = 0.5f) hace el color semi-transparente
            containerColor =  MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.5f)
        ),
        shape = RoundedCornerShape(12.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            Text(
                text = "Usuarios de prueba: ",
                style = MaterialTheme.typography.titleSmall.copy(
                    fontWeight = FontWeight.Bold
                ),
                color = MaterialTheme.colorScheme.onSecondaryContainer
            )
            Spacer(modifier = Modifier.height(8.dp))

            //Lista de usuarios de prueba
            TestUserItem("admin@carrocompra.com", "123456")
            TestUserItem("usuario@test.com", "password")
            TestUserItem("demo@demo.com", "demo123")
        }
    }
}

/**
 * Item individual de usuario de prueba
 *
 * Componente reutilizable para mostrar credenciales de prueba
 * Formato: email / password
 */

@Composable
private fun TestUserItem (email: String, password: String) {
    Text(
        text = "$email & $password",        //Interpolación de strings con $
        style = MaterialTheme.typography.bodySmall,
        color = MaterialTheme.colorScheme.onSecondaryContainer,
        fontSize = 12.sp,
        modifier = Modifier.padding(vertical = 2.dp)
    )
}
