package cz.muni.fi.pb162.betcore.model.event;

import cz.muni.fi.pb162.betcore.model.participant.Participant;
import cz.muni.fi.pb162.betcore.util.RandomUtil;

import java.util.List;
import java.util.Collections;


/**
 * A multi-participant event where all participants are ranked by finishing order.
 *
 * @author Šimon Požgay
 */
public class Race extends Event {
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
