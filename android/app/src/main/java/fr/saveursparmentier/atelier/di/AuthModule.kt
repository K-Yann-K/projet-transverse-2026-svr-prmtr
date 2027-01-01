package fr.saveursparmentier.atelier.di

import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.auth
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import fr.saveursparmentier.atelier.BuildConfig
import fr.saveursparmentier.atelier.features.auth.model.repository.FakeAuthRepository
import fr.saveursparmentier.atelier.features.auth.model.repository.FirebaseAuthRepository
import fr.saveursparmentier.atelier.features.auth.model.repository.AuthRepository
import javax.inject.Provider
import javax.inject.Singleton

/** Le seul endroit qui choisit entre Firebase et le faux dépôt. */
@Module
@InstallIn(SingletonComponent::class)
object AuthModule {

    @Provides
    @Singleton
    fun provideFirebaseAuth(): FirebaseAuth {
        val auth = Firebase.auth
        if (BuildConfig.USE_AUTH_EMULATOR) {
            auth.useEmulator("10.0.2.2", 9099) // 10.0.2.2 = ta machine vue depuis l'émulateur
        }
        return auth
    }

    // Provider<T> : FirebaseAuth n'est construit que si on s'en sert réellement.
    @Provides
    @Singleton
    fun provideAuthRepository(
        firebase: Provider<FirebaseAuthRepository>,
        fake: Provider<FakeAuthRepository>,
    ): AuthRepository = if (BuildConfig.USE_FAKE_AUTH) fake.get() else firebase.get()
}
