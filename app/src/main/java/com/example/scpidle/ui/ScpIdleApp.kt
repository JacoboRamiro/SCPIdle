package com.example.scpidle.ui

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NavController
import androidx.navigation.NavDestination.Companion.hasRoute
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.scpidle.R
import com.example.scpidle.data.DatosEjemplo
import com.example.scpidle.ui.components.BarraSuperior
import com.example.scpidle.ui.components.ContenidoDrawer
import com.example.scpidle.ui.navigation.Catalogo
import com.example.scpidle.ui.navigation.Detalle
import com.example.scpidle.ui.navigation.Formulario
import com.example.scpidle.ui.navigation.RegistrarCambiosDePantalla
import com.example.scpidle.ui.navigation.Skills
import com.example.scpidle.ui.navigation.Vidas
import com.example.scpidle.ui.pages.CatalogoPage
import com.example.scpidle.ui.pages.ExpedientePage
import com.example.scpidle.ui.pages.FormularioPage
import com.example.scpidle.ui.pages.PantallaPrincipal
import com.example.scpidle.ui.pages.PantallaPrincipalContenido
import com.example.scpidle.ui.theme.SCPIdleTheme
import com.example.scpidle.ui.viewmodel.SkillsUiState
import kotlinx.coroutines.launch


@Composable
fun ScpIdleApp() {
    // Guarda en qué pantalla estamos y el historial (para volver atrás)
    // Se recuerda entre recomposiciones
    val navController = rememberNavController()
    RegistrarCambiosDePantalla(navController)

    // La pantalla actual. Se actualiza sola al navegar. Sirve para marcar la
    // pestaña elegida, enseñar la flecha de volver y esconder el botón flotante
    val entradaActual by navController.currentBackStackEntryAsState()
    val destinoActual = entradaActual?.destination
    // hasRoute<X>(): ¿la pantalla actual es la de la ruta X? (true o false)
    // "== true" porque destinoActual puede ser null al principio
    val enSkills = destinoActual?.hasRoute<Skills>() == true
    val enVidas = destinoActual?.hasRoute<Vidas>() == true
    // (null = el primer instante, antes de que el NavHost cargue la de inicio)
    val enUnaPestanya = destinoActual == null || enSkills || enVidas

    // Snackbar: su estado y un scope para lanzar la corrutina que lo muestra
    // (showSnackbar es una función que espera)
    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()
    // Menú lateral, empieza cerrado. Se abre y se cierra con scope.launch
    val drawerState = rememberDrawerState(DrawerValue.Closed)
    val plantillaVidaEmpezada = stringResource(R.string.snackbar_vida_empezada)

    // El menú lateral envuelve al Scaffold
    ModalNavigationDrawer(
        drawerState = drawerState,
        // El menú en sí: ui/components/ContenidoDrawer.kt
        drawerContent = {
            ContenidoDrawer(
                enSkills = enSkills,
                enVidas = enVidas,
                // En cada opción: primero se cierra el menú y luego se navega
                // Las pestañas se cambian igual que con la barra inferior (irA)
                onIrASkills = {
                    scope.launch { drawerState.close() }
                    irA(navController, Skills)
                },
                onIrAVidas = {
                    scope.launch { drawerState.close() }
                    irA(navController, Vidas)
                },
                onNuevaVida = {
                    scope.launch { drawerState.close() }
                    // El formulario se abre ENCIMA (con flecha de volver)
                    navController.navigate(Formulario)
                },
                onCatalogo = {
                    scope.launch { drawerState.close() }
                    navController.navigate(Catalogo)
                }
            )
        }
    ) {
        // Dentro, el Scaffold único
        Scaffold(
            topBar = {
                // Barra propia: título, flecha de volver en las pantallas que no son
                // pestañas (detalle y formulario) y el botón de ajustes a la derecha
                BarraSuperior(
                    titulo = stringResource(R.string.app_name),
                    mostrarVolver = !enUnaPestanya,
                    onVolver = { navController.popBackStack() },
                    // Icono ☰ en las pestañas: abre el menú lateral
                    mostrarMenu = enUnaPestanya,
                    onMenu = { scope.launch { drawerState.open() } },
                    acciones = {
                        IconButton(onClick = { /* Ajustes, más adelante */ }) {
                            // Solo tiene icono, así que lleva contentDescription
                            Icon(
                                Icons.Default.Settings,
                                contentDescription = stringResource(R.string.accion_ajustes)
                            )
                        }
                    }
                )
            },
            bottomBar = {
                // Cada pestaña es una ruta del NavHost. Está seleccionada si es la
                // ruta actual, y al pulsarla se navega a ella con irA (abajo)
                NavigationBar {
                    NavigationBarItem(
                        selected = enSkills,
                        onClick = { irA(navController, Skills) },
                        // null porque el label ya dice qué es
                        icon = { Icon(Icons.Default.Star, contentDescription = null) },
                        label = { Text(stringResource(R.string.nav_habilidades)) }
                    )
                    NavigationBarItem(
                        selected = enVidas,
                        onClick = { irA(navController, Vidas) },
                        icon = { Icon(Icons.Default.Favorite, contentDescription = null) },
                        label = { Text(stringResource(R.string.nav_vidas)) }
                    )
                }
            },
            floatingActionButton = {
                // Solo en las pestañas, no en el detalle ni en el formulario
                if (enUnaPestanya) {
                    FloatingActionButton(onClick = { navController.navigate(Formulario) }) {
                        Icon(
                            Icons.Default.Add,
                            contentDescription = stringResource(R.string.accion_nueva_vida)
                        )
                    }
                }
            },
            snackbarHost = { SnackbarHost(snackbarHostState) }
        ) { paddingValues ->
            // El padding se aplica aquí una sola vez para que ninguna página
            // quede debajo de las barras
            NavHost(
                navController = navController,
                startDestination = Skills,
                modifier = Modifier.padding(paddingValues)
            ) {
                composable<Skills> {
                    PantallaPrincipal(seccion = 0, onVidaClick = {})
                }
                composable<Vidas> {
                    // Al pulsar una vida se navega al detalle de su entidad
                    // La página no sabe nada de navegación: solo avisa con onVidaClick
                    PantallaPrincipal(
                        seccion = 1,
                        onVidaClick = { vida -> navController.navigate(Detalle(codigo = vida.entidad)) }
                    )
                }
                composable<Detalle> {
                    // No hace falta leer aquí el código: lo lee ExpedienteViewModel
                    // con savedStateHandle.toRoute<Detalle>()
                    ExpedientePage()
                }
                composable<Formulario> {
                    FormularioPage(
                        // Al empezar: volver a la pantalla anterior y avisar con un snackbar
                        onEmpezar = { nombre ->
                            navController.popBackStack()
                            scope.launch {
                                snackbarHostState.showSnackbar(plantillaVidaEmpezada.format(nombre))
                            }
                        },
                        // Al cancelar: solo volver
                        onCancelar = { navController.popBackStack() }
                    )
                }
                // No es una pestaña: sale con flecha de volver y sin botón flotante
                composable<Catalogo> {
                    CatalogoPage()
                }
            }
        }
    }
}

// Cambia de pestaña sin ir acumulando pantallas en el historial
private fun irA(navController: NavController, ruta: Any) {
    navController.navigate(ruta) {
        popUpTo<Skills>()
        launchSingleTop = true
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun ScpIdleAppPreview() {
    SCPIdleTheme {
        Scaffold(
            topBar = {
                BarraSuperior(
                    titulo = stringResource(R.string.app_name),
                    mostrarMenu = true,
                    acciones = {
                        IconButton(onClick = {}) {
                            Icon(Icons.Default.Settings, contentDescription = stringResource(R.string.accion_ajustes))
                        }
                    }
                )
            },
            bottomBar = {
                NavigationBar {
                    NavigationBarItem(
                        selected = true,
                        onClick = {},
                        icon = { Icon(Icons.Default.Star, contentDescription = null) },
                        label = { Text(stringResource(R.string.nav_habilidades)) }
                    )
                    NavigationBarItem(
                        selected = false,
                        onClick = {},
                        icon = { Icon(Icons.Default.Favorite, contentDescription = null) },
                        label = { Text(stringResource(R.string.nav_vidas)) }
                    )
                }
            },
            floatingActionButton = {
                FloatingActionButton(onClick = {}) {
                    Icon(Icons.Default.Add, contentDescription = stringResource(R.string.accion_nueva_vida))
                }
            }
        ) { paddingValues ->
            PantallaPrincipalContenido(
                uiState = SkillsUiState(skills = DatosEjemplo.skills, vidas = DatosEjemplo.vidas),
                seccion = 0,
                onSkillClick = {},
                onVidaClick = {},
                onBusquedaCambiada = {},
                modifier = Modifier.padding(paddingValues)
            )
        }
    }
}
