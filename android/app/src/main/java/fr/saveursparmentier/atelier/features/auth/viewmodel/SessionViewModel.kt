package fr.saveursparmentier.atelier.features.auth.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import fr.saveursparmentier.atelier.features.auth.model.AuthUser
import fr.saveursparmentier.atelier.features.auth.model.Role
import fr.saveursparmentier.atelier.features.auth.model.repository.AuthRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import javax.inject.Inject

sealed interface SessionState {
    data object Loading : SessionState
    data object SignedOut : SessionState
    data object NoRole : SessionState
    data class SignedIn(val user: AuthUser, val role: Role) : SessionState
}

fun AuthUser?.toSessionState(): SessionState = when {
    this == null -> SessionState.SignedOut
    role == null -> SessionState.NoRole
    else -> SessionState.SignedIn(this, role)
}

@HiltViewModel
class SessionViewModel @Inject constructor(
    private val authRepository: AuthRepository,
) : ViewModel() {

    // Loading au départ : évite d'afficher la connexion une fraction de seconde
    // à quelqu'un qui est déjà connecté.
    val session: StateFlow<SessionState> = authRepository.authState
        .map { it.toSessionState() }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), SessionState.Loading)

    fun signOut() = authRepository.signOut()
}
