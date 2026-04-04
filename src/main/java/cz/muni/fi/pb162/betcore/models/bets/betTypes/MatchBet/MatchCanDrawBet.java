package cz.muni.fi.pb162.betcore.models.bets.betTypes.MatchBet;

import cz.muni.fi.pb162.betcore.models.Match;
import cz.muni.fi.pb162.betcore.models.bets.betTypes.MatchBet.Enums.MatchDrawType;

/**
 *
 * @author Sevastian Slavov
 */
public class MatchCanDrawBet extends MatchBet {
    // if match has allowed draws
    private final MatchDrawType matchDrawType;

    public MatchCanDrawBet(Match match, MatchDrawType matchDrawType){
        super(match);
        this.matchDrawType = matchDrawType;
    }

    public MatchDrawType getMatchDrawType() {
        return matchDrawType;
    }

    @Override
    public boolean evaluate() {
        return matchDrawType == getMatch().getOutcome();
    }
}
