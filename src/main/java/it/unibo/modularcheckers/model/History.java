package it.unibo.modularcheckers.model;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/**
 * Tracks all of the movements in the game.
 */
public class History {

    private final List<Move> actions;
    private int currentMove;

    /**
     * Constructs an empty list of Moves.
     */
    public History() {
        this.actions = new ArrayList<Move>();
        this.currentMove = 0;
    }

    /**
     * Returns the move in the current position.
     *
     * @param index index of the element to return
     * @return the element specified by the index
     */
    public Move getMove(final int index) {
        return this.actions.get(index);
    }

    /**
     * Returns the last move in the List.
     *
     * @return last element of the List
     */
    public Move getLastMove() {
        return getMove(this.currentMove);
    }

    /**
     * Sets the next move to the bottom of the List.
     *
     * @param move the move to be added to bottom
     */
    public void setMove(final Move move) {
        this.actions.add(move);
        this.currentMove++;
    }

    /**
     * Returns the iterator for the moves list.
     *
     * @return Iterator of the list
     */
    public Iterator<Move> getIterator() {
        return this.actions.iterator();
    }

    /**
     * Inserts the move in the index, destroying every Move done afterwards.
     *
     * @param move move to be added to the list
     * @param index index of the list where the move should be inserted
     */
    public void setMove(final Move move, final int index) {
        this.actions.subList(index, this.currentMove).clear();
        setMove(move);
    }
}
