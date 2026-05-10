package cz.muni.fi.pb162.betcore.service.interfaces;

import cz.muni.fi.pb162.betcore.model.account.Bettor;
import cz.muni.fi.pb162.betcore.model.account.BettorBalance;
import cz.muni.fi.pb162.betcore.model.bet.AbstractBet;
import cz.muni.fi.pb162.betcore.model.bet.placement.PlacementBet;
import cz.muni.fi.pb162.betcore.model.bet.placement.PlacementType;
import cz.muni.fi.pb162.betcore.model.bet.race.RaceWithdrawalBet;
import cz.muni.fi.pb162.betcore.model.event.Event;
import cz.muni.fi.pb162.betcore.model.offer.BetOfferHistoryLog;
import cz.muni.fi.pb162.betcore.model.participant.Participant;

import java.util.List;
import java.util.Map;

/**
 * Service for managing bet offers, placing bets, and updating odds.
 *
 * @author Sevastian Slavov
 */
public interface BettingService {

    /**
     * Creates a bet offer for the given event with initial odds.
     *
     * @param event the event to create a bet offer for
     */
    void createBetOffer(Event event);

    /**
     * Returns all currently available bets and their odds for the given event.
     *
     * @param event the event to get offers for
     * @return map of bets to their current odds
     */
    Map<AbstractBet, Double> getCurrentOffers(Event event);

    /**
     * Returns only the bets of a specific type for the given event.
     *
     * @param event  the event to get offers for
     * @param filter the class of bet to filter by
     * @return map of matching bets to their current odds
     */
    Map<AbstractBet, Double> getFilteredOffers(Event event, Class<?> filter);

    /**
     * Places a bet for a bettor on a specific bet option within an event.
     *
     * @param bettor the person placing the bet
     * @param event  the event being bet on
     * @param betId  the ID of the specific bet option
     * @param amount the amount of money wagered
     */
    void placeBet(Bettor bettor, Event event, int betId, int amount);

    /**
     * Updates all odds for the given event and logs the previous odds.
     *
     * @param event the event whose odds should be updated
     */
    void updateEventOdds(Event event);

    /**
     * Updates the odds for a single specific bet within an event.
     *
     * @param event the event containing the bet
     * @param betId the ID of the bet to update
     */
    void updateSpecificOdd(Event event, int betId);

    /**
     * Sets explicit odds for a single specific bet within an event.
     *
     * @param event the event containing the bet
     * @param betId the ID of the bet to update
     * @param odds the new odds value
     */
    void setSpecificOdd(Event event, int betId, double odds);

    /**
     * Finds a placement bet for a participant in an event.
     *
     * @param event the event containing the bet
     * @param participant the participant being bet on
     * @param position the target position
     * @param placementType the way the placement should be evaluated
     * @return matching placement bet, or {@code null} if not found
     */
    PlacementBet findPlacementBet(Event event, Participant participant, int position, PlacementType placementType);

    /**
     * Returns the betting balance of all bettors for one event.
     *
     * @param event the event for which balances should be computed
     * @return map of bettors and their balances
     */
    Map<Bettor, BettorBalance> getBettorBalances(Event event);

    /**
     * Returns the history of odds changes for the given event.
     *
     * @param event the event to get history for
     * @return list of historical offer snapshots in chronological order
     */
    List<BetOfferHistoryLog> getOfferHistory(Event event);

    /**
     * Finds a withdrawal bet for a participant in a race.
     *
     * @param event the race event
     * @param participant the participant being bet on
     * @return matching withdrawal bet, or {@code null} if not found
     */
    RaceWithdrawalBet findWithdrawalBet(Event event, Participant participant);
}
