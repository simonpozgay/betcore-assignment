package cz.muni.fi.pb162.betcore.models.bets.betTypes.PlacementBet;

import cz.muni.fi.pb162.betcore.models.Event;
import cz.muni.fi.pb162.betcore.models.Participant;
import cz.muni.fi.pb162.betcore.models.bets.betTypes.AbstractBet;
import cz.muni.fi.pb162.betcore.models.bets.betTypes.PlacementBet.Enums.PlacementType;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/**
 *
 * @author Sevastian Slavov
 */


public class PlacementBet extends AbstractBet {
    private final Event event;
    private final Participant participant;
    private final int position;
    private final PlacementType placementType;

    public PlacementBet(Event event, Participant participant, int position, PlacementType placementType){
        this.event = event;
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

    @Override
    public String toString() {
        String label = switch (placementType) {
            case EXACT_PLACE -> participant.getName() + " P" + position;
            case BETTER_THAN -> participant.getName() + " better than P" + position;
            case WORSE_THAN -> participant.getName() + " worse than P" + position;
        };
        return super.toString() + " " + label;
    }

    @Override
    public boolean evaluate() {
        List<Participant> standings = new ArrayList<>(event.getParticipants());
        standings.sort(Comparator.comparingInt(Participant::getScore));
        int actualPosition = standings.indexOf(participant) + 1;

        switch (placementType) {
            case EXACT_PLACE:
                return actualPosition == position;
            case BETTER_THAN:
                return actualPosition < position;
            case WORSE_THAN:
                return actualPosition > position;
            default:
                return false;
        }
    }
}
