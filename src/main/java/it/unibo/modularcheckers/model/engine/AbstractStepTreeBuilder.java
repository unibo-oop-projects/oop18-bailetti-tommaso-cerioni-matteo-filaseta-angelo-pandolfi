package it.unibo.modularcheckers.model.engine;

import com.google.common.base.Optional;

import it.unibo.modularcheckers.model.Block;
import it.unibo.modularcheckers.model.Chessboard;
import it.unibo.modularcheckers.model.Coordinate;
import it.unibo.modularcheckers.model.move.Step;
import it.unibo.modularcheckers.model.move.Tree;
import it.unibo.modularcheckers.model.piece.Piece;

/**
 * StepTree abstract implementation.
 */
public abstract class AbstractStepTreeBuilder implements StepTreeBuilder {
    protected Chessboard chessboard;
    protected Block block;
    protected Piece piece;
    protected Coordinate coordinate;

    /**
     * {@inheritDoc}
     */
    @Override
    public Tree<Step> build(final Chessboard chessboard, final Coordinate coordinate) {
        this.chessboard = chessboard;
        this.coordinate = coordinate;
        this.block = chessboard.getBlock(coordinate);

        Optional<Piece> optionalPiece = this.block.getPiece();
        if (!optionalPiece.isPresent()) {
            throw new IllegalStateException();
        }
        this.piece = optionalPiece.get();

        return this.generateTreeStep();
    }

    /**
     * Convert the relative moveset to the absolute Tree of step.
     * @return the absolute Tree of step
     */
    protected abstract Tree<Step> generateTreeStep();
}
