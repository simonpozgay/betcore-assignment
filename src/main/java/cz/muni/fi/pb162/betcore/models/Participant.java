package cz.muni.fi.pb162.betcore.models;

public abstract class Participant {
    private final String name;
    private int score;

    protected Participant(String name) {
        this.name = name;
        score = 0;
    }

    public String getName() {
        return name;
    }

    public int getScore() {
        return score;
    }

    public void addScore(int toAdd) {
        score += toAdd;
    }
}
