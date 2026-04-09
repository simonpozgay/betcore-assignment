package cz.muni.fi.pb162.betcore.models.bets.betOffer;

import cz.muni.fi.pb162.betcore.models.Event;
import cz.muni.fi.pb162.betcore.models.bets.betTypes.AbstractBet;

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
        return event.getName() + " (" + betOffer.size() + " bets)";
    }

    public void addBet(AbstractBet option, double odds) {
        betOffer.put(option, odds);
    }

    public List<BetOfferHistoryLog> getOfferHistory() {
        return offerHistory;
    }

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