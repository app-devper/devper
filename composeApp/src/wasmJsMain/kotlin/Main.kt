import androidx.compose.ui.ExperimentalComposeUiApi
import androidx.compose.ui.window.ComposeViewport
import com.devper.app.App
import com.devper.app.di.appModule
import org.jetbrains.compose.resources.configureWebResources
import org.koin.core.context.startKoin

@OptIn(ExperimentalComposeUiApi::class)
fun main() {
    startKoin {
        modules(appModule)
    }
    configureWebResources {
        resourcePathMapping { path -> "./$path" }
    }
    ComposeViewport("devperApp") {
        /**
         * Disable disk cache for wasm-js target to avoid UnsupportedOperationException.
         * @see [FileSystem.SYSTEM_TEMPORARY_DIRECTORY]
         */
        App(disableDiskCache = true)
    }
}
