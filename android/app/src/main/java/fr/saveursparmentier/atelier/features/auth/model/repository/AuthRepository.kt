package fr.saveursparmentier.atelier.features.auth.model.repository

import fr.saveursparmentier.atelier.features.auth.model.AuthResult
import fr.saveursparmentier.atelier.features.auth.model.AuthUser
import kotlinx.coroutines.flow.Flow

/**
 * Contrat d'authentification. Il n'y a pas d'inscription : les comptes et les rôles sont
 * gérés depuis le back-office.
 */
interface AuthRepository {

    /** Session courante, réactive : `null` = déconnecté. */
    val authState: Flow<AuthUser?>

    suspend fun signIn(email: String, password: String): AuthResult

    fun signOut()
}
