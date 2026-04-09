package cz.muni.fi.pb162.betcore.model.offer;

import cz.muni.fi.pb162.betcore.model.bet.AbstractBet;

/**
 * A single bet-odds pair recorded as part of an offer history snapshot.
 *
 * @author Šimon Požgay
 */
public record OfferLog(AbstractBet bet, Double odds) {
    @Override
    public String toString() {
        return String.format("%s  Odds: %.2f", bet, odds);
    }
}
