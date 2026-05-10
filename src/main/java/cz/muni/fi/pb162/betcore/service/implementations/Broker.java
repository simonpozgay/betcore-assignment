package cz.muni.fi.pb162.betcore.service.implementations;

import cz.muni.fi.pb162.betcore.model.event.Event;
import cz.muni.fi.pb162.betcore.model.event.GroupTournament;
import cz.muni.fi.pb162.betcore.model.event.Match;
import cz.muni.fi.pb162.betcore.service.interfaces.BettingService;
import cz.muni.fi.pb162.betcore.util.RandomUtil;
import cz.muni.fi.pb162.betcore.model.account.Bettor;
import cz.muni.fi.pb162.betcore.model.bet.PlacedBet;
import cz.muni.fi.pb162.betcore.model.offer.BetOffer;
import cz.muni.fi.pb162.betcore.model.offer.BetOfferHistoryLog;
import cz.muni.fi.pb162.betcore.model.offer.MatchBetOffer;
import cz.muni.fi.pb162.betcore.model.offer.PlacementBetOffer;
import cz.muni.fi.pb162.betcore.model.offer.TournamentBetOffer;
import cz.muni.fi.pb162.betcore.model.bet.AbstractBet;

import java.util.HashMap;
import java.util.Map;
import java.util.List;

/**
 * Implementation of {@link BettingService} that manages bet offers, odds updates, and bet placement.
 *
 * @author Sevastian Slavov
 */
public class Broker implements BettingService {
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

    public Map<AbstractBet, Double> getCurrentOffers(Event event) {
        return currentOffers.get(event).getBetOffer();
    }

    public List<BetOfferHistoryLog> getOfferHistory(Event event) {
        return currentOffers.get(event).getOfferHistory();
    }

    // random generation would be replaced with actual odds calculation logic
    private double calculateNewOdds(double currentOdds) {
        return MIN_ODDS + RandomUtil.RANDOM.nextDouble() * ODDS_RANGE;
    }

    public Map<AbstractBet, Double> getFilteredOffers(Event event, Class<?> filter) {
        Map<AbstractBet, Double> result = new HashMap<>();
        for (Map.Entry<AbstractBet, Double> bet : getCurrentOffers(event).entrySet()) {
            if (bet.getKey().getClass() == filter) {
                result.put(bet.getKey(), bet.getValue());
            }
        }
        return result;
    }

    public void updateEventOdds(Event event) {
        Map<AbstractBet, Double> offer = getCurrentOffers(event);
        currentOffers.get(event).logCurrentOffers();

        for (Map.Entry<AbstractBet, Double> entry : offer.entrySet()) {
            entry.setValue(calculateNewOdds(entry.getValue()));
        }
    }

    public void updateSpecificOdd(Event event, int betId) {
        Map<AbstractBet, Double> offer = getCurrentOffers(event);
        for (Map.Entry<AbstractBet, Double> entry : offer.entrySet()) {
            if (entry.getKey().getId() == betId) {
                currentOffers.get(event).logCurrentOffers();
                entry.setValue(calculateNewOdds(entry.getValue()));
                break;
            }
        }
    }

    /**
     * Finds the current odds for a specific bet within an event.
     *
     * @param event the event containing the bet
     * @param betId the ID of the bet
     * @return the current odds, or {@code -1} if the bet was not found
     */
    public double getOddsBasedOnId(Event event, int betId) {
        Map<AbstractBet, Double> offer = getCurrentOffers(event);
        for (Map.Entry<AbstractBet, Double> entry : offer.entrySet()) {
            if (entry.getKey().getId() == betId) {
                return entry.getValue();
            }
        }
        return -1;
    }

    /**
     * Finds a bet by its ID within an event's offers.
     *
     * @param event the event containing the bet
     * @param betId the ID of the bet
     * @return the matching bet, or {@code null} if not found
     */
    public AbstractBet getAbstractBetBasedOnId(Event event, int betId) {
        Map<AbstractBet, Double> offer = getCurrentOffers(event);
        for (Map.Entry<AbstractBet, Double> entry : offer.entrySet()) {
            if (entry.getKey().getId() == betId) {
                return entry.getKey();
            }
        }
        return null;
    }

    public void placeBet(Bettor bettor, Event event, int betId, int amount) {
        Map<AbstractBet, Double> offer = getCurrentOffers(event);
        for (Map.Entry<AbstractBet, Double> entry : offer.entrySet()) {
            if (entry.getKey().getId() == betId) {
                bettor.addBet(new PlacedBet(entry.getValue(), entry.getKey(), amount));
                return;
            }
        }
    }
}
