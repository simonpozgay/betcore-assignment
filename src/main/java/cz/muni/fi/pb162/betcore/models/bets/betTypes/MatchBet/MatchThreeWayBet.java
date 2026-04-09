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
        String homeParticipant = getMatch().getParticipants().get(0).getName();
        String awayParticipant = getMatch().getParticipants().get(1).getName();

        String outcome = switch (threeWayType) {
            case HOME_WIN -> homeParticipant + " WIN";
            case AWAY_WIN -> awayParticipant + " WIN";
            case DRAW -> getMatch() + " DRAW";
        };
        return super.toString() + " " + outcome;
    }
}
