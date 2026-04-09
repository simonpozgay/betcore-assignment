package cz.muni.fi.pb162.betcore.model.participant;

import java.util.Objects;


/**
 * Represents a competitor in a sporting event, such as an individual or a team.
 * Participants accumulate score and are naturally ordered by descending score.
 *
 * @author Šimon Požgay
 */
public abstract class Participant implements Comparable<Participant> {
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

    /**
     * Adds points to this participant's total score.
     *
     * @param toAdd the number of points to add
     */
    public void addScore(int toAdd) {
        score += toAdd;
    }

    /**
     * Compares participants by score in descending order, then by name alphabetically.
     */
    @Override
    public int compareTo(Participant o) {
        int scoreCompared = Integer.compare(o.getScore(), score);
        return scoreCompared == 0 ? name.compareTo(o.getName()) : scoreCompared;
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Participant participant)) {
            return false;
        }
        return this.name.equals(participant.getName()) && this.score == participant.getScore();
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, score);
    }

    @Override
    public String toString() {
        return name + " (score: " + score + ")";
    }
}
