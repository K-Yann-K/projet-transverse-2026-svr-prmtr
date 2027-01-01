package fr.saveursparmentier.atelier

import android.app.Application
import dagger.hilt.android.HiltAndroidApp

/** Point d'entrée de Hilt : crée le conteneur de dépendances de toute l'application. */
@HiltAndroidApp
class App : Application()
