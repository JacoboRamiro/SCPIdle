package com.example.scpidle.ui.navigation

import android.util.Log
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.res.stringResource
import androidx.navigation.NavBackStackEntry
import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import androidx.navigation.compose.navigation
import com.example.scpidle.R
import kotlinx.serialization.Serializable

// Otras opciones de navegación. La app solo usa RegistrarCambiosDePantalla

// Ruta de login para el ejemplo de popUpTo con inclusive
@Serializable
data object Login

// launchSingleTop: si ya estás en Vidas, no apila otra copia
fun irSinDuplicar(navController: NavController) {
    navController.navigate(Vidas) {
        launchSingleTop = true
    }
}

// popUpTo: quita del historial lo que haya encima de Skills antes de ir
fun irVolviendoAlInicio(navController: NavController) {
    navController.navigate(Formulario) {
        popUpTo<Skills>()
    }
}

// inclusive = true: quita también el login, así atrás no vuelve a él
fun irTrasElLogin(navController: NavController) {
    navController.navigate(Skills) {
        popUpTo<Login> {
            inclusive = true
        }
    }
}

// Cambia de pestaña guardando lo que había en la anterior y recuperándolo al volver
fun cambiarPestanyaGuardandoEstado(navController: NavController, ruta: Any) {
    navController.navigate(ruta) {
        popUpTo<Skills> {
            saveState = true
        }
        launchSingleTop = true
        restoreState = true
    }
}

// Vuelve de golpe a Skills. Devuelve false si Skills no está en el historial
fun volverAlInicio(navController: NavController): Boolean {
    return navController.popBackStack<Skills>(inclusive = false)
}

// Como popBackStack(), pero nunca saca de la app
fun subir(navController: NavController) {
    navController.navigateUp()
}

// Devolver un resultado a la pantalla anterior por su savedStateHandle
const val CLAVE_RESULTADO = "resultado"

fun devolverResultado(navController: NavController, valor: String) {
    navController.previousBackStackEntry?.savedStateHandle?.set(CLAVE_RESULTADO, valor)
    navController.popBackStack()
}

// Null hasta que llega el resultado
@Composable
fun leerResultado(entrada: NavBackStackEntry): String? {
    val resultado by entrada.savedStateHandle
        .getStateFlow<String?>(CLAVE_RESULTADO, null)
        .collectAsState()
    return resultado
}

// Escribe en Logcat (filtro "NAV") cada cambio de pantalla. El listener se
// quita en onDispose para que no siga escuchando
@Composable
fun RegistrarCambiosDePantalla(navController: NavController) {
    DisposableEffect(navController) {
        val listener = NavController.OnDestinationChangedListener { _, destino, _ ->
            Log.d("NAV", "Pantalla actual: ${destino.route}")
        }
        navController.addOnDestinationChangedListener(listener)
        onDispose {
            navController.removeOnDestinationChangedListener(listener)
        }
    }
}

// Subgrafo: un registro en dos pasos agrupado bajo la ruta Registro
@Serializable
data object Registro

@Serializable
data object RegistroDatos

@Serializable
data object RegistroConfirmar

fun NavGraphBuilder.grafoRegistro(navController: NavController) {
    navigation<Registro>(startDestination = RegistroDatos) {
        composable<RegistroDatos> {
            Button(onClick = { navController.navigate(RegistroConfirmar) }) {
                Text(stringResource(R.string.ejemplo_siguiente))
            }
        }
        composable<RegistroConfirmar> {
            Button(onClick = {
                // Al terminar se quita el registro entero del historial
                navController.navigate(Skills) {
                    popUpTo<Registro> { inclusive = true }
                }
            }) {
                Text(stringResource(R.string.ejemplo_terminar))
            }
        }
    }
}
