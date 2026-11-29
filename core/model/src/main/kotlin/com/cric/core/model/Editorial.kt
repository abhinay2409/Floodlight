package com.cric.core.model
import kotlinx.datetime.Instant

/**
 * Created by Abhinay on 29/11/26.
 */

enum class RankingFormat(val key: String, val label: String) {
    TEST("test", "Test"),
    ODI("odi", "ODI"),
    T20I("t20i", "T20I"),
}

enum class RankingCategory(val key: String, val label: String) {
    TEAMS("teams", "Teams"),
    BATTING("batting", "Batting"),
    BOWLING("bowling", "Bowling"),
    ALL_ROUNDER("allrounder", "All-rounders"),
}

data class RankingEntry(
    val rank: Int,
    val name: String,
    val country: String?,
    val rating: Int,
    val points: Int?,
)

data class Rankings(
    val format: RankingFormat,
    val category: RankingCategory,
    val updatedOn: String?,
    val entries: List<RankingEntry>,
)

data class NewsArticle(
    val id: String,
    val title: String,
    val summary: String,
    val imageUrl: String?,
    val source: String,
    val url: String,
    val publishedAt: Instant?,
)


