package cz.muni.fi.pb162.betcore.models.bets.betTypes.MatchBet;

import cz.muni.fi.pb162.betcore.models.Match;
import cz.muni.fi.pb162.betcore.models.bets.betTypes.MatchBet.Enums.TwoWayType;

/**
 *
 * @author Sevastian Slavov
 */
public class MatchTwoWayBet extends MatchBet {
    private final TwoWayType outCome;

    public MatchTwoWayBet(Match match, TwoWayType outCome){
        super(match);
        this.outCome = outCome;
    }

    public TwoWayType getOutcome() {
        return outCome;
    }

    @Override
    public boolean evaluate() {
        // comparing by name because TwoWayType and ThreeWayType are different enums with shared values
        return outCome.name().equals(getMatch().getOutcome().name());
    }
}
