import androidx.compose.desktop.ui.tooling.preview.Preview
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Surface
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application
import state.LibraryState
import ui.*

@Composable
@Preview
fun App(state: LibraryState) {
    var currentScreen by remember { mutableStateOf(Screen.MENU) }

    MaterialTheme {
        Surface(modifier = Modifier.fillMaxSize()) {
            when (currentScreen) {
                Screen.MENU -> MainMenu(
                    currentScreen = currentScreen,
                    onNavigate = { screen ->
                        state.netejarMissatge()
                        currentScreen = screen
                    }
                )
                Screen.LLIBRES -> BookScreen(
                    state = state,
                    onBack = { currentScreen = Screen.MENU }
                )
                Screen.LECTORS -> ReaderScreen(
                    state = state,
                    onBack = { currentScreen = Screen.MENU }
                )
                Screen.PRESTECS -> LoanScreen(
                    state = state,
                    onBack = { currentScreen = Screen.MENU }
                )
                Screen.RETORNS -> ReturnScreen(
                    state = state,
                    onBack = { currentScreen = Screen.MENU }
                )
                Screen.CERCA -> SearchScreen(
                    state = state,
                    onBack = { currentScreen = Screen.MENU }
                )
            }
        }
    }
}

fun main() = application {
    val state = remember { LibraryState() }

    Window(
        onCloseRequest = {
            state.guardarDades()
            exitApplication()
        },
        title = "Biblioteca - Sistema de Gestió"
    ) {
        App(state)
    }
}