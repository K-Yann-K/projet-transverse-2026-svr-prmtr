package fr.saveursparmentier.atelier.features.auth.model

/**
 * Les trois rôles. `claim` est la valeur attendue dans le custom claim Firebase `role` :
 * elle doit être identique à celle que pose le back-end.
 */
enum class Role(val claim: String) {
    Admin("admin"),
    Manager("gerant"),
    Employee("employe");

    companion object {
        /** Valeur absente ou inconnue : aucun rôle, donc aucun accès. */
        fun fromClaim(value: String?): Role? = entries.find { it.claim == value }
    }
}

/** Utilisateur authentifié (vue métier, indépendante de Firebase). */
data class AuthUser(
    val uid: String,
    val displayName: String?,
    val email: String?,
    val role: Role?,
)

/** Erreurs métier : aucun code technique ne remonte jusqu'à l'écran. */
enum class AuthError {
    InvalidEmail,
    InvalidCredentials,
    Network,
    TooManyAttempts,
    Unknown,
}

/** Résultat d'une connexion. L'utilisateur, lui, arrive par `authState`. */
sealed interface AuthResult {
    data object Success : AuthResult
    data class Failure(val error: AuthError) : AuthResult
}
