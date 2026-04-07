package cz.muni.fi.pb162.betcore.models.bets.betOffer;

import cz.muni.fi.pb162.betcore.models.EventStatus;
import cz.muni.fi.pb162.betcore.models.bets.betTypes.AbstractBet;

import java.util.Map;
import java.util.Set;

public record BetOfferHistoryLog(int id, EventStatus eventStatus, Set<OfferLog> betOffers) {}
