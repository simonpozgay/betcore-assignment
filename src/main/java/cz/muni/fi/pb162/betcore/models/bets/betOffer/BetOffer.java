package cz.muni.fi.pb162.betcore.models.bets.betOffer;

import cz.muni.fi.pb162.betcore.models.Event;
import cz.muni.fi.pb162.betcore.models.bets.betTypes.AbstractBet;

import java.util.HashMap;
import java.util.Map;

/**
 * All the bets for a specific event.
 *
 *
 * @author Sevastian Slavov
 */
public abstract class BetOffer {
    private final Event event;
    private HashMap<AbstractBet, Double> betOffer;

//    private HashMap<BetOption, Double> historicOffer;

    public BetOffer(Event event){
        this.event = event;
        this.betOffer = new HashMap<AbstractBet, Double>();
    }

    public HashMap<AbstractBet, Double> getBetOffer() {
        return betOffer;
    }

    public void addBet(AbstractBet option, double odds) {
        betOffer.put(option, odds);
    }

}