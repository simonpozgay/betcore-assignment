package cz.muni.fi.pb162.betcore.model.bet.match;

import cz.muni.fi.pb162.betcore.model.event.Match;

/**
 * A match bet with three possible outcomes: home win, away win, or draw.
 *
 * @author Sevastian Slavov
 */
public class MatchThreeWayBet extends MatchBet {
    private final ThreeWayType threeWayType;

    public MatchThreeWayBet(Match match, ThreeWayType threeWayType) {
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
        Match match = getMatch();

        String outcome = switch (threeWayType) {
            case HOME_WIN -> match + ": " + homeParticipant + " WIN";
            case AWAY_WIN -> match + ": " + awayParticipant + " WIN";
            case DRAW -> match + ": DRAW";
        };
        return super.toString() + " " + outcome;
    }
}
