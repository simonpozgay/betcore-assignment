package cz.muni.fi.pb162.betcore.models.bets.betOffer;

import cz.muni.fi.pb162.betcore.models.Event;
import cz.muni.fi.pb162.betcore.models.Participant;
import cz.muni.fi.pb162.betcore.models.RandomUtil;
import cz.muni.fi.pb162.betcore.models.bets.betTypes.PlacementBet.PlacementBet;
import cz.muni.fi.pb162.betcore.models.bets.betTypes.PlacementBet.Enums.PlacementType;

import java.util.List;

/**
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
                            MIN_ODDS + RandomUtil.RANDOM.nextDouble() * ODDS_RANGE);
                }
            }
        }
    }

    @Override
    public String toString() {
        return "Placement: " + super.toString();
    }
}
