package com.cric.core.model

/**
 * Created by Abhinay on 29/11/26.
 */

data class PlayerSummary(
    val id: String,
    val name: String,
    val country: String,
)

enum class StatDiscipline { BATTING, BOWLING }

/** A career stats table for one discipline: rows are stat names, columns are formats. */
data class StatTable(
    val discipline: StatDiscipline,
    val formats: List<String>,
    val rows: List<StatRow>,
)

data class StatRow(
    val stat: String,
    /** Same order as [StatTable.formats]; "-" when missing. */
    val values: List<String>,
)

data class PlayerProfile(
    val id: String,
    val name: String,
    val country: String,
    val role: String?,
    val battingStyle: String?,
    val bowlingStyle: String?,
    val dateOfBirth: String?,
    val placeOfBirth: String?,
    val imageUrl: String?,
    val stats: List<StatTable>,
)