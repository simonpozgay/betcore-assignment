package cz.muni.fi.pb162.betcore.model.offer;

import cz.muni.fi.pb162.betcore.model.event.EventStatus;

import java.util.Set;

public record BetOfferHistoryLog(int id, EventStatus eventStatus, Set<OfferLog> betOffers) {}
