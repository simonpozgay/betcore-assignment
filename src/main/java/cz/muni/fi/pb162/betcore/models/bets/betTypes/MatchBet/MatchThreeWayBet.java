package cz.muni.fi.pb162.betcore.models.bets.betTypes.MatchBet;

import cz.muni.fi.pb162.betcore.models.Match;
import cz.muni.fi.pb162.betcore.models.bets.betTypes.MatchBet.Enums.ThreeWayType;

/**
 *
 * @author Sevastian Slavov
 */
public class MatchThreeWayBet extends MatchBet {
    private final ThreeWayType threeWayType;

    public MatchThreeWayBet(Match match, ThreeWayType threeWayType){
        super(match);
        this.threeWayType = threeWayType;
    }

    public ThreeWayType getThreeWayType() {
        return threeWayType;
    }

    @Override
    public boolean evaluate() {
        return threeWayType == getMatch().getOutcome();
    }

    @Override
    public String toString() {
        String outcome = switch (threeWayType) {
            case HOME_WIN -> getMatch().getParticipants().get(0).getName() + " WIN";
            case AWAY_WIN -> getMatch().getParticipants().get(1).getName() + " WIN";
            case DRAW -> "DRAW";
        };
        return super.toString() + " " + outcome;
    }
}
