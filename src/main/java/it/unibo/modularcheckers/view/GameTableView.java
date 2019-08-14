package it.unibo.modularcheckers.view;

import java.util.List;

import it.unibo.modularcheckers.model.Block;
import it.unibo.modularcheckers.model.Coordinate;
import it.unibo.modularcheckers.model.Pair;

/**
 * Interface to interact with view.
 */
public interface GameTableView {

    /**
     * Set the next available moves.
     *
     * @param nextSteps next steps possible.
     */
    void setNextMoves(List<Coordinate> nextSteps);

    /**
     * Applies the changes from the chessboard to the view.
     *
     * @param changes list of block to be changed
     */
    void applyChanges(List<Pair<Coordinate, Block>> changes);
}
