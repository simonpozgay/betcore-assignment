package cz.muni.fi.pb162.betcore.model.event;

import cz.muni.fi.pb162.betcore.model.participant.Participant;
import cz.muni.fi.pb162.betcore.util.RandomUtil;
import cz.muni.fi.pb162.betcore.util.ScoringFormat;
import cz.muni.fi.pb162.betcore.model.bet.match.ThreeWayType;

import java.util.ArrayList;
import java.util.List;


/**
 * A head-to-head event between two participants.
 * May allow draws depending on the sport.
 *
 * @author Šimon Požgay
 */
public class Match extends Event {
    private final boolean allowsDraw;
    private final ScoringFormat scoringFormat;

    public Match(Participant participant1, Participant participant2, boolean allowsDraw, ScoringFormat scoringFormat) {
        String matchName = participant1.getName() + " vs. " + participant2.getName();
        List<Participant> participantList = new ArrayList<Participant>(List.of(participant1, participant2));
        super(matchName, participantList);
        this.allowsDraw = allowsDraw;
        this.scoringFormat = scoringFormat;
    }

    public boolean allowsDraw() {
        return allowsDraw;
    }

    public ScoringFormat getScoringFormat() {
        return scoringFormat;
    }

    public void getResults() {
        int winner = RandomUtil.RANDOM.nextInt(allowsDraw ? 0 : 1, 3);
        int firstAdd, secondAdd;
        if (winner == 0) {
            firstAdd = scoringFormat.drawScore();
            secondAdd = firstAdd;
        } else {
            firstAdd = winner == 1 ? getScoringFormat().winScore() : getScoringFormat().lossScore();
            secondAdd = winner == 2 ? getScoringFormat().winScore() : getScoringFormat().lossScore();
        }

        participants.getFirst().addScore(firstAdd);
        participants.get(1).addScore(secondAdd);

        setStatus(EventStatus.FINISHED);
    }

    /**
     * Determines the match outcome based on current participant scores.
     *
     * @return the outcome as a {@link ThreeWayType}
     */
    public ThreeWayType getOutcome() {
        int homeScore = participants.getFirst().getScore();
        int awayScore = participants.get(1).getScore();
        if (homeScore > awayScore) {
            return ThreeWayType.HOME_WIN;
        } else if (awayScore > homeScore) {
            return ThreeWayType.AWAY_WIN;
        }
        return ThreeWayType.DRAW;
    }
}
