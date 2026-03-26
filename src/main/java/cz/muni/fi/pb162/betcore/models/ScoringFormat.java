package cz.muni.fi.pb162.betcore.models;

public class ScoringFormat {
    private final int winScore;
    private final int drawScore;
    private final int lossScore;

    public ScoringFormat(int win, int draw, int loss) {
        winScore = win;
        drawScore = draw;
        lossScore = loss;
    }

    public int getWinScore() {
        return winScore;
    }

    public int getDrawScore() {
        return drawScore;
    }

    public int getLossScore() {
        return lossScore;
    }
}
