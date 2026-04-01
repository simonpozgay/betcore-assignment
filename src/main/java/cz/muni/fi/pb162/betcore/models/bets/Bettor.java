package cz.muni.fi.pb162.betcore.models.bets;

import java.util.ArrayList;
import java.util.List;
import java.util.Collections;

/**
 *
 * @author Sevastian Slavov
 */
public class Bettor {
    private final String name;
    private List<PlacedBet> bets;

    public Bettor(String name){
        this.bets = new ArrayList<>();
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public List<PlacedBet> getBets(){
        return Collections.unmodifiableList(bets);
    }

    public void setBets(PlacedBet bet) {
        this.bets.add(bet);
    }
    // not sure if this is needed
    public void setBets(List<PlacedBet> bets) {
        this.bets.addAll(bets);
    }
}
