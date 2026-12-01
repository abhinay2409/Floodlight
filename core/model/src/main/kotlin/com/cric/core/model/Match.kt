package com.cric.core.model

import kotlinx.datetime.Instant

/**
 * Created by Abhinay on 05/11/26.
 */
enum class MatchFormat(val label: String, val maxOvers: Int?) {
    T20("T20", 20),
    ODI("ODI", 50),
    TEST("Test", null),
    T10("T10", 10),
    OTHER("Other", null);

    val isLimitedOvers: Boolean get() = maxOvers != null
}

enum class MatchState { UPCOMING, LIVE, FINISHED }

data class Team(val name: String, val shortName: String, val flagUrl: String?)

data class InningsScore(
    val inningLabel: String,
    val teamName: String,
    val runs: Int,
    val wickets: Int,
    val overs: Overs,
)

@JvmInline
value class Overs(val balls: Int) : Comparable<Overs> {
    val completedOvers: Int get() = balls / 6
    val ballsInOver: Int get() = balls % 6
    val asDecimal: Double get() = balls / 6.0

    override fun compareTo(other: Overs) = balls.compareTo(other.balls)
    override fun toString() =
        if (ballsInOver == 0) "$completedOvers" else "$completedOvers.$ballsInOver"

    companion object {
        /** 19.4 in cricket notation = 19 overs + 4 balls = 118 balls. */
        fun fromNotation(value: Double): Overs {
            val whole = value.toInt()
            val part = ((value - whole) * 10 + 0.0001).toInt().coerceIn(0, 5)
            return Overs(whole * 6 + part)
        }
    }

}

data class Match(
    val id: String,
    val name: String,
    val seriesId: String?,
    val format: MatchFormat,
    val state: MatchState,
    val status: String,
    val venue: String,
    val startTime: Instant?,
    val teams: List<Team>,
    val scores: List<InningsScore>,
    val tossWinner: String? = null,
    val tossChoice: String? = null,
    val winner: String? = null,
    val hasSquad: Boolean = false,
    val hasBallByBall: Boolean = false,
) {

    val teamA: Team? get() = teams.getOrNull(0)
    val teamB: Team? get() = teams.getOrNull(1)

    fun scoresFor(team: Team): List<InningsScore> =
        scores.filter { it.teamName.startsWith(team.name, ignoreCase = true) }
}

