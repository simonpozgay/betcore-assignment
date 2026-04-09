package cz.muni.fi.pb162.betcore.models.bets.betOffer;

import cz.muni.fi.pb162.betcore.models.Event;
import cz.muni.fi.pb162.betcore.models.GroupTournament;
import cz.muni.fi.pb162.betcore.models.Match;
import cz.muni.fi.pb162.betcore.models.bets.betTypes.AbstractBet;

import java.util.Map;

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
