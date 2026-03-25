package cz.muni.fi.pb162.betcore.models;

import java.util.*;


public abstract class Event {
    private final String name;
    private EventStatus status;
    private final List<Participant> participants;
    private final Set<Bet> allBets;

    protected Event(String name, List<Participant> participants) {
        this.name = name;
        status = EventStatus.NOT_STARTED;
        allBets = new HashSet<Bet>();
        this.participants = participants;
    }

    protected Event(String name) {
        this(name, new ArrayList<Participant>());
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

    public void addParticipant(Participant participant) {
        participants.add(participant);
    }

    public Set<Bet> getAllBets() {
        return Collections.unmodifiableSet(allBets);
    }

    public void addBet(Bet bet) {
        allBets.add(bet);
    }
}
