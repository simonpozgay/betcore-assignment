package cz.muni.fi.pb162.betcore.service.interfaces;

import cz.muni.fi.pb162.betcore.model.event.GroupTournament;
import cz.muni.fi.pb162.betcore.model.event.Match;
import cz.muni.fi.pb162.betcore.model.event.Race;

public interface SimulationService {
    void SimulateResults(Match event);
    void SimulateResults(Race event, boolean keepOrder);
    void SimulateResults(GroupTournament event);
}
