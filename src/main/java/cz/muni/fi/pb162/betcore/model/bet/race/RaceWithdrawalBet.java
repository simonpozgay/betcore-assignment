package cz.muni.fi.pb162.betcore.model.bet.race;

import cz.muni.fi.pb162.betcore.model.bet.AbstractBet;
import cz.muni.fi.pb162.betcore.model.event.EventStatus;
import cz.muni.fi.pb162.betcore.model.event.Race;
import cz.muni.fi.pb162.betcore.model.participant.Participant;

/**
 * A bet on a race participant not finishing the race.
 *
 * @author Sevastian Slavov
 */
public class RaceWithdrawalBet extends AbstractBet {
    private final Race race;
    private final Participant participant;

    public RaceWithdrawalBet(Race race, Participant participant) {
        this.race = race;
        this.participant = participant;
    }

    public Race getRace() {
        return race;
    }

    public Participant getParticipant() {
        return participant;
    }

    @Override
    public boolean evaluate() {
        return race.getStatus() == EventStatus.FINISHED && participant.getScore() == 0;
    }

    @Override
    public String toString() {
        return super.toString() + " " + participant.getName() + " did not finish";
    }
}
