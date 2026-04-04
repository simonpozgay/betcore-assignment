package cz.muni.fi.pb162.betcore.models.bets.betTypes.MatchBet;

import cz.muni.fi.pb162.betcore.models.Match;
import cz.muni.fi.pb162.betcore.models.bets.betTypes.MatchBet.Enums.MatchNoDrawType;

/**
 *
 * @author Sevastian Slavov
 */
public class MatchCannotDrawBet extends MatchBet {
    // if match has allowed draws
    private final MatchNoDrawType outCome;

    public MatchCannotDrawBet(Match match, MatchNoDrawType outCome){
        super(match);
        this.outCome = outCome;
    }

    public MatchNoDrawType getOutcome() {
        return outCome;
    }

    @Override
    public boolean evaluate() {
        // comparing by name because MatchNoDrawType and MatchDrawType are different enums with shared values
        return outCome.name().equals(getMatch().getOutcome().name());
    }
}
