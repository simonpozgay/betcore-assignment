package cz.muni.fi.pb162.betcore.models;

import java.util.List;


public class Match extends Event{
    private final boolean allowsDraw;

    public Match(String name, List<Participant> participants, boolean allowsDraw) {
        super(name, participants);
        this.allowsDraw = allowsDraw;
    }

    public boolean allowsDraw() {
        return allowsDraw;
    }
}
