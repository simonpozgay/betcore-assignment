package cz.muni.fi.pb162.betcore;

import cz.muni.fi.pb162.betcore.model.event.GroupTournament;
import cz.muni.fi.pb162.betcore.model.participant.Individual;
import cz.muni.fi.pb162.betcore.model.event.Match;
import cz.muni.fi.pb162.betcore.model.event.Race;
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
        Team real_madrid = new Team("Real Madrid", new HashSet<>());
        Team barcelona = new Team("Barcelona", new HashSet<>());
        Match elClassico = new Match(real_madrid, barcelona, true, new ScoringFormat(1, 0, 2));
        Broker broker = new Broker();

        Race f1 = new Race("Formula 1 Miami GP", new ArrayList<>(List.of(
                new Individual("Verstappen"),
                new Individual("Hamilton"),
                new Individual("Norris"),
                new Individual("Leclerc")
        )));

        broker.createBetOffer(elClassico);
        broker.createBetOffer(f1);

        System.out.println("=== Bet Offers: " + elClassico + " ===");
        for (Map.Entry<AbstractBet, Double> entry : broker.getCurrentOffers(elClassico).entrySet()) {
            System.out.printf("%-30s  %.2f%n", entry.getKey(), entry.getValue());
        }

        System.out.println("\n=== Bet Offers: " + f1 + " ===");
        for (Map.Entry<AbstractBet, Double> entry : broker.getCurrentOffers(f1).entrySet()) {
            System.out.printf("%-40s  %.2f%n", entry.getKey(), entry.getValue());
        }

        broker.updateEventOdds(elClassico);
        System.out.println("\n=== Updated Odds: " + elClassico + " ===");
        for (Map.Entry<AbstractBet, Double> entry : broker.getCurrentOffers(elClassico).entrySet()) {
            System.out.printf("%-30s  %.2f%n", entry.getKey(), entry.getValue());
        }

        broker.updateSpecificOdd(elClassico, 0);
        System.out.println("\n=== After updating ID 0 only ===");
        for (Map.Entry<AbstractBet, Double> entry : broker.getCurrentOffers(elClassico).entrySet()) {
            System.out.printf("%-30s  %.2f%n", entry.getKey(), entry.getValue());
        }

        Bettor john = new Bettor("John");
        Bettor jane = new Bettor("Jane");

        broker.placeBet(john, elClassico, 0, 100);
        broker.placeBet(john, f1, 5, 50);
        broker.placeBet(jane, elClassico, 2, 200);

        System.out.println("\n=== " + john + "'s Bets ===");
        john.getBets().forEach(System.out::println);

        System.out.println("\n=== " + jane + "'s Bets ===");
        jane.getBets().forEach(System.out::println);

        elClassico.getResults();
        f1.getResults();

        System.out.println("\n=== Match Result: " + elClassico + " ===");
        System.out.println("Outcome: " + elClassico.getOutcome());

        System.out.println("\n=== Race Result: " + f1 + " ===");
        for (int i = 0; i < f1.getParticipants().size(); i++) {
            System.out.printf("P%d: %s%n", i + 1, f1.getParticipants().get(i));
        }

        System.out.println("\n=== Settlement ===");
        for (PlacedBet placed : john.getBets()) {
            boolean won = placed.getBet().evaluate();
            double payout = won ? placed.getAmount() * placed.getOdds() : 0;
            System.out.printf("%s - %s: %s | Payout: %.2f%n", john, placed.getBet(), won ? "WON" : "LOST", payout);
        }
        for (PlacedBet placed : jane.getBets()) {
            boolean won = placed.getBet().evaluate();
            double payout = won ? placed.getAmount() * placed.getOdds() : 0;
            System.out.printf("%s - %s: %s | Payout: %.2f%n", jane, placed.getBet(), won ? "WON" : "LOST", payout);
        }

        System.out.println("\n=== Odds History: " + elClassico + " ===");
        List<BetOfferHistoryLog> history = broker.getOfferHistory(elClassico);
        System.out.println("History entries: " + history.size());
        for (BetOfferHistoryLog log : history) {
            System.out.printf("Log #%d  Status: %s  Entries: %d%n", log.id(), log.eventStatus(), log.betOffers().size());
            log.betOffers().forEach(offerLog -> System.out.println("  " + offerLog));
        }

        GroupTournament euroCup = new GroupTournament("Euro Cup", new ArrayList<>(List.of(
                new Team("Germany", new HashSet<>()),
                new Team("France", new HashSet<>()),
                new Team("Spain", new HashSet<>())
        )), true, new ScoringFormat(1, 0, 3));

        broker.createBetOffer(euroCup);

        System.out.println("\n=== Bet Offers: " + euroCup + " ===");
        for (Map.Entry<AbstractBet, Double> entry : broker.getCurrentOffers(euroCup).entrySet()) {
            System.out.printf("%-50s  %.2f%n", entry.getKey(), entry.getValue());
        }
        System.out.println("Total offers: " + broker.getCurrentOffers(euroCup).size());

        broker.placeBet(john, euroCup, 75, 75);
        euroCup.getResults();

        System.out.println("\n=== Tournament Standings: " + euroCup + " ===");
        for (int i = 0; i < euroCup.getParticipants().size(); i++) {
            System.out.printf("P%d: %s%n", i + 1, euroCup.getParticipants().get(i));
        }

        System.out.println("\n=== Tournament Settlement ===");
        for (PlacedBet placed : john.getBets()) {
            boolean won = placed.getBet().evaluate();
            double payout = won ? placed.getAmount() * placed.getOdds() : 0;
            System.out.printf("%s - %s: %s | Payout: %.2f%n", john, placed.getBet(), won ? "WON" : "LOST", payout);
        }
    }
}
