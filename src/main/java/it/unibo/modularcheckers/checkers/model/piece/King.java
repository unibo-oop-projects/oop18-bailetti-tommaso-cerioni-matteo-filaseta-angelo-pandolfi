package it.unibo.modularcheckers.checkers.model.piece;

import it.unibo.modularcheckers.model.Color;
import it.unibo.modularcheckers.model.MoveSet;
import it.unibo.modularcheckers.model.piece.AbstractPiece;
import it.unibo.modularcheckers.model.piece.PieceType;

/**
 * The King Piece class.
 */
public class King extends AbstractPiece {

    /**
     * Initialize a King.
     * @param color the color of the King.
     */
    public King(final Color color) {
        super(color);
    }
    /**
     * {@inheritDoc}
     */
    @Override
    public PieceType getType() {
        return PieceType.KING;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public MoveSet getMoveSet() {
        // TODO To implement by MattiCerio99xD!!1!!
        return null;
    }

}
