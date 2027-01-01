package fr.saveursparmentier.atelier.features.auth.model.repository

import fr.saveursparmentier.atelier.core.Validators
import fr.saveursparmentier.atelier.features.auth.model.AuthError
import fr.saveursparmentier.atelier.features.auth.model.AuthResult
import fr.saveursparmentier.atelier.features.auth.model.AuthUser
import fr.saveursparmentier.atelier.features.auth.model.Role
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import javax.inject.Inject

/**
 * Authentification hors réseau, pour le développement. Accepte tout email valide avec un mot
 * de passe d'au moins 8 caractères. Le début de l'email choisit le rôle : `admin@…`,
 * `gerant@…`, `employe@…` ; tout autre début donne un compte sans rôle.
 * Aucun identifiant n'est écrit dans le code.
 */
class FakeAuthRepository @Inject constructor() : AuthRepository {

    private val session = MutableStateFlow<AuthUser?>(null)
    override val authState: Flow<AuthUser?> = session

    override suspend fun signIn(email: String, password: String): AuthResult {
        if (!Validators.isValidEmail(email) || password.length < 8) {
            return AuthResult.Failure(AuthError.InvalidCredentials)
        }
        val cleanEmail = email.trim()
        val name = cleanEmail.substringBefore('@')
        session.value = AuthUser("fake-uid", name, cleanEmail, Role.fromClaim(name))
        return AuthResult.Success
    }

    override fun signOut() {
        session.value = null
    }
}
