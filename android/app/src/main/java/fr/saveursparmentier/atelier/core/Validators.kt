package fr.saveursparmentier.atelier.core

/** Validateurs de formulaire : Kotlin pur (aucune dépendance Android), donc faciles à tester. */
object Validators {

    private val EMAIL_REGEX = Regex("^[^@\\s]+@[^@\\s]+\\.[^@\\s]+$")

    /** Format simple texte@texte.texte, les espaces de bord sont ignorés. */
    fun isValidEmail(email: String): Boolean = EMAIL_REGEX.matches(email.trim())

    /**
     * À la connexion on exige seulement une saisie : la politique de mot de passe s'applique
     * à la création du compte (back-office), pas ici.
     */
    fun isPasswordProvided(password: String): Boolean = password.isNotEmpty()
}
