package fr.saveursparmentier.atelier.features.auth.model

/**
 * Traduit un `FirebaseAuthException.errorCode` en `AuthError`. Fonction pure, testable sans
 * Firebase. Les pannes réseau et le blocage pour abus n'ont PAS de code ici : Firebase lève
 * alors d'autres classes d'exception, traitées dans `FirebaseAuthRepository`.
 */
fun mapFirebaseAuthError(errorCode: String?): AuthError = when (errorCode) {
    "ERROR_INVALID_EMAIL" -> AuthError.InvalidEmail
    // Un seul message pour ces cas : on ne révèle pas si un compte existe.
    "ERROR_INVALID_CREDENTIAL",
    "ERROR_WRONG_PASSWORD",
    "ERROR_USER_NOT_FOUND",
    "ERROR_USER_DISABLED" -> AuthError.InvalidCredentials
    else -> AuthError.Unknown
}
