package com.cric.core.model
import kotlinx.datetime.LocalDate


/**
 * Created by Abhinay on 22/11/26.
 */

data class Series(
    val id: String,
    val name: String,
    val startDate: LocalDate?,
    /** CricketData sends end dates like "Mar 22" without a year, so we keep them as text. */
    val endDateLabel: String?,
    val odiCount: Int,
    val t20Count: Int,
    val testCount: Int,
    val matchCount: Int,
)

data class SeriesDetail(
    val series: Series,
    val matches: List<Match>,
)

data class PointsRow(
    val team: Team,
    val played: Int,
    val won: Int,
    val lost: Int,
    val tied: Int,
    val noResult: Int,
) {
    /** CricketData doesn't send points, so we use the common 2-per-win, 1-per-tie/NR rule. */
    val points: Int get() = won * 2 + tied + noResult
}
