package cz.muni.fi.pb162.betcore.service;

import cz.muni.fi.pb162.betcore.model.account.Bettor;
import cz.muni.fi.pb162.betcore.model.event.Event;
import cz.muni.fi.pb162.betcore.model.offer.BetOfferHistoryLog;

import java.util.List;

public interface BettingService {
    void createBetOffer(Event event);
    void placeBet(Bettor bettor, Event event, int betId, int amount);
    void updateEventOdds(Event event);
    void updateSpecificOdd(Event event, int betId);
    List<BetOfferHistoryLog> getOfferHistory(Event event);
}
