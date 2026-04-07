package cz.muni.fi.pb162.betcore.services;

import cz.muni.fi.pb162.betcore.models.Event;
import cz.muni.fi.pb162.betcore.models.GroupTournament;
import cz.muni.fi.pb162.betcore.models.Match;
import cz.muni.fi.pb162.betcore.models.RandomUtil;
import cz.muni.fi.pb162.betcore.models.bets.Bettor;
import cz.muni.fi.pb162.betcore.models.bets.PlacedBet;
import cz.muni.fi.pb162.betcore.models.bets.betOffer.BetOffer;
import cz.muni.fi.pb162.betcore.models.bets.betOffer.BetOfferHistoryLog;
import cz.muni.fi.pb162.betcore.models.bets.betOffer.MatchBetOffer;
import cz.muni.fi.pb162.betcore.models.bets.betOffer.OfferLog;
import cz.muni.fi.pb162.betcore.models.bets.betOffer.PlacementBetOffer;
import cz.muni.fi.pb162.betcore.models.bets.betOffer.TournamentBetOffer;
import cz.muni.fi.pb162.betcore.models.bets.betTypes.AbstractBet;

import java.util.HashMap;
import java.util.Map;
import java.util.List;

/**
 * @author Sevastian Slavov
 */
public class Broker {
    private static final double MIN_ODDS = 1.1;
    private static final double ODDS_RANGE = 3.9;
    private HashMap<Event, BetOffer> currentOffers = new HashMap<>();

    public void createBetOffer(Event event) {
        if (event instanceof GroupTournament tournament) {
            currentOffers.put(event, new TournamentBetOffer(tournament));
        } else if (event instanceof Match match) {
            currentOffers.put(event, new MatchBetOffer(match));
        } else {
            currentOffers.put(event, new PlacementBetOffer(event));
        }
    }

    public HashMap<AbstractBet, Double> getCurrentOffers(Event event) {
        return currentOffers.get(event).getBetOffer();
    }

    public List<BetOfferHistoryLog> getOfferHistory(Event event) {
        return currentOffers.get(event).getOfferHistory();
    }
    // random generation would be replaced with actual odds calculation logic
    private double calculateNewOdds(double currentOdds) {
        return MIN_ODDS + RandomUtil.RANDOM.nextDouble() * ODDS_RANGE;
    }

    public void updateEventOdds(Event event) {
        HashMap<AbstractBet, Double> offer = getCurrentOffers(event);
        currentOffers.get(event).logCurrentOffers();

        for (Map.Entry<AbstractBet, Double> entry : offer.entrySet()) {
            entry.setValue(calculateNewOdds(entry.getValue()));
        }
    }

    public void updateSpecificOdd(Event event, int betId) {
        HashMap<AbstractBet, Double> offer = getCurrentOffers(event);
        for (Map.Entry<AbstractBet, Double> entry : offer.entrySet()) {
            if (entry.getKey().getId() == betId) {
                currentOffers.get(event).logCurrentOffers();
                entry.setValue(calculateNewOdds(entry.getValue()));
                break;
            }
        }
    }
//    TODO: handle when it returns -1
    public double getOddsBasedOnId(Event event, int betId)
    {
        HashMap<AbstractBet, Double> offer = getCurrentOffers(event);
        for (Map.Entry<AbstractBet, Double> entry : offer.entrySet()) {
            if (entry.getKey().getId() == betId) {
                return entry.getValue();
            }
        }
        return -1;
    }
//    TODO: handle when it returns null
    public AbstractBet getAbstractBetBasedOnId(Event event, int betId)
    {
        HashMap<AbstractBet, Double> offer = getCurrentOffers(event);
        for (Map.Entry<AbstractBet, Double> entry : offer.entrySet()) {
            if (entry.getKey().getId() == betId) {
                return entry.getKey();
            }
        }
        return null;
    }

    public void placeBet(Bettor bettor, Event event, int betId, int amount) {
        HashMap<AbstractBet, Double> offer = getCurrentOffers(event);
        for (Map.Entry<AbstractBet, Double> entry : offer.entrySet()) {
            if (entry.getKey().getId() == betId) {
                bettor.addBet(new PlacedBet(entry.getValue(), entry.getKey(), amount));
                return;
            }
        }
    }
}
