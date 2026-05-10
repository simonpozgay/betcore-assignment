package cz.muni.fi.pb162.betcore.model.event;

import cz.muni.fi.pb162.betcore.model.bet.AbstractBet;
import cz.muni.fi.pb162.betcore.model.participant.Participant;

import java.util.*;


/**
 * Represents a sporting event with participants and associated bets.
 * Subclasses define specific event types such as matches, races, or tournaments.
 *
 * @author Šimon Požgay
 */
public abstract class Event {
    private final String name;
    private EventStatus status;
    protected final List<Participant> participants;
    private transient final Set<AbstractBet> allBets;

    protected Event(String name, List<Participant> participants) {
        this.name = name;
        status = EventStatus.NOT_STARTED;
        allBets = new HashSet<AbstractBet>();
        this.participants = participants;
    }

    public String getName() {
        return name;
    }

    public EventStatus getStatus() {
        return status;
    }

    public void setStatus(EventStatus status) {
        this.status = status;
    }

    public List<Participant> getParticipants() {
        return Collections.unmodifiableList(participants);
    }

    public Set<AbstractBet> getAllBets() {
        return Collections.unmodifiableSet(allBets);
    }

    /**
     * Associates a bet with this event.
     *
     * @param bet the bet to add
     */
    public void addBet(AbstractBet bet) {
        allBets.add(bet);
    }

    /**
     * Simulates and records the results of this event, updating participant scores.
     */

    public void sortParticipants() {
        participants.sort(Comparator.naturalOrder());
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Event event)) return false;
        return name.equals(event.name);
    }

    @Override
    public int hashCode() {
        return name.hashCode();
    }

    @Override
    public String toString() {
        return name;
    }
}
