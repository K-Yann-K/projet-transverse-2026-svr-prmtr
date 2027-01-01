package fr.saveursparmentier.atelier.features.auth.model.repository

import android.content.Context
import dagger.hilt.android.qualifiers.ApplicationContext
import fr.saveursparmentier.atelier.features.auth.model.Role
import javax.inject.Inject

/**
 * Dernier rôle connu de l'utilisateur, pour ouvrir l'app sans réseau (cave, chambre froide).
 * Il ne sert qu'à l'affichage : les droits réels sont vérifiés par le serveur.
 */
class RoleCache @Inject constructor(@ApplicationContext context: Context) {

    private val prefs = context.getSharedPreferences("session", Context.MODE_PRIVATE)

    fun read(uid: String): Role? = Role.fromClaim(prefs.getString(uid, null))

    fun write(uid: String, role: Role?) {
        prefs.edit().putString(uid, role?.claim).apply()
    }

    fun clear() {
        prefs.edit().clear().apply()
    }
}
