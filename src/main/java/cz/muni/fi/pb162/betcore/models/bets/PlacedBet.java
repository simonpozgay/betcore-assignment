package cz.muni.fi.pb162.betcore.models.bets;

import cz.muni.fi.pb162.betcore.models.bets.betTypes.AbstractBet;

public class PlacedBet {
    private final double odds;
    private final AbstractBet bet;// either 1x2, or finishing order
    private final int amount;

    public PlacedBet(double odds, AbstractBet bet, int amount){
        this.odds = odds;
        this.bet = bet;
        this.amount = amount;
    }

    public AbstractBet getBet() {
        return bet;
    }

    public double getOdds() {
        return odds;
    }

    public int getAmount() {
        return amount;
    }

    @Override
    public String toString() {
        return String.format("%s  Odds: %.2f  Amount: %d", bet, odds, amount);
    }
}
