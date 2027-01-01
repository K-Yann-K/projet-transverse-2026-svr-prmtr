package fr.saveursparmentier.atelier.core

import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class ValidatorsTest {

    @Test
    fun `email valide, meme entoure d'espaces`() {
        assertTrue(Validators.isValidEmail("  gerant@boulangerie.fr "))
    }

    @Test
    fun `email invalide`() {
        listOf("", "gerant", "gerant@", "gerant@boulangerie", "a b@c.fr").forEach {
            assertFalse(it, Validators.isValidEmail(it))
        }
    }

    @Test
    fun `mot de passe seulement requis`() {
        assertFalse(Validators.isPasswordProvided(""))
        assertTrue(Validators.isPasswordProvided("x"))
    }
}
