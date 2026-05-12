package cz.muni.fi.pb162.betcore.service.implementations;

import cz.muni.fi.pb162.betcore.model.event.EventStatus;
import cz.muni.fi.pb162.betcore.model.event.GroupTournament;
import cz.muni.fi.pb162.betcore.model.event.Match;
import cz.muni.fi.pb162.betcore.model.event.Race;
import cz.muni.fi.pb162.betcore.model.participant.Participant;
import cz.muni.fi.pb162.betcore.service.interfaces.SimulationService;
import cz.muni.fi.pb162.betcore.util.RandomUtil;

import java.util.*;

/**
 * Simulates event results using random number generation.
 *
 * @author Šimon Požgay
 */
public class RandomResultsSimulation implements SimulationService {

    @Override
    public void simulateResults(Match event) {
        int winner = RandomUtil.RANDOM.nextInt(event.allowsDraw() ? 0 : 1, 3);
        int firstAdd, secondAdd;
        if (winner == 0) {
            firstAdd = event.getScoringFormat().drawScore();
            secondAdd = firstAdd;
        } else {
            firstAdd = winner == 1 ? event.getScoringFormat().winScore() :
                                     event.getScoringFormat().lossScore();
            secondAdd = winner == 2 ? event.getScoringFormat().winScore() :
                                      event.getScoringFormat().lossScore();
        }

        event.getParticipants().getFirst().addScore(firstAdd);
        event.getParticipants().get(1).addScore(secondAdd);

        event.setStatus(EventStatus.FINISHED);
    }

    @Override
    public void simulateResults(Race event, boolean keepOrder) {
        List<Participant> participantsCopy = new ArrayList<>(event.getParticipants());
        if (!keepOrder) {
            Collections.shuffle(participantsCopy, RandomUtil.RANDOM);
        }
        for (int index = 0; index < event.getParticipants().size(); ++index) {
            participantsCopy.get(index).addScore(event.getParticipants().size() - index);
        }
        event.sortParticipants();
        event.setStatus(EventStatus.FINISHED);
    }

    @Override
    public void simulateResults(GroupTournament event) {
        for (Match match : event.getAllMatches()) {
            simulateResults(match);
        }
        event.sortParticipants();
        event.setStatus(EventStatus.FINISHED);
    }
}
