package com.stroexd.hsdecktracker.core.tracker

import com.stroexd.hsdecktracker.core.deck.Deck
import com.stroexd.hsdecktracker.core.stats.MatchRecord

object DeckIdentifier {
    data class Score(val deck: Deck, val matched: Int, val unmatched: Int)

    fun score(deck: Deck, seen: List<List<Int>>): Score {
        val remaining = deck.cards.toMutableMap()
        var matched = 0
        var unmatched = 0
        for (candidates in seen) {
            val id = candidates.firstOrNull { (remaining[it] ?: 0) > 0 }
            if (id != null) {
                remaining[id] = remaining.getValue(id) - 1
                matched++
            } else {
                unmatched++
            }
        }
        return Score(deck, matched, unmatched)
    }

    /** Close decks often match equally well: the one played last is the best guess. */
    fun byLastPlayed(decks: List<Deck>, matches: List<MatchRecord>): List<Deck> {
        val lastPlayed = matches.groupBy { it.deckId }.mapValues { (_, games) -> games.maxOf { it.timestamp } }
        return decks.sortedWith(compareByDescending<Deck> { lastPlayed[it.id] ?: 0L }.thenByDescending { it.updatedAt })
    }

    fun identify(seen: List<List<Int>>, candidates: List<Deck>, minMatches: Int = 2): Deck? {
        if (seen.size < minMatches) return null
        val best = candidates
            .map { score(it, seen) }
            .filter { it.matched >= minMatches && it.matched * 10 >= seen.size * 6 }
            .sortedWith(compareByDescending<Score> { it.matched }.thenBy { it.unmatched })
            .firstOrNull()
        return best?.deck
    }
}
