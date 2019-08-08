package it.unibo.modularcheckers.model;

import java.io.Serializable;

/**
 * Coordinate class.
 */
public class Coordinate extends Pair<Integer, Integer> implements Serializable {
    /**
     * 
     */
    private static final long serialVersionUID = -71262746078250424L;

    /**
     * default constructor.
     * 
     * @param x x value
     * @param y y value
     */
    public Coordinate(final Integer x, final Integer y) {
        super(x, y);
    }
}
