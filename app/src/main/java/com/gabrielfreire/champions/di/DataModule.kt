package com.gabrielfreire.champions.di

import android.content.Context
import androidx.room.Room
import com.gabrielfreire.champions.data.local.ChampionDao
import com.gabrielfreire.champions.data.local.ChampionsDatabase
import com.gabrielfreire.champions.data.repository.DefaultChampionRepository
import com.gabrielfreire.champions.domain.repository.ChampionRepository
import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {
    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): ChampionsDatabase =
        Room.databaseBuilder(context, ChampionsDatabase::class.java, ChampionsDatabase.NAME).build()

    @Provides
    fun provideChampionDao(database: ChampionsDatabase): ChampionDao = database.championDao()
}

@Module
@InstallIn(SingletonComponent::class)
interface RepositoryModule {
    @Binds
    fun bindChampionRepository(impl: DefaultChampionRepository): ChampionRepository
}
