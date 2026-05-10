package cz.muni.fi.pb162.betcore;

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
import cz.muni.fi.pb162.betcore.service.implementations.SportsManager;
import cz.muni.fi.pb162.betcore.service.interfaces.BettingService;
import cz.muni.fi.pb162.betcore.service.interfaces.SportsManagerService;

import java.util.List;
import java.util.Map;

/**
 * Demo for bookmaker and bettor interactions.
 *
 * @author Sevastian Slavov
 */
public class BetsDemo {
    public static void main(String[] args) throws Exception {
        SportsManagerService sportsManager = new SportsManager();
        BettingService broker = new Broker();

        List<Event> events = sportsManager.GetAllEvents();

        GroupTournament worldCup = getWorldCup(events);
        Race marathon = getMarathon(events);

        broker.createBetOffer(worldCup);
        broker.createBetOffer(marathon);

        System.out.println("=== HOCKEY MATCH ODDS ===");
        for (Map.Entry<AbstractBet, Double> bet : broker.getCurrentOffers(worldCup).entrySet()) {
            if (bet.getKey() instanceof MatchBet) {
                broker.setSpecificOdd(worldCup, bet.getKey().getId(), 2.0);
                System.out.println(bet.getKey() + " ------> " + bet.getValue());
            }
        }

        Participant runner = marathon.getParticipants().get(0);

        PlacementBet winnerBet = broker.findPlacementBet(marathon, runner,
                1, PlacementType.EXACT_PLACE);
        PlacementBet topThreeBet = broker.findPlacementBet(marathon, runner,
                4, PlacementType.BETTER_THAN);
        RaceWithdrawalBet withdrawalBet = getWithdrawalBet(broker, marathon, runner);

        broker.setSpecificOdd(marathon, winnerBet.getId(), 4.5);
        broker.setSpecificOdd(marathon, topThreeBet.getId(), 1.8);
        broker.setSpecificOdd(marathon, withdrawalBet.getId(), 12.0);

        System.out.println("\n=== MARATHON ODDS ===");
        printOdd(broker, marathon, winnerBet);
        printOdd(broker, marathon, topThreeBet);
        printOdd(broker, marathon, withdrawalBet);

        Bettor bettor1 = new Bettor("Sepi");
        Bettor bettor2 = new Bettor("Ctibor");

        broker.placeBet(bettor1, marathon, topThreeBet.getId(), 100);
        broker.placeBet(bettor2, marathon, topThreeBet.getId(), 150);

        broker.setSpecificOdd(marathon, topThreeBet.getId(), 2.2);
        broker.placeBet(bettor1, marathon, topThreeBet.getId(), 75);

        finishMarathon(sportsManager, marathon, runner);

        System.out.println("\n=== MARATHON BETTOR BALANCES ===");
        for (Map.Entry<Bettor, BettorBalance> entry : broker.getBettorBalances(marathon).entrySet()) {
            Bettor bettor = entry.getKey();
            BettorBalance balance = entry.getValue();

            System.out.println(bettor.getName()
                    + " wagered: " + balance.wagered()
                    + ", payout: " + balance.payout()
                    + ", profit: " + balance.profit());
        }
    }

    private static GroupTournament getWorldCup(List<Event> events) {
        for (Event event : events) {
            if (event instanceof GroupTournament worldCup) {
                return worldCup;
            }
        }
        throw new IllegalStateException("World cup was not found.");
    }

    private static Race getMarathon(List<Event> events) {
        for (Event event : events) {
            if (event instanceof Race marathon) {
                return marathon;
            }
        }
        throw new IllegalStateException("Marathon was not found.");
    }

    private static RaceWithdrawalBet getWithdrawalBet(BettingService broker, Race marathon,
                                                      Participant runner) {
        for (AbstractBet bet : broker.getCurrentOffers(marathon).keySet()) {
            if (bet instanceof RaceWithdrawalBet withdrawalBet
                    && withdrawalBet.getParticipant() == runner) {
                return withdrawalBet;
            }
        }
        throw new IllegalStateException("Withdrawal bet was not found.");
    }

    private static void finishMarathon(SportsManagerService sportsManager, Race marathon,
                                       Participant selectedRunner) throws java.io.IOException {
        int betterPlaced = 0;

        for (Participant participant : marathon.getParticipants()) {
            if (participant == selectedRunner) {
                participant.addScore(300);
            } else if (betterPlaced < 2) {
                participant.addScore(500 - betterPlaced * 100);
                betterPlaced++;
            } else {
                participant.addScore(100);
            }
        }

        marathon.sortParticipants();
        marathon.setStatus(EventStatus.FINISHED);
        sportsManager.EditEvent(marathon);
    }

    private static void printOdd(BettingService broker, Event event, AbstractBet bet) {
        System.out.println(bet + " ------> " + broker.getCurrentOffers(event).get(bet));
    }
}
