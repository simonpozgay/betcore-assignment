package cz.muni.fi.pb162.betcore.model.offer;

import cz.muni.fi.pb162.betcore.model.event.GroupTournament;
import cz.muni.fi.pb162.betcore.model.event.Match;
import cz.muni.fi.pb162.betcore.model.bet.AbstractBet;

import java.util.Map;

/**
 * Combines placement and match bet options for a group tournament.
 *
 * @author Šimon Požgay
 */
public class TournamentBetOffer extends BetOffer {
    public TournamentBetOffer(GroupTournament event) {
        super(event);
        Map<AbstractBet, Double> placementBets = new PlacementBetOffer(event).getBetOffer();
        getBetOffer().putAll(placementBets);

        for (Match match : event.getAllMatches()) {
            Map<AbstractBet, Double> matchBets = new MatchBetOffer(match).getBetOffer();
            getBetOffer().putAll(matchBets);
        }
    }

    @Override
    public String toString() {
        return "Tournament: " + super.toString();
    }
}
