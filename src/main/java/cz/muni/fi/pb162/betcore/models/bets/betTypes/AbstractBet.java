package cz.muni.fi.pb162.betcore.models.bets.betTypes;

/**
 *
 * @author Sevastian Slavov
 */
public abstract class AbstractBet {

    private static int counter = 0;
    private final int id;

    public AbstractBet()
    {
        this.id = counter++;
    }

    public int getId() {
        return id;
    }
}
