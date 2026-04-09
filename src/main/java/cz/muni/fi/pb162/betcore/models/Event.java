package cz.muni.fi.pb162.betcore.models;

import java.util.*;


public abstract class Event {
    private final String name;
    private EventStatus status;
    protected final List<Participant> participants;
    private final Set<Bet> allBets;

    protected Event(String name, List<Participant> participants) {
        this.name = name;
        status = EventStatus.NOT_STARTED;
        allBets = new HashSet<Bet>();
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

    public Set<Bet> getAllBets() {
        return Collections.unmodifiableSet(allBets);
    }

    public void addBet(Bet bet) {
        allBets.add(bet);
    }

    public abstract void getResults();

    @Override
    public String toString() {
        return name;
    }
}
