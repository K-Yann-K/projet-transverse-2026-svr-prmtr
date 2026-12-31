package fr.saveursparmentier.atelier.features.auth.model.repository

import com.google.firebase.FirebaseNetworkException
import com.google.firebase.FirebaseTooManyRequestsException
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseAuthException
import com.google.firebase.auth.FirebaseUser
import fr.saveursparmentier.atelier.features.auth.model.AuthError
import fr.saveursparmentier.atelier.features.auth.model.AuthResult
import fr.saveursparmentier.atelier.features.auth.model.AuthUser
import fr.saveursparmentier.atelier.features.auth.model.Role
import fr.saveursparmentier.atelier.features.auth.model.mapFirebaseAuthError
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.flow.mapLatest
import kotlinx.coroutines.tasks.await
import javax.inject.Inject
import kotlin.coroutines.cancellation.CancellationException

class FirebaseAuthRepository @Inject constructor(
    private val auth: FirebaseAuth,
    private val roleCache: RoleCache,
) : AuthRepository {

    // Patron « callback vers Flow » : l'écouteur est retiré quand plus personne ne collecte.
    private val firebaseUsers: Flow<FirebaseUser?> = callbackFlow {
        val listener = FirebaseAuth.AuthStateListener { trySend(it.currentUser) }
        auth.addAuthStateListener(listener)
        awaitClose { auth.removeAuthStateListener(listener) }
    }

    // mapLatest : lire le rôle est asynchrone, et un nouveau changement de session
    // annule la lecture précédente.
    @OptIn(ExperimentalCoroutinesApi::class)
    override val authState: Flow<AuthUser?> = firebaseUsers.mapLatest { it?.toAuthUser() }

    override suspend fun signIn(email: String, password: String): AuthResult = try {
        auth.signInWithEmailAndPassword(email.trim(), password).await()
        AuthResult.Success
    } catch (e: CancellationException) {
        throw e // une coroutine annulée ne doit pas devenir une « erreur d'authentification »
    } catch (e: Exception) {
        AuthResult.Failure(e.toAuthError())
    }

    override fun signOut() {
        roleCache.clear()
        auth.signOut()
    }

    private suspend fun FirebaseUser.toAuthUser() =
        AuthUser(uid = uid, displayName = displayName, email = email, role = readRole())

    /** Rôle lu dans le jeton ; si le jeton ne peut pas être obtenu, dernier rôle connu. */
    private suspend fun FirebaseUser.readRole(): Role? = try {
        val claim = getIdToken(false).await().claims["role"] as? String
        Role.fromClaim(claim).also { roleCache.write(uid, it) }
    } catch (e: CancellationException) {
        throw e
    } catch (e: Exception) {
        roleCache.read(uid)
    }

    private fun Exception.toAuthError(): AuthError = when (this) {
        is FirebaseNetworkException -> AuthError.Network
        is FirebaseTooManyRequestsException -> AuthError.TooManyAttempts
        is FirebaseAuthException -> mapFirebaseAuthError(errorCode)
        else -> AuthError.Unknown
    }
}
