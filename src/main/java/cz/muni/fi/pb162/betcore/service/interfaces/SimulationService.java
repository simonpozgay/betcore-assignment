package cz.muni.fi.pb162.betcore.service.interfaces;

import cz.muni.fi.pb162.betcore.model.event.GroupTournament;
import cz.muni.fi.pb162.betcore.model.event.Match;
import cz.muni.fi.pb162.betcore.model.event.Race;

/**
 * Service for simulating the results of sporting events.
 *
 * @author Šimon Požgay
 */
public interface SimulationService {

    /**
     * Simulates the outcome of a match, updating both participants' scores.
     *
     * @param event the match to simulate
     */
    void simulateResults(Match event);

    /**
     * Simulates the outcome of a race, assigning scores to all participants.
     *
     * @param event     the race to simulate
     * @param keepOrder if {@code true}, preserves the current participant order instead of shuffling
     */
    void simulateResults(Race event, boolean keepOrder);

    /**
     * Simulates all matches in a group tournament and determines final standings.
     *
     * @param event the tournament to simulate
     */
    void simulateResults(GroupTournament event);
}
