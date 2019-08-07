package it.unibo.modularcheckers.model.moveset;

import it.unibo.modularcheckers.model.Coordinate;

public interface CoordinateStreamFactory extends StreamFactory<Coordinate> {

    /**
     * Sums the passed coordinate to every element of the stream.
     * 
     * @param coord the coordinate to add to each element in the stream.
     */
    public void translate(Coordinate coord);

    /**
     * Invert the Y value of the stream, for the player on the opposite side of the
     * ChessBoard. This is used only for some pieces.
     * 
     * @param steps the Stream with all the coordinate.
     * @return a Stream with all the Y value inverted (* -1).
     */
    public void invertY();

    /**
     * Delete every entry that have an higher value than X and Y in the coordinate.
     * The value is not included.
     * 
     * @param maxX the maximum value of X in a coordinate
     * @param maxY the maximum value of Y in a coordinate.
     */
    public void exclude(int maxX, int maxY);
}
