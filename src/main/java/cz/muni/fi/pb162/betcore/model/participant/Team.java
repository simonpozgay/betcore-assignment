package cz.muni.fi.pb162.betcore.model.participant;

import java.util.Collections;
import java.util.Objects;
import java.util.Set;


/**
 * A participant composed of multiple individual players.
 *
 * @author Šimon Požgay
 */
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
        if (this == obj) {
            return true;
        }
        if (!super.equals(obj) || !(obj instanceof Team team)) {
            return false;
        }
        return players.equals(team.getPlayers());
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), players);
    }
}
