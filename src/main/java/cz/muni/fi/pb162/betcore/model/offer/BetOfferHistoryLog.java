package cz.muni.fi.pb162.betcore.model.offer;

import cz.muni.fi.pb162.betcore.model.event.EventStatus;

import java.util.Set;

/**
 * A snapshot of all bet offers and their odds at a specific point in an event's lifecycle.
 *
 * @author Šimon Požgay
 */
public record BetOfferHistoryLog(int id, EventStatus eventStatus, Set<OfferLog> betOffers) {
}
