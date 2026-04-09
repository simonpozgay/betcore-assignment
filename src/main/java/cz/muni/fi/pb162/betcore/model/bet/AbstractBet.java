package cz.muni.fi.pb162.betcore.model.bet;

/**
 * Base class for all bet types, providing auto-generated unique IDs.
 *
 * @author Sevastian Slavov
 */
public abstract class AbstractBet implements Bet {
    // we have this class because we needed an ID field with auto-increment
    private static int counter = 0;
    private final int id;

    public AbstractBet()
    {
        this.id = counter++;
    }

    public int getId() {
        return id;
    }

    public abstract boolean evaluate();

    @Override
    public String toString() {
        return "[ID " + id + "]";
    }
}
