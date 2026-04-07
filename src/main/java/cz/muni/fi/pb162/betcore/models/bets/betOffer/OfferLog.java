package cz.muni.fi.pb162.betcore.models.bets.betOffer;

import cz.muni.fi.pb162.betcore.models.bets.betTypes.AbstractBet;

public record OfferLog(AbstractBet bet, Double odds) {}
