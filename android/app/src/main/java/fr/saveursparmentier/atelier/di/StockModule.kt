package fr.saveursparmentier.atelier.di

import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import fr.saveursparmentier.atelier.features.stock.model.repository.FakeStockRepository
import fr.saveursparmentier.atelier.features.stock.model.repository.StockRepository
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class StockModule {

    @Binds
    @Singleton
    abstract fun bindStockRepository(impl: FakeStockRepository): StockRepository
}