package cz.muni.fi.pb162.betcore;

import cz.muni.fi.pb162.betcore.model.bet.Bet;
import cz.muni.fi.pb162.betcore.model.bet.placement.PlacementBet;
import cz.muni.fi.pb162.betcore.model.event.EventStatus;
import cz.muni.fi.pb162.betcore.model.event.GroupTournament;
import cz.muni.fi.pb162.betcore.model.participant.Individual;
import cz.muni.fi.pb162.betcore.model.event.Match;
import cz.muni.fi.pb162.betcore.model.event.Race;
import cz.muni.fi.pb162.betcore.model.participant.Participant;
import cz.muni.fi.pb162.betcore.service.BettingService;
import cz.muni.fi.pb162.betcore.service.RandomResultsSimulation;
import cz.muni.fi.pb162.betcore.service.SimulationService;
import cz.muni.fi.pb162.betcore.util.ScoringFormat;
import cz.muni.fi.pb162.betcore.model.participant.Team;
import cz.muni.fi.pb162.betcore.model.offer.BetOfferHistoryLog;
import cz.muni.fi.pb162.betcore.model.bet.AbstractBet;
import cz.muni.fi.pb162.betcore.service.Broker;
import cz.muni.fi.pb162.betcore.model.account.Bettor;
import cz.muni.fi.pb162.betcore.model.bet.PlacedBet;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        BettingService broker = new Broker();
        SimulationService simulator = new RandomResultsSimulation();

        Team czechia = new Team("Czechia", new HashSet<>());
        Team canada = new Team("Canada", new HashSet<>());
        Team usa = new Team("USA", new HashSet<>());
        Team sweden = new Team("Sweden", new HashSet<>());
        Team finland = new Team("Finland", new HashSet<>());
        Team russia = new Team("Russia", new HashSet<>());
        Team germany = new Team("Germany", new HashSet<>());
        Team switzerland = new Team("Switzerland", new HashSet<>());

        Bettor bettor1 = new Bettor("Sepi");
        Bettor bettor2 = new Bettor("Ctibor");

        GroupTournament worldCup = new GroupTournament("MS v hokeji",
                new ArrayList<Participant>(List.of(czechia, canada, usa, sweden,
                        finland, russia, germany, switzerland)), true,
                new ScoringFormat(3, 1, 0));

        broker.createBetOffer(worldCup);
        Map<AbstractBet, Double> placementBets = broker.getFilteredOffers(worldCup, PlacementBet.class);

        System.out.println(worldCup);
        for (Map.Entry<AbstractBet, Double> bet : placementBets.entrySet()) {
            System.out.println(bet.getKey() + " ------> " + bet.getValue());
        }

        broker.placeBet(bettor1, worldCup, 3, 100);
        broker.placeBet(bettor2, worldCup, 7, 75);

        worldCup.setStatus(EventStatus.HAPPENING);
        broker.updateEventOdds(worldCup);

        System.out.println("\n=== DURING THE MATCH ODDS 1 ===");
        for (Map.Entry<AbstractBet, Double> bet : placementBets.entrySet()) {
            System.out.println(bet.getKey() + " ------> " + bet.getValue());
        }

        broker.placeBet(bettor2, worldCup, 5, 50);
        broker.updateEventOdds(worldCup);

        System.out.println("\n=== DURING THE MATCH ODDS 2 ===");
        for (Map.Entry<AbstractBet, Double> bet : placementBets.entrySet()) {
            System.out.println(bet.getKey() + " ------> " + bet.getValue());
        }

        worldCup.setStatus(EventStatus.FINISHED);
        simulator.SimulateResults(worldCup);

        System.out.println("\n=== BETTING RESULTS ===");
        for (PlacedBet bet : bettor1.getBets()) {
            System.out.println(bet + " ------> " + bet.getPayout());
        }
        for (PlacedBet bet : bettor2.getBets()) {
            System.out.println(bet + " ------> " + bet.getPayout());
        }


        System.out.println("\n=== FINAL STANDINGS ===");
        for (Participant participant : worldCup.getParticipants()) {
            System.out.println(participant);
        }
    }
}
