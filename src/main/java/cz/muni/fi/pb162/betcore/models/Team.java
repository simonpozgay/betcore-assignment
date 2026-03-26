package cz.muni.fi.pb162.betcore.models;

import java.util.Collections;
import java.util.List;


public class Team extends Participant {
    private final List<Individual> players;

    public Team(String name, List<Individual> players) {
        super(name);
        this.players = players;
    }

    public List<Individual> getPlayers() {
        return Collections.unmodifiableList(players);
    }
}
