package it.unibo.modularcheckers.model.piece;

import it.unibo.modularcheckers.model.Color;

/**
 * AbstractPiece implementing getColor.
 */
public abstract class AbstractPiece implements Piece {

    private final Color color;

    /**
     * 
     * @param color is the color of the piece.
     */
    public AbstractPiece(final Color color) {
        this.color = color;
    }

    /**
     * @return the color
     */
    public Color getColor() {
            return color;
    }



}
