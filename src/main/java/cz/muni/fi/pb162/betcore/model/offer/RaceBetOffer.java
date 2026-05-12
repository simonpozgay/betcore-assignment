package cz.muni.fi.pb162.betcore.model.offer;

import cz.muni.fi.pb162.betcore.model.bet.AbstractBet;
import cz.muni.fi.pb162.betcore.model.bet.race.RaceWithdrawalBet;
import cz.muni.fi.pb162.betcore.model.event.Race;
import cz.muni.fi.pb162.betcore.model.participant.Participant;

import java.util.List;
import java.util.Map;

/**
 * Combines placement and withdrawal bet options for a race.
 *
 * @author Sevastian Slavov
 */
public class RaceBetOffer extends BetOffer {
    private static final double WITHDRAWAL_ODDS = 8.0;

    public RaceBetOffer(Race event) {
        super(event);
        List<Participant> participants = event.getParticipants();
        Map<AbstractBet, Double> placementBets = new PlacementBetOffer(event).getBetOffer();
        getBetOffer().putAll(placementBets);

        for (Participant participant : participants) {
            addBet(new RaceWithdrawalBet(event, participant), WITHDRAWAL_ODDS);
        }
    }

    @Override
    public String toString() {
        return "Race: " + super.toString();
    }
}
