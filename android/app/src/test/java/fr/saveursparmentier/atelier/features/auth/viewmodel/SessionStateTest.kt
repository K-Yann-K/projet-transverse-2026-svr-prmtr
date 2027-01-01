package fr.saveursparmentier.atelier.features.auth.viewmodel

import fr.saveursparmentier.atelier.features.auth.model.AuthUser
import fr.saveursparmentier.atelier.features.auth.model.Role
import org.junit.Assert.assertEquals
import org.junit.Test

class SessionStateTest {

    private val user = AuthUser("1", "Test", "test@boulangerie.fr", Role.Admin)

    @Test
    fun `sans utilisateur on est deconnecte`() {
        assertEquals(SessionState.SignedOut, null.toSessionState())
    }

    @Test
    fun `sans role on n'entre pas`() {
        assertEquals(SessionState.NoRole, user.copy(role = null).toSessionState())
    }

    @Test
    fun `avec un role on est connecte`() {
        assertEquals(SessionState.SignedIn(user, Role.Admin), user.toSessionState())
    }
}
