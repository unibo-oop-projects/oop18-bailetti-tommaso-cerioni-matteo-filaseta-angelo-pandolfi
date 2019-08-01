package it.unibo.modularcheckers.model;

/**
 *  Interface for the Piece class.
 */
public interface Piece {

    /**
     * Get the type of the piece.
     * @return type of the piece.
     */
    PieceType getType();

    /**
     * Get the color of the piece.
     * @return color of the piece.
     */
    Color getColor();

    /**
     * Get the relative moveSet of the piece.
     * @return the relative moveSet.
     */
    MoveSet getMoveSet();
}
