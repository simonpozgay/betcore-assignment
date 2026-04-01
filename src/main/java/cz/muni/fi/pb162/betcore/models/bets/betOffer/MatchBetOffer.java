package cz.muni.fi.pb162.betcore.models.bets.betOffer;

import cz.muni.fi.pb162.betcore.models.Match;
import cz.muni.fi.pb162.betcore.models.RandomUtil;
import cz.muni.fi.pb162.betcore.models.bets.betTypes.MatchBet.MatchCanDrawBet;
import cz.muni.fi.pb162.betcore.models.bets.betTypes.MatchBet.MatchCannotDrawBet;
import cz.muni.fi.pb162.betcore.models.bets.betTypes.MatchBet.Enums.MatchDrawType;
import cz.muni.fi.pb162.betcore.models.bets.betTypes.MatchBet.Enums.MatchNoDrawType;

/**
 * @author Sevastian Slavov
 */
public class MatchBetOffer extends BetOffer {

    private static final double MIN_ODDS = 1.1;
    private static final double ODDS_RANGE = 3.9;

    public MatchBetOffer(Match match) {
        super(match);
        if (match.allowsDraw()) {
            for (MatchDrawType type : MatchDrawType.values()) {
                addBet(new MatchCanDrawBet(match, type), MIN_ODDS + RandomUtil.RANDOM.nextDouble() * ODDS_RANGE);
            }
        } else {
            for (MatchNoDrawType type : MatchNoDrawType.values()) {
                addBet(new MatchCannotDrawBet(match, type), MIN_ODDS + RandomUtil.RANDOM.nextDouble() * ODDS_RANGE);
            }
        }
    }
}
