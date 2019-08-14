package it.unibo.modularcheckers.model;

import java.util.List;
import java.util.Optional;
import java.util.Set;

import it.unibo.modularcheckers.model.move.Step;

/**
 * Random player. The move to execute is chosen randomly.
 */
public class RandomPlayer extends AbstractPlayer implements BotPlayer {

    /**
     * Superclass constructor.
     * 
     * @param playerName the player name.
     */
    public RandomPlayer(final String playerName) {
        super(playerName);
    }

    /**
     * The piece is chosen randomly. {@inheritDoc}
     *
     */
    @Override
    public Optional<Coordinate> selectedPiece(final Chessboard chessboard, final Set<Coordinate> movablePieces) {
        final Optional<Coordinate> chosenPiece = movablePieces.stream().findAny();
        if (chosenPiece.isEmpty()) {
            throw new IllegalStateException("No pieces can move.");
        }
        return chosenPiece;
    }

    /**
     * Return a random decision. There will always be a child. When the move is
     * created the check is on the the children of the Tree returned. No more checks
     * are required here. {@inheritDoc}.
     */
    @Override
    public Coordinate chooseStep(final Chessboard chessboard, final List<Step> steps) {
        return steps.stream().map(s -> s.getCoordinate()).findAny().get();
    }

}
