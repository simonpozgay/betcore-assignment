package cz.muni.fi.pb162.betcore.models;

import cz.muni.fi.pb162.betcore.models.bets.betTypes.MatchBet.Enums.MatchDrawType;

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

    public void getResults() {
        int winner = RandomUtil.RANDOM.nextInt(allowsDraw ? 0 : 1, 3);
        int firstAdd, secondAdd;
        if (winner == 0) {
            firstAdd = scoringFormat.getDrawScore();
            secondAdd = firstAdd;
        } else {
            firstAdd = winner == 1 ? getScoringFormat().getWinScore() : getScoringFormat().getLossScore();
            secondAdd = winner == 2 ? getScoringFormat().getWinScore() : getScoringFormat().getLossScore();
        }

        participants.getFirst().addScore(firstAdd);
        participants.get(1).addScore(secondAdd);

//        participants.sort();
        setStatus(EventStatus.FINISHED);
    }

    public MatchDrawType getOutcome() {
        int homeScore = participants.getFirst().getScore();
        int awayScore = participants.get(1).getScore();
        if (homeScore > awayScore) {
            return MatchDrawType.HOME_WIN;
        } else if (awayScore > homeScore) {
            return MatchDrawType.AWAY_WIN;
        }
        return MatchDrawType.DRAW;
    }
}
