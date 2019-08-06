package it.unibo.modularcheckers.model.move;

import java.util.stream.Stream;

import it.unibo.modularcheckers.model.Coordinate;

public interface MoveSetCalculator {

    /**
     * Invert the Y value of the stream, for the player on the opposite side of the
     * ChessBoard. This is used only for some pieces.
     * 
     * @param steps the Stream with all the coordinate.
     * @return a Stream with all the Y value inverted (* -1).
     */
    Stream<Coordinate> invert(Stream<Coordinate> steps);

    /**
     * Discards the coordinate that are not possible.
     * 
     * @param steps the Stream with all the coordinate.
     * @return a Stream without the coordinates that are not possible.
     */
    Stream<Coordinate> discard(Stream<Coordinate> steps);

}
