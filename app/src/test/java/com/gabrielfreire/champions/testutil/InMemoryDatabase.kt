package com.gabrielfreire.champions.testutil

import androidx.room.Room
import androidx.test.core.app.ApplicationProvider
import com.gabrielfreire.champions.data.local.ChampionsDatabase

/** Banco Room em memória para testes com Robolectric. */
fun inMemoryDatabase(): ChampionsDatabase = Room
    .inMemoryDatabaseBuilder(ApplicationProvider.getApplicationContext(), ChampionsDatabase::class.java)
    .allowMainThreadQueries()
    .build()
