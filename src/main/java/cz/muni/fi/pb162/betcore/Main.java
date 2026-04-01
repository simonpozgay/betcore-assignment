package cz.muni.fi.pb162.betcore;

import cz.muni.fi.pb162.betcore.models.Event;
import cz.muni.fi.pb162.betcore.models.Individual;
import cz.muni.fi.pb162.betcore.models.Match;
import cz.muni.fi.pb162.betcore.models.Race;
import cz.muni.fi.pb162.betcore.models.ScoringFormat;
import cz.muni.fi.pb162.betcore.models.Team;
import cz.muni.fi.pb162.betcore.models.bets.betTypes.AbstractBet;
import cz.muni.fi.pb162.betcore.models.bets.betTypes.MatchBet.MatchCanDrawBet;
import cz.muni.fi.pb162.betcore.models.bets.betTypes.MatchBet.MatchCannotDrawBet;
import cz.muni.fi.pb162.betcore.models.bets.betTypes.PlacementBet.PlacementBet;
import cz.muni.fi.pb162.betcore.services.Broker;

import java.math.MathContext;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Main {
    public static void main(String[] args) {
        Team real_madrid = new Team("Real Madrid", new ArrayList<Individual>());
        Team barcelona = new Team("Barcelona", new ArrayList<Individual>());
        Match elClassico = new Match(real_madrid, barcelona, true, new ScoringFormat(1, 0, 2));
        Broker broker = new Broker();

        Race f1 = new Race("formula 1 miami GP", new ArrayList<>());

        //

        broker.createBetOffer(elClassico);

//        broker.createBetOffer(f1);
//
        HashMap<AbstractBet, Double> test = broker.getCurrentOffers(elClassico);

        System.out.println("=== Bet Offers: " + elClassico.getName() + " ===");
        for (Map.Entry<AbstractBet, Double> entry : test.entrySet()) {
            AbstractBet key = entry.getKey();
            double odds = entry.getValue();

            String outcome;
            if (key instanceof MatchCanDrawBet bet) {
                outcome = bet.getMatchDrawType().toString();
            } else if (key instanceof MatchCannotDrawBet bet) {
                outcome = bet.getOutcome().toString();
            } else if (key instanceof PlacementBet bet) {
                outcome = "PLACE: " + bet.getParticipant().getName();
            } else {
                outcome = "UNKNOWN";
            }
            System.out.printf("[ID %d]  %-10s  %.2f%n", key.getId(), outcome, odds);
        }
//
////        broker.updateOdds();
////
////        broker.updateSpecificOdd(int betID);
//
//        broker.getCurrentOffers(elClassico);



    }
}
