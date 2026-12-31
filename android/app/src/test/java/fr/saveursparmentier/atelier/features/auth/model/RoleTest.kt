package fr.saveursparmentier.atelier.features.auth.model

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class RoleTest {

    @Test
    fun `les trois roles sont reconnus`() {
        assertEquals(Role.Admin, Role.fromClaim("admin"))
        assertEquals(Role.Manager, Role.fromClaim("gerant"))
        assertEquals(Role.Employee, Role.fromClaim("employe"))
    }

    @Test
    fun `claim absent ou inconnu ne donne aucun role`() {
        assertNull(Role.fromClaim(null))
        assertNull(Role.fromClaim("ADMIN"))
        assertNull(Role.fromClaim("patron"))
    }
}
