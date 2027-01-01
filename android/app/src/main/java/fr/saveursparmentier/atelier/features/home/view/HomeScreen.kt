package fr.saveursparmentier.atelier.features.home.view

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import fr.saveursparmentier.atelier.R
import fr.saveursparmentier.atelier.features.auth.model.Role
import fr.saveursparmentier.atelier.features.stock.view.StockScreen

/** Accueil provisoire : prouve que la session fonctionne et permet de se déconnecter. */
@Composable
fun HomeScreen(userLabel: String, role: Role, onSignOut: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .safeDrawingPadding()
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        Text(
            text = stringResource(R.string.home_title),
            style = MaterialTheme.typography.headlineLarge,
            modifier = Modifier.semantics { heading() },
        )
        Text(stringResource(R.string.home_signed_in_as, userLabel))
        Text(
            stringResource(
                when (role) {
                    Role.Admin -> R.string.role_admin
                    Role.Manager -> R.string.role_manager
                    Role.Employee -> R.string.role_employee
                },
            ),
        )
        OutlinedButton(onClick = onSignOut) {
            Text(stringResource(R.string.action_logout))
        }
        StockScreen(modifier = Modifier.weight(1f))
    }
}
