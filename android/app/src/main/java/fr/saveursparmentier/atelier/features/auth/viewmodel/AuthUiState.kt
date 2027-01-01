package fr.saveursparmentier.atelier.features.auth.viewmodel

import androidx.annotation.StringRes
import fr.saveursparmentier.atelier.R
import fr.saveursparmentier.atelier.features.auth.model.AuthError

/**
 * État unique de l'écran de connexion. Les erreurs sont des identifiants de chaînes :
 * le ViewModel reste indépendant de la langue et du contexte Android.
 */
data class AuthUiState(
    val email: String = "",
    val password: String = "",
    @StringRes val emailError: Int? = null,
    @StringRes val passwordError: Int? = null,
    @StringRes val globalError: Int? = null,
    val isLoading: Boolean = false,
)

@StringRes
fun AuthError.toMessageRes(): Int = when (this) {
    AuthError.InvalidEmail -> R.string.err_email_invalid
    AuthError.InvalidCredentials -> R.string.err_credentials
    AuthError.Network -> R.string.err_network
    AuthError.TooManyAttempts -> R.string.err_too_many
    AuthError.Unknown -> R.string.err_generic
}
