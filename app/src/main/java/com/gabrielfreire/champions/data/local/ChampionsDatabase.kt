package com.gabrielfreire.champions.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters

@Database(
    entities = [ChampionEntity::class, CacheInfoEntity::class],
    version = 1,
    exportSchema = true,
)
@TypeConverters(Converters::class)
abstract class ChampionsDatabase : RoomDatabase() {
    abstract fun championDao(): ChampionDao

    companion object {
        const val NAME = "champions.db"
    }
}
