package fr.saveursparmentier.atelier.features.auth.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import fr.saveursparmentier.atelier.R
import fr.saveursparmentier.atelier.core.Validators
import fr.saveursparmentier.atelier.features.auth.model.repository.AuthRepository
import fr.saveursparmentier.atelier.features.auth.model.AuthResult
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

/**
 * Logique de l'écran de connexion. Aucun événement « va sur l'accueil » ici : la navigation
 * suit la session (`AuthRepository.authState`), qui est la seule source de vérité.
 */
@HiltViewModel
class AuthViewModel @Inject constructor(
    private val authRepository: AuthRepository,
) : ViewModel() {

    private val _state = MutableStateFlow(AuthUiState())
    val state: StateFlow<AuthUiState> = _state.asStateFlow()

    fun onEmailChange(value: String) =
        _state.update { it.copy(email = value, emailError = null, globalError = null) }

    fun onPasswordChange(value: String) =
        _state.update { it.copy(password = value, passwordError = null, globalError = null) }

    fun submitLogin() {
        val s = _state.value
        if (s.isLoading) return // évite un double envoi (bouton + touche « OK » du clavier)

        val emailError =
            if (Validators.isValidEmail(s.email)) null else R.string.err_email_invalid
        val passwordError =
            if (Validators.isPasswordProvided(s.password)) null else R.string.err_password_required
        if (emailError != null || passwordError != null) {
            _state.update {
                it.copy(emailError = emailError, passwordError = passwordError, globalError = null)
            }
            return
        }

        _state.update { it.copy(isLoading = true, globalError = null) }
        viewModelScope.launch {
            when (val result = authRepository.signIn(s.email, s.password)) {
                // Formulaire vidé : le mot de passe ne doit pas réapparaître après déconnexion.
                is AuthResult.Success -> _state.value = AuthUiState()
                is AuthResult.Failure -> _state.update {
                    it.copy(isLoading = false, globalError = result.error.toMessageRes())
                }
            }
        }
    }
}
