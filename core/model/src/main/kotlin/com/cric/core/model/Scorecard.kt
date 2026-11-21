package com.cric.core.model

/**
 * Created by Abhinay on 21/11/26.
 */

data class PlayerRef(val id: String, val name: String)

data class BattingEntry(
    val player: PlayerRef,
    val dismissal: String,
    val runs: Int,
    val balls: Int,
    val fours: Int,
    val sixes: Int,
    val strikeRate: Double,
) {
    val isNotOut: Boolean
        get() = dismissal.isBlank() || dismissal.contains(
            "not out",
            ignoreCase = true
        )
}

data class BowlingEntry(
    val player: PlayerRef,
    val overs: Overs,
    val maidens: Int,
    val runs: Int,
    val wickets: Int,
    val noBalls: Int,
    val wides: Int,
    val economy: Double,
)

data class InningsCard(
    val title: String,
    val batting: List<BattingEntry>,
    val bowling: List<BowlingEntry>,
    val extras: Int,
    val total: InningsScore?,
)

data class Scorecard(
    val match: Match,
    val innings: List<InningsCard>,
)

enum class PlayerRole { BATTER, BOWLER, ALL_ROUNDER, WICKET_KEEPER, UNKNOWN }

data class SquadPlayer(
    val id: String,
    val name: String,
    val role: PlayerRole,
    val battingStyle: String?,
    val bowlingStyle: String?,
    val imageUrl: String?,
)

data class Squad(
    val team: Team,
    val players: List<SquadPlayer>,
)

/** One delivery for the ball-by-ball tab. */
data class Delivery(
    val inning: Int,
    val over: Int,
    val ball: Int,
    val batter: String,
    val bowler: String,
    val runs: Int,
    val extras: Int,
    val isWicket: Boolean,
    val description: String,
) {
    val label: String get() = "$over.$ball"
}
