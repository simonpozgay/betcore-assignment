package cz.muni.fi.pb162.betcore.model.offer;

import cz.muni.fi.pb162.betcore.model.bet.AbstractBet;

public record OfferLog(AbstractBet bet, Double odds) {
    @Override
    public String toString() {
        return String.format("%s  Odds: %.2f", bet, odds);
    }
}
