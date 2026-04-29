package cz.muni.fi.pb162.betcore.model.account;

import cz.muni.fi.pb162.betcore.model.bet.PlacedBet;

import java.util.ArrayList;
import java.util.List;
import java.util.Collections;


/**
 * Represents a person who places bets on sporting events.
 *
 * @author Sevastian Slavov
 */
public class Bettor {
    private final String name;
    private List<PlacedBet> bets;

    public Bettor(String name) {
        this.bets = new ArrayList<>();
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public List<PlacedBet> getBets() {
        return Collections.unmodifiableList(bets);
    }

    /**
     * Records a placed bet for this bettor.
     *
     * @param bet the placed bet to add
     */
    public void addBet(PlacedBet bet) {
        this.bets.add(bet);
    }

    @Override
    public String toString() {
        return name;
    }
}
