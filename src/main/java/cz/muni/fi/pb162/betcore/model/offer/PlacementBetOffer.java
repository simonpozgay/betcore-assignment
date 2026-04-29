package cz.muni.fi.pb162.betcore.model.offer;

import cz.muni.fi.pb162.betcore.model.event.Event;
import cz.muni.fi.pb162.betcore.model.participant.Participant;
import cz.muni.fi.pb162.betcore.util.RandomUtil;
import cz.muni.fi.pb162.betcore.model.bet.placement.PlacementBet;
import cz.muni.fi.pb162.betcore.model.bet.placement.PlacementType;

import java.util.List;

/**
 * Generates placement bet options for all participants and positions in an event.
 *
 * @author Sevastian Slavov
 */
public class PlacementBetOffer extends BetOffer {

    // we assume that each bet offer type has different ranges and values for its odds
    private static final double MIN_ODDS = 1.1;
    private static final double ODDS_RANGE = 3.9;

    public PlacementBetOffer(Event event) {
        super(event);
        List<Participant> participants = event.getParticipants();
        int totalParticipants = participants.size();

        for (Participant participant : participants) {
            for (int position = 1; position <= totalParticipants; position++) {
                for (PlacementType type : PlacementType.values()) {
                    addBet(new PlacementBet(event, participant, position, type),
                            Math.round((MIN_ODDS + RandomUtil.RANDOM.nextDouble() * ODDS_RANGE) * 100.0) / 100.0);
                }
            }
        }
    }

    @Override
    public String toString() {
        return "Placement: " + super.toString();
    }
}
