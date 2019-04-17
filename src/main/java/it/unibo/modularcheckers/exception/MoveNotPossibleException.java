package it.unibo.modularcheckers.exception;

import it.unibo.modularcheckers.model.Move;

/**
 * Exception thrown when a player try to make an impossible move.
 */
public class MoveNotPossibleException extends IllegalArgumentException {

    private final Move move;

    private static final long serialVersionUID = -1310760438462576088L;

    /**
     * Sole Constructor.
     * @param move the non-possible move.
     */
    public MoveNotPossibleException(final Move move) {
        super();
        this.move = move;
    }

    @Override
    public final String toString() {
        return "MoveNotPossibleException : The move " + move.toString() + " is not possible!\n";
    }
}
