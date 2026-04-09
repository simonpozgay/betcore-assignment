package cz.muni.fi.pb162.betcore.model.event;

import cz.muni.fi.pb162.betcore.model.bet.AbstractBet;
import cz.muni.fi.pb162.betcore.model.participant.Participant;

import java.util.*;


public abstract class Event {
    private final String name;
    private EventStatus status;
    protected final List<Participant> participants;
    private final Set<AbstractBet> allBets;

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

    public void addBet(AbstractBet bet) {
        allBets.add(bet);
    }

    public abstract void getResults();

    @Override
    public String toString() {
        return name;
    }
}
