package it.unibo.modularcheckers.model;

import java.util.List;

/**
 * Interface for the Move Class.
 */
public interface Move {

    /**
     * Returns an array of coordinates for the Engine to move a piece.
     * @return list of coordinates
     */
    List<Coordinate> getSteps();

}
