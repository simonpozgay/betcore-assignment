package cz.muni.fi.pb162.betcore.services;

import cz.muni.fi.pb162.betcore.models.Event;
import cz.muni.fi.pb162.betcore.models.Match;
import cz.muni.fi.pb162.betcore.models.bets.betOffer.BetOffer;
import cz.muni.fi.pb162.betcore.models.bets.betOffer.MatchBetOffer;
import cz.muni.fi.pb162.betcore.models.bets.betOffer.PlacementBetOffer;
import cz.muni.fi.pb162.betcore.models.bets.betTypes.AbstractBet;

import java.util.HashMap;

/**
 * @author Sevastian Slavov
 */
public class Broker {

    private HashMap<Event, BetOffer> currentOffers = new HashMap<>();

    public void createBetOffer(Event event) {
        if (event instanceof Match match) {
            currentOffers.put(event, new MatchBetOffer(match));
        } else {
            currentOffers.put(event, new PlacementBetOffer(event));
        }
    }

    public HashMap<AbstractBet, Double> getCurrentOffers(Event event) {
        return currentOffers.get(event).getBetOffer();
    }
}
