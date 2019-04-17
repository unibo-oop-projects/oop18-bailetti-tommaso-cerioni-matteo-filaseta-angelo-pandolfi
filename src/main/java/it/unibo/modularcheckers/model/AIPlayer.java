package it.unibo.modularcheckers.model;

import java.util.Optional;
import java.util.Set;
import it.unibo.modularcheckers.exception.NoMovesException;

/** A player that choose the move randomly.
 */
public class AIPlayer extends AbstractPlayer {

    /**
     * Sole constructor. Same as the Superclass constructor.
     * @param playerName The name of the player.
     */
    public AIPlayer(final String playerName) {
        super(playerName);
    }

    /*
     * The move is chosen randomly from the Set containing all the possible moves.
     * @see it.unibo.modularcheckers.model.AbstractPlayer#chooseMove(java.util.Set)
     */
    @Override
    public Move chooseMove(final Set<Move> possibleMoves) {
        final Optional<Move> moveChosen = possibleMoves.stream().findAny();
        if (moveChosen.isPresent()) {
            return moveChosen.get();
        }
        throw new NoMovesException();
    }

}
