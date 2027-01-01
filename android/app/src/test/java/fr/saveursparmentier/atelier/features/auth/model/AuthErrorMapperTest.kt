package fr.saveursparmentier.atelier.features.auth.model

import org.junit.Assert.assertEquals
import org.junit.Test

class AuthErrorMapperTest {

    @Test
    fun `compte inconnu ou mauvais mot de passe donnent la meme erreur`() {
        listOf(
            "ERROR_INVALID_CREDENTIAL",
            "ERROR_WRONG_PASSWORD",
            "ERROR_USER_NOT_FOUND",
            "ERROR_USER_DISABLED",
        ).forEach { assertEquals(it, AuthError.InvalidCredentials, mapFirebaseAuthError(it)) }
    }

    @Test
    fun `email mal forme`() {
        assertEquals(AuthError.InvalidEmail, mapFirebaseAuthError("ERROR_INVALID_EMAIL"))
    }

    @Test
    fun `code inconnu ou absent`() {
        assertEquals(AuthError.Unknown, mapFirebaseAuthError("AUTRE"))
        assertEquals(AuthError.Unknown, mapFirebaseAuthError(null))
    }
}
