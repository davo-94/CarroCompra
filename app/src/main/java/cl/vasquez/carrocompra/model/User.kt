package cl.vasquez.carrocompra.model

/**
 * Data class que representa el modelo de usuario
 * @param email email del usuario
 * @param password contraseña del usuario
 */
class User(
    val email: String = "",
    val password: String = ""
)

/**
 * Sealed class que representa los posibles resutados de la operación de login
 * Sealed class es como un enum avanzado que permite diferentes tipos con datos asociados
 * vamos a crear 4 sub clases y estas heredarán de LoginResult() con : LoginResult
 * deliitando solo estas 4 sublases puedan ser de tipo LoginResult()
 * esto lo hacemos para que el compilador evite que se creen estados inesperados
 */
sealed class LoginResult {
    //SUccess y Error contienen datos, por ende serán dataclass
    //Login exitoso con datos del usuario
    data class Success(val user: User) : LoginResult()

    //Login fallido con mensaje de error
    data class Error(val message: String) : LoginResult()

    //Aquí no guardamos datos, por ende crearemos objects
    object Loading  : LoginResult()

    //Estado inicial, con o sin acción
    object Idle : LoginResult()
}

