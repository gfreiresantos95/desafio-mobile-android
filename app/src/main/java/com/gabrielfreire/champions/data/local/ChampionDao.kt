package com.gabrielfreire.champions.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Transaction
import androidx.room.Upsert
import kotlinx.coroutines.flow.Flow

@Dao
interface ChampionDao {
    @Query("SELECT * FROM champions ORDER BY position")
    suspend fun getAll(): List<ChampionEntity>

    @Query("SELECT COUNT(*) FROM champions")
    fun observeCount(): Flow<Int>

    @Query("SELECT COUNT(*) FROM champions")
    suspend fun count(): Int

    @Query("SELECT * FROM cache_info WHERE id = ${CacheInfoEntity.SINGLE_ROW_ID}")
    suspend fun getCacheInfo(): CacheInfoEntity?

    /** Troca todo o cache pelos [champions] da [version] de uma vez: quem observa nunca vê o cache pela metade. */
    @Transaction
    suspend fun replaceAll(version: String, champions: List<ChampionEntity>) {
        deleteAll()
        insertAll(champions)
        upsertCacheInfo(CacheInfoEntity(version = version))
    }

    @Query("DELETE FROM champions")
    suspend fun deleteAll()

    @Insert
    suspend fun insertAll(champions: List<ChampionEntity>)

    @Upsert
    suspend fun upsertCacheInfo(info: CacheInfoEntity)
}
