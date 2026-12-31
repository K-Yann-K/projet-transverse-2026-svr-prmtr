package fr.saveursparmentier.atelier

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Surface
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import dagger.hilt.android.AndroidEntryPoint
import fr.saveursparmentier.atelier.features.auth.view.LoginScreen
import fr.saveursparmentier.atelier.features.auth.view.NoRoleScreen
import fr.saveursparmentier.atelier.features.auth.viewmodel.SessionState
import fr.saveursparmentier.atelier.features.auth.viewmodel.SessionViewModel
import fr.saveursparmentier.atelier.features.home.view.HomeScreen
import fr.saveursparmentier.atelier.ui.theme.AppTheme

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    private val sessionViewModel: SessionViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AppTheme {
                Surface(Modifier.fillMaxSize()) {
                    val session by sessionViewModel.session.collectAsStateWithLifecycle()
                    // L'écran affiché découle de la session : impossible d'atteindre
                    // l'accueil sans être connecté, même avec le bouton « retour ».
                    when (val current = session) {
                        SessionState.Loading -> Box(contentAlignment = Alignment.Center) {
                            CircularProgressIndicator()
                        }
                        SessionState.SignedOut -> LoginScreen()
                        SessionState.NoRole -> NoRoleScreen(sessionViewModel::signOut)
                        is SessionState.SignedIn -> HomeScreen(
                            userLabel = current.user.displayName
                                ?: current.user.email
                                ?: current.user.uid,
                            role = current.role,
                            onSignOut = sessionViewModel::signOut,
                        )
                    }
                }
            }
        }
    }
}
