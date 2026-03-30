package cz.muni.fi.pb162.betcore.models;

import java.util.List;
import java.util.Collections;


public class Race extends Event{
    public Race(String name, List<Participant> participants) {
        super(name, participants);
    }

    public void getResults() {
        Collections.shuffle(participants, RandomUtil.RANDOM);
        for (int index = 0; index < participants.size(); ++index) {
            participants.get(index).addScore(participants.size() - index);
        }
        setStatus(EventStatus.FINISHED);
    }
}
