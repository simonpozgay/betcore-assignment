package cz.muni.fi.pb162.betcore.models.bets.betOffer;

import cz.muni.fi.pb162.betcore.models.Match;
import cz.muni.fi.pb162.betcore.models.RandomUtil;
import cz.muni.fi.pb162.betcore.models.bets.betTypes.MatchBet.MatchThreeWayBet;
import cz.muni.fi.pb162.betcore.models.bets.betTypes.MatchBet.MatchTwoWayBet;
import cz.muni.fi.pb162.betcore.models.bets.betTypes.MatchBet.Enums.ThreeWayType;
import cz.muni.fi.pb162.betcore.models.bets.betTypes.MatchBet.Enums.TwoWayType;

/**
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
                addBet(new MatchThreeWayBet(match, type), MIN_ODDS + RandomUtil.RANDOM.nextDouble() * ODDS_RANGE);
            }
        } else {
            for (TwoWayType type : TwoWayType.values()) {
                addBet(new MatchTwoWayBet(match, type), MIN_ODDS + RandomUtil.RANDOM.nextDouble() * ODDS_RANGE);
            }
        }
    }

    @Override
    public String toString() {
        return "Match: " + super.toString();
    }
}
