package fr.saveursparmentier.atelier.features.auth.viewmodel

import fr.saveursparmentier.atelier.R
import fr.saveursparmentier.atelier.features.auth.model.repository.FakeAuthRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.UnconfinedTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class AuthViewModelTest {

    // viewModelScope tourne sur Dispatchers.Main, absent sur la JVM : on le remplace.
    @Before
    fun setUp() = Dispatchers.setMain(UnconfinedTestDispatcher())

    @After
    fun tearDown() = Dispatchers.resetMain()

    private fun viewModel(email: String, password: String) =
        AuthViewModel(FakeAuthRepository()).apply {
            onEmailChange(email)
            onPasswordChange(password)
        }

    @Test
    fun `champs invalides affichent les erreurs de champ`() {
        val vm = viewModel("pas-un-email", "")
        vm.submitLogin()
        assertEquals(R.string.err_email_invalid, vm.state.value.emailError)
        assertEquals(R.string.err_password_required, vm.state.value.passwordError)
    }

    @Test
    fun `identifiants refuses affichent l'erreur globale`() {
        val vm = viewModel("gerant@boulangerie.fr", "court")
        vm.submitLogin()
        assertEquals(R.string.err_credentials, vm.state.value.globalError)
        assertEquals(false, vm.state.value.isLoading)
    }

    @Test
    fun `apres une connexion reussie le formulaire est vide`() {
        val vm = viewModel("gerant@boulangerie.fr", "motdepasse-test")
        vm.submitLogin()
        assertEquals(AuthUiState(), vm.state.value)
    }
}
