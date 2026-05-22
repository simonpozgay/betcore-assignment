package cz.muni.fi.pb162.betcore.demo;

import cz.muni.fi.pb162.betcore.model.event.GroupTournament;
import cz.muni.fi.pb162.betcore.model.event.Race;
import cz.muni.fi.pb162.betcore.model.participant.Individual;
import cz.muni.fi.pb162.betcore.model.participant.Participant;
import cz.muni.fi.pb162.betcore.model.participant.Team;
import cz.muni.fi.pb162.betcore.service.implementations.SportsManager;
import cz.muni.fi.pb162.betcore.service.interfaces.SportsManagerService;
import cz.muni.fi.pb162.betcore.util.ScoringFormat;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

/**
 * Demo for sports manager interactions: creates events and persists them.
 *
 * @author Šimon Požgay
 */
public class SportsDemo {
    public static void main(String[] args) throws IOException {
        SportsManagerService manager = new SportsManager();

        Team czechia = new Team("Czechia", new HashSet<>());
        Team canada = new Team("Canada", new HashSet<>());
        Team usa = new Team("USA", new HashSet<>());
        Team sweden = new Team("Sweden", new HashSet<>());
        Team finland = new Team("Finland", new HashSet<>());
        Team russia = new Team("Russia", new HashSet<>());
        Team germany = new Team("Germany", new HashSet<>());
        Team switzerland = new Team("Switzerland", new HashSet<>());

        GroupTournament worldCup = new GroupTournament("MS v hokeji",
                new ArrayList<Participant>(List.of(czechia, canada, usa, sweden,
                        finland, russia, germany, switzerland)), true,
                new ScoringFormat(3, 1, 0));

        Individual competitor1 = new Individual("Progres");
        Individual competitor2 = new Individual("Palky");
        Individual competitor3 = new Individual("Smolki");
        Individual competitor4 = new Individual("Loko");
        Individual competitor5 = new Individual("Sevi");

        Race pragueMarathon = new Race("Prazsky maraton",
                new ArrayList<Participant>(List.of(competitor1, competitor2,
                        competitor3, competitor4, competitor5)));


        manager.addEvent(worldCup);
        manager.addEvent(pragueMarathon);
    }
}
