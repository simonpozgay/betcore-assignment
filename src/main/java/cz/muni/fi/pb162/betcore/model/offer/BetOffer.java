package cz.muni.fi.pb162.betcore.model.offer;

import cz.muni.fi.pb162.betcore.model.event.Event;
import cz.muni.fi.pb162.betcore.model.bet.AbstractBet;

import java.util.*;

/**
 * All the bets for a specific event.
 *
 *
 * @author Sevastian Slavov
 */
public abstract class BetOffer {
    private final Event event;
    private HashMap<AbstractBet, Double> betOffer;

    private List<BetOfferHistoryLog> offerHistory;
    private int historyId;

    public BetOffer(Event event){
        this.event = event;
        this.betOffer = new HashMap<AbstractBet, Double>();
        this.offerHistory = new ArrayList<>();
        this.historyId = 1;
    }

    public HashMap<AbstractBet, Double> getBetOffer() {
        return betOffer;
    }

    protected Event getEvent() {
        return event;
    }

    @Override
    public String toString() {
        return event.getName() + " (" + betOffer.size() + " available bets)";
    }

    /**
     * Adds a bet option with its initial odds to this offer.
     *
     * @param option the bet to add
     * @param odds the initial odds for this bet
     */
    public void addBet(AbstractBet option, double odds) {
        betOffer.put(option, odds);
    }

    public List<BetOfferHistoryLog> getOfferHistory() {
        return offerHistory;
    }

    /**
     * Saves a snapshot of the current bet offers and odds to the history log.
     */
    public void logCurrentOffers() {
        offerHistory.add(new BetOfferHistoryLog(historyId++, event.getStatus(), getOfferLogs()));
    }

    private Set<OfferLog> getOfferLogs() {
        Set<OfferLog> offerLogs = new HashSet<>();
        for (Map.Entry<AbstractBet, Double> entry : betOffer.entrySet()) {
            offerLogs.add(new OfferLog(entry.getKey(), entry.getValue()));
        }
        return offerLogs;
    }
}