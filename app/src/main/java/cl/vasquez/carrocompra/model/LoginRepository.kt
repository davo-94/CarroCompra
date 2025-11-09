package cl.vasquez.carrocompra.model

import kotlinx.coroutines.delay

/**
 * Repositorio que maneja la lógica de negocio del login
 *
 * En una app real, este repositorio haría llamadas a una API rest
 * Para este ejemplo, usamos datos locales y simulamos un delay de red
 * Al igual que en la prueba 1
 */

class LoginRepository {

    /**
     * Vamos a crear una lista de usuarios válidos para testing
     * En una app realm, esto se debe hacer desde una bdd o api, pero esto es una prueba listOf
     * Usaremos listOf (vararg elements: T) para pasar cantidades variables de argumentos
     */
    private val validUsers = listOf(
        User(email = "admin@carrocompra.com", password = "123456"),
        User(email = "usuario@test.com", password = "password"),
        User(email = "demo@demo.com", password = "demo123")
    )

    /**
     * Intenta hacer login con las credenciales proporcioadas
     * Esta función es 'suspend' porque realiza una operación asíncrona
     * Simula una llamada a API con un delay de 1.5 segundos
     * Además, devuelve loginReturn
     * @param email Email del usuario
     * @param password Contraseña del usuario
     * @return LoginResult con el resultado de la operación
     */

    suspend fun login(email: String, password: String): LoginResult {
        return try {
            //simulamos delay de red, como si fuera una llamada http request
            delay(1500)

            //buscamos el usuario en l alista de usuarios válidos
            //para eso vamos a recorrer esta lista e it es la forma en la que recorremos
            val user = validUsers.find {
                //comparamos el email e ignoreCase indica que no importa mayúsculas/minúsculas
                it.email.equals(email, ignoreCase = true) &&
                        //y además && comparamos la contraseña exacta
                it.password == password
            }

            //rertornamos el resultado según si encontramos al usuario
            if (user != null) {
                LoginResult.Success(user)
            } else {
                LoginResult.Error("Email o contraseña incorrectos")
            }
        } catch (e: Exception) {
            //En caso de error, retornamos un LoginResult.Error
            LoginResult.Error("Error al iniciar sesión: ${e.message}")
        }
    }
}