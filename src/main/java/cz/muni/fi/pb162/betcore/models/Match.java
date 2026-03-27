package cz.muni.fi.pb162.betcore.models;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;


public class Match extends Event{
    private final boolean allowsDraw;
    private final ScoringFormat scoringFormat;

    public Match(Participant participant1, Participant participant2, boolean allowsDraw, ScoringFormat scoringFormat) {
        String matchName = participant1.getName() + "vs." + participant2.getName();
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

    //TODO: update after implementing Comparable participants
    public void getResults() {
        int winner = RandomUtil.RANDOM.nextInt(allowsDraw ? 0 : 1, 3);
        if (winner == 0) {
            participants.getFirst().addScore(scoringFormat.getDrawScore());
            participants.get(1).addScore(scoringFormat.getDrawScore());
        } else {
            if (winner == 2) {
                Collections.swap(participants, 0, 1);
            }
            participants.getFirst().addScore(scoringFormat.getWinScore());
            participants.get(1).addScore(scoringFormat.getLossScore());
        }
    }
}
