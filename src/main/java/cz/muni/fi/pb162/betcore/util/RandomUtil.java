package cz.muni.fi.pb162.betcore.util;

import java.util.Random;


/**
 * Shared random number generator used across the application for simulating results and odds.
 *
 * @author Šimon Požgay
 */
public class RandomUtil {
    public static final Random RANDOM = new Random();

    private RandomUtil() {
    }
}
