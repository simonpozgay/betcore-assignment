package cz.muni.fi.pb162.betcore.models;

import java.util.Collections;
import java.util.Objects;
import java.util.Set;


public class Team extends Participant {
    private final Set<Individual> players;

    public Team(String name, Set<Individual> players) {
        super(name);
        this.players = players;
    }

    public Set<Individual> getPlayers() {
        return Collections.unmodifiableSet(players);
    }

    @Override
    public boolean equals(Object obj) {
        boolean parentEquals = super.equals(obj);
        if (!parentEquals) {
            return false;
        }
        Team team = (Team) obj;
        return players.equals(team.getPlayers());
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), players);
    }
}
