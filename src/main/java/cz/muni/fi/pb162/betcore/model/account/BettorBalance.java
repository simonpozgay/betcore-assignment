package cz.muni.fi.pb162.betcore.model.account;

/**
 * Summary of a bettor's wagered amount and payouts for one reporting scope.
 *
 * @param wagered total amount placed on bets
 * @param payout total amount paid out by winning bets
 */
public record BettorBalance(int wagered, double payout) {

    public double profit() {
        return Math.round((payout - wagered) * 100.0) / 100.0;
    }
}
