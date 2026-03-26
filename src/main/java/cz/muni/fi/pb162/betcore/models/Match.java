package cz.muni.fi.pb162.betcore.models;

import java.util.ArrayList;
import java.util.List;


public class Match extends Event{
    private final boolean allowsDraw;

    public Match(Participant participant1, Participant participant2, boolean allowsDraw) {
        String matchName = participant1.getName() + "vs." + participant2.getName();
        List<Participant> participantList = new ArrayList<Participant>(List.of(participant1, participant2));
        super(matchName, participantList);
        this.allowsDraw = allowsDraw;
    }

    public boolean allowsDraw() {
        return allowsDraw;
    }
}
