package cz.muni.fi.pb162.betcore.models.bets.betTypes.PlacementBet;

import cz.muni.fi.pb162.betcore.models.bets.betTypes.AbstractBet;
import cz.muni.fi.pb162.betcore.models.bets.betTypes.PlacementBet.Enums.PlacementType;
import cz.muni.fi.pb162.betcore.models.Participant;

/**
 *
 * @author Sevastian Slavov
 */


public class PlacementBet extends AbstractBet {
    private final Participant participant;
    private final int position;
    private final PlacementType placementType;

    public PlacementBet(Participant participant, int position, PlacementType placementType){
        this.participant = participant;
        this.position = position;
        this.placementType = placementType;
    }

    public Participant getParticipant() {
        return participant;
    }

    public int getPosition() {
        return position;
    }

    public PlacementType getPlacementType() {
        return placementType;
    }
}
