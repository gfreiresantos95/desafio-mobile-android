package com.gabrielfreire.champions.data.remote

import com.gabrielfreire.champions.data.remote.dto.ChampionDto
import com.gabrielfreire.champions.data.remote.dto.ChampionListResponseDto
import com.gabrielfreire.champions.domain.model.Champion

/** Converte a resposta em uma lista de campeões, na mesma ordem em que vieram da API. */
fun ChampionListResponseDto.toDomain(): List<Champion> = data.values.map { it.toDomain(version) }

fun ChampionDto.toDomain(version: String) = Champion(
    id = id,
    key = key,
    name = name,
    title = title,
    blurb = blurb,
    tags = tags,
    difficulty = info.difficulty,
    images = DataDragonImageUrls.forChampion(version, id, image.full),
)
