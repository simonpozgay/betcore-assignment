package cz.muni.fi.pb162.betcore.models.bets.betTypes.MatchBet;

import cz.muni.fi.pb162.betcore.models.Match;
import cz.muni.fi.pb162.betcore.models.bets.betTypes.AbstractBet;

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
