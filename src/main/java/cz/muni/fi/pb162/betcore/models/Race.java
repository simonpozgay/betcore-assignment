package cz.muni.fi.pb162.betcore.models;

import java.util.List;


public class Race extends Event{
    public Race(String name, List<Participant> participants) {
        super(name, participants);
    }
}
