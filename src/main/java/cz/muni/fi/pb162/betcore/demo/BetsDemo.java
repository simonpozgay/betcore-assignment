package cz.muni.fi.pb162.betcore.demo;

import cz.muni.fi.pb162.betcore.model.account.Bettor;
import cz.muni.fi.pb162.betcore.model.account.BettorBalance;
import cz.muni.fi.pb162.betcore.model.bet.AbstractBet;
import cz.muni.fi.pb162.betcore.model.bet.match.MatchBet;
import cz.muni.fi.pb162.betcore.model.bet.placement.PlacementBet;
import cz.muni.fi.pb162.betcore.model.bet.placement.PlacementType;
import cz.muni.fi.pb162.betcore.model.bet.race.RaceWithdrawalBet;
import cz.muni.fi.pb162.betcore.model.event.Event;
import cz.muni.fi.pb162.betcore.model.event.EventStatus;
import cz.muni.fi.pb162.betcore.model.event.GroupTournament;
import cz.muni.fi.pb162.betcore.model.event.Race;
import cz.muni.fi.pb162.betcore.model.participant.Participant;
import cz.muni.fi.pb162.betcore.service.implementations.Broker;
import cz.muni.fi.pb162.betcore.service.implementations.RandomResultsSimulation;
import cz.muni.fi.pb162.betcore.service.implementations.SportsManager;
import cz.muni.fi.pb162.betcore.service.interfaces.BettingService;
import cz.muni.fi.pb162.betcore.service.interfaces.SimulationService;
import cz.muni.fi.pb162.betcore.service.interfaces.SportsManagerService;

import java.util.List;
import java.util.Map;

/**
 * Demo for bookmaker and bettor interactions.
 *
 * @author Sevastian Slavov, Šimon Požgay
 */
public class BetsDemo {
    public static void main(String[] args) throws Exception {
        SportsManagerService sportsManager = new SportsManager();
        BettingService broker = new Broker();
        SimulationService simulator = new RandomResultsSimulation();

        List<Event> events = sportsManager.getAllEvents();

        GroupTournament worldCup = (GroupTournament) sportsManager.getEventByName("MS v hokeji");
        Race marathon = (Race) sportsManager.getEventByName("Prazsky maraton");

        if (worldCup == null || marathon == null) {
            throw new IllegalStateException("Invalid json data");
        }

        broker.createBetOffer(worldCup);
        broker.createBetOffer(marathon);

        System.out.println("HOCKEY MATCH ODDS");
        for (Map.Entry<AbstractBet, Double> bet : broker.getCurrentOffers(worldCup).entrySet()) {
            if (bet.getKey() instanceof MatchBet) {
                broker.setSpecificOdd(worldCup, bet.getKey().getId(), 2.0);
                System.out.println(bet.getKey() + " ------> " + bet.getValue());
            }
        }

        Participant runner = marathon.getParticipants().get(2);

        PlacementBet winnerBet = broker.findPlacementBet(marathon, runner,
                1, PlacementType.EXACT_PLACE);
        PlacementBet topThreeBet = broker.findPlacementBet(marathon, runner,
                4, PlacementType.BETTER_THAN);
        RaceWithdrawalBet withdrawalBet = broker.findWithdrawalBet(marathon, runner);

        broker.setSpecificOdd(marathon, winnerBet.getId(), 4.5);
        broker.setSpecificOdd(marathon, topThreeBet.getId(), 1.8);
        broker.setSpecificOdd(marathon, withdrawalBet.getId(), 12.0);

        System.out.println("\nMARATHON ODDS");
        printOdd(broker, marathon, winnerBet);
        printOdd(broker, marathon, topThreeBet);
        printOdd(broker, marathon, withdrawalBet);

        Bettor bettor1 = new Bettor("Gordon");
        Bettor bettor2 = new Bettor("Vladko");

        broker.placeBet(bettor1, marathon, topThreeBet.getId(), 100);
        broker.placeBet(bettor2, marathon, topThreeBet.getId(), 150);

        broker.setSpecificOdd(marathon, topThreeBet.getId(), 2.2);
        broker.placeBet(bettor1, marathon, topThreeBet.getId(), 75);

        simulator.simulateResults(marathon, true);

        System.out.println("\nMARATHON BETTOR BALANCES");
        for (Map.Entry<Bettor, BettorBalance> entry : broker.getBettorBalances(marathon).entrySet()) {
            Bettor bettor = entry.getKey();
            BettorBalance balance = entry.getValue();

            System.out.println(bettor.getName()
                    + " wagered: " + balance.wagered()
                    + ", payout: " + balance.payout()
                    + ", profit: " + balance.profit());
        }
    }

    private static void printOdd(BettingService broker, Event event, AbstractBet bet) {
        System.out.println(bet + " ------> " + broker.getCurrentOffers(event).get(bet));
    }
}
