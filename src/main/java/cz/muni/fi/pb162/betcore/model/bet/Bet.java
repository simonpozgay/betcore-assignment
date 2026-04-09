package cz.muni.fi.pb162.betcore.model.bet;

/**
 * Represents a betting option that can be evaluated against an event outcome.
 *
 * @author Sevastian Slavov
 */
public interface Bet {

    /**
     * Returns the unique identifier of this bet.
     *
     * @return bet ID
     */
    int getId();

    /**
     * Evaluates whether this bet was successful based on the event outcome.
     *
     * @return {@code true} if the bet wins, {@code false} otherwise
     */
    boolean evaluate();
}
