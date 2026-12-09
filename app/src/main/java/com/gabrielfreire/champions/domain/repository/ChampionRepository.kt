package com.gabrielfreire.champions.domain.repository

import com.gabrielfreire.champions.domain.model.RefreshResult
import kotlinx.coroutines.flow.Flow

/**
 * Fonte única dos campeões. Offline-first: a UI sempre lê do cache local, e [refresh]
 * só baixa dados novos quando sai um patch novo do jogo.
 */
interface ChampionRepository {
    /** Quantidade de campeões no cache. Zero significa que ainda não há dados para exibir. */
    fun observeChampionCount(): Flow<Int>

    /** Atualiza o cache se houver versão nova. Nunca lança exceção; falhas vêm em [RefreshResult.Failed]. */
    suspend fun refresh(): RefreshResult
}
