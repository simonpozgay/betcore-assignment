package cz.muni.fi.pb162.betcore.model.bet.match;

import cz.muni.fi.pb162.betcore.model.event.Match;
import cz.muni.fi.pb162.betcore.model.bet.AbstractBet;

/**
 *
 * @author Sevastian Slavov
 */
public abstract class MatchBet extends AbstractBet {
    private final Match match;

    public MatchBet(Match match){
        this.match = match;
    }

    public Match getMatch() {
        return match;
    }
}
