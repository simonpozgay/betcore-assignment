package cz.muni.fi.pb162.betcore.util;

/**
 * Defines the point values awarded for a win, draw, and loss in a match.
 *
 * @author Šimon Požgay
 */
public record ScoringFormat(int winScore, int drawScore, int lossScore) {
}
