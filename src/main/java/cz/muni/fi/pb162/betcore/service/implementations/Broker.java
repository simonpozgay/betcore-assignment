package cz.muni.fi.pb162.betcore.service.implementations;

import cz.muni.fi.pb162.betcore.model.account.BettorBalance;
import cz.muni.fi.pb162.betcore.model.event.Event;
import cz.muni.fi.pb162.betcore.model.event.GroupTournament;
import cz.muni.fi.pb162.betcore.model.event.Match;
import cz.muni.fi.pb162.betcore.model.event.Race;
import cz.muni.fi.pb162.betcore.service.interfaces.BettingService;
import cz.muni.fi.pb162.betcore.util.RandomUtil;
import cz.muni.fi.pb162.betcore.model.account.Bettor;
import cz.muni.fi.pb162.betcore.model.bet.PlacedBet;
import cz.muni.fi.pb162.betcore.model.bet.placement.PlacementBet;
import cz.muni.fi.pb162.betcore.model.bet.placement.PlacementType;
import cz.muni.fi.pb162.betcore.model.offer.BetOffer;
import cz.muni.fi.pb162.betcore.model.offer.BetOfferHistoryLog;
import cz.muni.fi.pb162.betcore.model.offer.MatchBetOffer;
import cz.muni.fi.pb162.betcore.model.offer.PlacementBetOffer;
import cz.muni.fi.pb162.betcore.model.bet.race.RaceWithdrawalBet;
import cz.muni.fi.pb162.betcore.model.offer.RaceBetOffer;
import cz.muni.fi.pb162.betcore.model.offer.TournamentBetOffer;
import cz.muni.fi.pb162.betcore.model.bet.AbstractBet;
import cz.muni.fi.pb162.betcore.model.participant.Participant;

import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.List;
import java.util.Set;

/**
 * Implementation of {@link BettingService} that manages bet offers, odds updates, and bet placement.
 *
 * @author Sevastian Slavov
 */
public class Broker implements BettingService {
    private static final double MIN_ODDS = 1.1;
    private static final double ODDS_RANGE = 3.9;
    private final Map<Event, BetOffer> currentOffers = new HashMap<>();
    private final Set<Bettor> bettors = new LinkedHashSet<>();

    public void createBetOffer(Event event) {
        if (event instanceof GroupTournament tournament) {
            currentOffers.put(event, new TournamentBetOffer(tournament));
        } else if (event instanceof Match match) {
            currentOffers.put(event, new MatchBetOffer(match));
        } else if (event instanceof Race race) {
            currentOffers.put(event, new RaceBetOffer(race));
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
        Map<AbstractBet, Double> offer = getCurrentOffers(event);
        for (Map.Entry<AbstractBet, Double> bet : offer.entrySet()) {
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

    public void setSpecificOdd(Event event, int betId, double odds) {
        Map<AbstractBet, Double> offer = getCurrentOffers(event);
        for (Map.Entry<AbstractBet, Double> entry : offer.entrySet()) {
            if (entry.getKey().getId() == betId) {
                currentOffers.get(event).logCurrentOffers();
                entry.setValue(odds);
                break;
            }
        }
    }

    public RaceWithdrawalBet findWithdrawalBet(Event event, Participant participant) {
        Map<AbstractBet, Double> offer = getCurrentOffers(event);
        for (Map.Entry<AbstractBet, Double> entry : offer.entrySet()) {
            if (entry.getKey() instanceof RaceWithdrawalBet withdrawalBet
                    && withdrawalBet.getParticipant() == participant) {
                return withdrawalBet;
            }
        }
        return null;
    }

    public PlacementBet findPlacementBet(Event event, Participant participant,
                                         int position, PlacementType placementType) {
        Map<AbstractBet, Double> offer = getCurrentOffers(event);
        for (Map.Entry<AbstractBet, Double> entry : offer.entrySet()) {
            if (entry.getKey() instanceof PlacementBet placementBet
                    && placementBet.getParticipant().equals(participant)
                    && placementBet.getPosition() == position
                    && placementBet.getPlacementType() == placementType) {
                return placementBet;
            }
        }
        return null;
    }

    public Map<Bettor, BettorBalance> getBettorBalances(Event event) {
        Map<Bettor, BettorBalance> balances = new HashMap<>();

        for (Bettor bettor : bettors) {
            int wagered = 0;
            double payout = 0;

            for (PlacedBet placedBet : bettor.getBets()) {
                if (belongsToEvent(placedBet, event)) {
                    wagered += placedBet.getAmount();
                    payout += placedBet.getPayout();
                }
            }

            if (wagered > 0) {
                balances.put(bettor, new BettorBalance(wagered, Math.round(payout * 100.0) / 100.0));
            }
        }

        return balances;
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
                bettors.add(bettor);
                return;
            }
        }
    }

    private boolean belongsToEvent(PlacedBet placedBet, Event event) {
        return getCurrentOffers(event).containsKey(placedBet.getBet());
    }
}
