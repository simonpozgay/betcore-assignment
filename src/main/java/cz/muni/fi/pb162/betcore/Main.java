package cz.muni.fi.pb162.betcore;

import cz.muni.fi.pb162.betcore.models.Event;
import cz.muni.fi.pb162.betcore.models.GroupTournament;
import cz.muni.fi.pb162.betcore.models.Individual;
import cz.muni.fi.pb162.betcore.models.Match;
import cz.muni.fi.pb162.betcore.models.Race;
import cz.muni.fi.pb162.betcore.models.ScoringFormat;
import cz.muni.fi.pb162.betcore.models.Team;
import cz.muni.fi.pb162.betcore.models.bets.betTypes.AbstractBet;
import cz.muni.fi.pb162.betcore.models.bets.betTypes.MatchBet.MatchThreeWayBet;
import cz.muni.fi.pb162.betcore.models.bets.betTypes.MatchBet.MatchTwoWayBet;
import cz.muni.fi.pb162.betcore.models.bets.betTypes.PlacementBet.PlacementBet;
import cz.muni.fi.pb162.betcore.models.bets.betOffer.BetOfferHistoryLog;
import cz.muni.fi.pb162.betcore.models.bets.betOffer.OfferLog;
import cz.muni.fi.pb162.betcore.services.Broker;

import cz.muni.fi.pb162.betcore.models.bets.Bettor;
import cz.muni.fi.pb162.betcore.models.bets.PlacedBet;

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

        HashMap<AbstractBet, Double> matchOffers = broker.getCurrentOffers(elClassico);
        System.out.println("=== Bet Offers: " + elClassico.getName() + " ===");
        for (Map.Entry<AbstractBet, Double> entry : matchOffers.entrySet()) {
            AbstractBet key = entry.getKey();
            double odds = entry.getValue();

            String outcome;
            if (key instanceof MatchThreeWayBet bet) {
                outcome = bet.getThreeWayType().toString();
            } else if (key instanceof MatchTwoWayBet bet) {
                outcome = bet.getOutcome().toString();
            } else if (key instanceof PlacementBet bet) {
                outcome = "PLACE: " + bet.getParticipant().getName();
            } else {
                outcome = "UNKNOWN";
            }
            System.out.printf("[ID %d]  %-10s  %.2f%n", key.getId(), outcome, odds);
        }

        HashMap<AbstractBet, Double> raceOffers = broker.getCurrentOffers(f1);
        System.out.println("\n=== Bet Offers: " + f1.getName() + " ===");
        for (Map.Entry<AbstractBet, Double> entry : raceOffers.entrySet()) {
            AbstractBet key = entry.getKey();
            double odds = entry.getValue();

            if (key instanceof PlacementBet bet) {
                System.out.printf("[ID %d]  %-12s  Position: %d  Type: %-12s  Odds: %.2f%n",
                        bet.getId(), bet.getParticipant().getName(),
                        bet.getPosition(), bet.getPlacementType(), odds);
            }
        }

        // Update all odds for the match
        broker.updateEventOdds(elClassico);
        System.out.println("\n=== Updated Odds: " + elClassico.getName() + " ===");
        for (Map.Entry<AbstractBet, Double> entry : broker.getCurrentOffers(elClassico).entrySet()) {
            AbstractBet key = entry.getKey();
            double odds = entry.getValue();

            String outcome;
            if (key instanceof MatchThreeWayBet bet) {
                outcome = bet.getThreeWayType().toString();
            } else if (key instanceof MatchTwoWayBet bet) {
                outcome = bet.getOutcome().toString();
            } else {
                outcome = "UNKNOWN";
            }
            System.out.printf("[ID %d]  %-10s  %.2f%n", key.getId(), outcome, odds);
        }

        // Update a specific odd by ID
        broker.updateSpecificOdd(elClassico, 0);
        System.out.println("\n=== After updating ID 0 only ===");
        for (Map.Entry<AbstractBet, Double> entry : broker.getCurrentOffers(elClassico).entrySet()) {
            AbstractBet key = entry.getKey();
            double odds = entry.getValue();

            String outcome;
            if (key instanceof MatchThreeWayBet bet) {
                outcome = bet.getThreeWayType().toString();
            } else if (key instanceof MatchTwoWayBet bet) {
                outcome = bet.getOutcome().toString();
            } else {
                outcome = "UNKNOWN";
            }
            System.out.printf("[ID %d]  %-10s  %.2f%n", key.getId(), outcome, odds);
        }

        // Place bets
        Bettor john = new Bettor("John");
        Bettor jane = new Bettor("Jane");

        broker.placeBet(john, elClassico, 0, 100);
        broker.placeBet(john, f1, 5, 50);
        broker.placeBet(jane, elClassico, 2, 200);

        System.out.println("\n=== " + john.getName() + "'s Bets ===");
        for (PlacedBet placed : john.getBets()) {
            System.out.printf("Bet ID %d  Odds: %.2f  Amount: %d%n",
                    placed.getBet().getId(), placed.getOdds(), placed.getAmount());
        }

        System.out.println("\n=== " + jane.getName() + "'s Bets ===");
        for (PlacedBet placed : jane.getBets()) {
            System.out.printf("Bet ID %d  Odds: %.2f  Amount: %d%n",
                    placed.getBet().getId(), placed.getOdds(), placed.getAmount());
        }

        // Simulate results
        elClassico.getResults();
        f1.getResults();

        System.out.println("\n=== Match Result: " + elClassico.getName() + " ===");
        System.out.println("Outcome: " + elClassico.getOutcome());

        System.out.println("\n=== Race Result: " + f1.getName() + " ===");
        for (int i = 0; i < f1.getParticipants().size(); i++) {
            System.out.printf("P%d: %s (score: %d)%n", i + 1,
                    f1.getParticipants().get(i).getName(),
                    f1.getParticipants().get(i).getScore());
        }

        // Evaluate bets
        System.out.println("\n=== Settlement ===");
        for (PlacedBet placed : john.getBets()) {
            boolean won = placed.getBet().evaluate();
            double payout = won ? placed.getAmount() * placed.getOdds() : 0;
            System.out.printf("%s - Bet ID %d: %s | Payout: %.2f%n",
                    john.getName(), placed.getBet().getId(), won ? "WON" : "LOST", payout);
        }
        for (PlacedBet placed : jane.getBets()) {
            boolean won = placed.getBet().evaluate();
            double payout = won ? placed.getAmount() * placed.getOdds() : 0;
            System.out.printf("%s - Bet ID %d: %s | Payout: %.2f%n",
                    jane.getName(), placed.getBet().getId(), won ? "WON" : "LOST", payout);
        }

        // --- History logging ---
        System.out.println("\n=== Odds History: " + elClassico.getName() + " ===");
        List<BetOfferHistoryLog> history = broker.getOfferHistory(elClassico);
        System.out.println("History entries: " + history.size());
        for (BetOfferHistoryLog log : history) {
            System.out.printf("Log #%d  Status: %s  Entries: %d%n",
                    log.id(), log.eventStatus(), log.betOffers().size());
            for (OfferLog offerLog : log.betOffers()) {
                System.out.printf("  Bet ID %d  Odds: %.2f%n", offerLog.bet().getId(), offerLog.odds());
            }
        }

        // --- Tournament bet offer ---
        GroupTournament euroCup = new GroupTournament("Euro Cup", new ArrayList<>(List.of(
                new Team("Germany", new HashSet<>()),
                new Team("France", new HashSet<>()),
                new Team("Spain", new HashSet<>())
        )), true, new ScoringFormat(1, 0, 3));

        broker.createBetOffer(euroCup);

        HashMap<AbstractBet, Double> tournamentOffers = broker.getCurrentOffers(euroCup);
        System.out.println("\n=== Bet Offers: " + euroCup.getName() + " ===");
        for (Map.Entry<AbstractBet, Double> entry : tournamentOffers.entrySet()) {
            AbstractBet key = entry.getKey();
            double odds = entry.getValue();

            String outcome;
            if (key instanceof MatchThreeWayBet bet) {
                outcome = "Match: " + bet.getThreeWayType().toString();
            } else if (key instanceof PlacementBet bet) {
                outcome = "Placement: " + bet.getParticipant().getName() + " P" + bet.getPosition();
            } else {
                outcome = "UNKNOWN";
            }
            System.out.printf("[ID %d]  %-30s  Odds: %.2f%n", key.getId(), outcome, odds);
        }
        System.out.println("Total offers: " + tournamentOffers.size());

        // Place a tournament bet and evaluate
        broker.placeBet(john, euroCup, 75, 75);
        euroCup.getResults();

        System.out.println("\n=== Tournament Standings: " + euroCup.getName() + " ===");
        for (int i = 0; i < euroCup.getParticipants().size(); i++) {
            System.out.printf("P%d: %s (score: %d)%n", i + 1,
                    euroCup.getParticipants().get(i).getName(),
                    euroCup.getParticipants().get(i).getScore());
        }

        System.out.println("\n=== Tournament Settlement ===");
        for (PlacedBet placed : john.getBets()) {
            boolean won = placed.getBet().evaluate();
            double payout = won ? placed.getAmount() * placed.getOdds() : 0;
            System.out.printf("%s - Bet ID %d: %s | Payout: %.2f%n",
                    john.getName(), placed.getBet().getId(), won ? "WON" : "LOST", payout);
        }
    }
}
