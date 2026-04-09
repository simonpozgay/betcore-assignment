package cz.muni.fi.pb162.betcore.model.bet;

/**
 * A bet that has been placed by a bettor, capturing the odds at the time of placement.
 *
 * @author Sevastian Slavov
 */
public class PlacedBet {
    private final double odds;
    private final AbstractBet bet;// either 1x2, or finishing order
    private final int amount;

    public PlacedBet(double odds, AbstractBet bet, int amount) {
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

    /**
     * Calculates the payout based on the bet result: amount * odds if won, 0 otherwise.
     *
     * @return the payout amount
     */
    public double getPayout() {
        return bet.evaluate() ? Math.round(amount * odds * 100.0) / 100.0 : 0;
    }

    @Override
    public String toString() {
        return String.format("%s  Odds: %.2f  Amount: %d", bet, odds, amount);
    }
}
