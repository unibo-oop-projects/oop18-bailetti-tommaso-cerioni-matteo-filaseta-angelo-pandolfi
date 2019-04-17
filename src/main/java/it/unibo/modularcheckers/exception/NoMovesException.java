package it.unibo.modularcheckers.exception;

/**
 * Exception thrown when a Player try to move a piece that is unable to move.
 */
public class NoMovesException extends IllegalStateException {

    private static final long serialVersionUID = -5913500649101770805L;

    @Override
    public final String toString() {
        return "NoMovesException: The chosen piece can't move anywhere!";
    }

}
