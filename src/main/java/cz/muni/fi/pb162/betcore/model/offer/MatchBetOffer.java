package cz.muni.fi.pb162.betcore.model.offer;

import cz.muni.fi.pb162.betcore.model.event.Match;
import cz.muni.fi.pb162.betcore.util.RandomUtil;
import cz.muni.fi.pb162.betcore.model.bet.match.MatchThreeWayBet;
import cz.muni.fi.pb162.betcore.model.bet.match.MatchTwoWayBet;
import cz.muni.fi.pb162.betcore.model.bet.match.ThreeWayType;
import cz.muni.fi.pb162.betcore.model.bet.match.TwoWayType;

/**
 * Generates bet options for a single match (two-way or three-way depending on draw rules).
 *
 * @author Sevastian Slavov
 */
public class MatchBetOffer extends BetOffer {

    // we assume that each bet offer type has different ranges and values for its odds
    private static final double MIN_ODDS = 1.1;
    private static final double ODDS_RANGE = 3.9;

    public MatchBetOffer(Match match) {
        super(match);
        if (match.allowsDraw()) {
            for (ThreeWayType type : ThreeWayType.values()) {
                addBet(new MatchThreeWayBet(match, type), Math.round((MIN_ODDS + RandomUtil.RANDOM.nextDouble() * ODDS_RANGE) * 100.0) / 100.0);
            }
        } else {
            for (TwoWayType type : TwoWayType.values()) {
                addBet(new MatchTwoWayBet(match, type), Math.round((MIN_ODDS + RandomUtil.RANDOM.nextDouble() * ODDS_RANGE) * 100.0) / 100.0);
            }
        }
    }

    @Override
    public String toString() {
        return "Match: " + super.toString();
    }
}
