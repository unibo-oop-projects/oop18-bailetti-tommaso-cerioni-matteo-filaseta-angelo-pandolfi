package it.unibo.modularcheckers.model.move;

/**
 * Factory to create moves.
 */
public interface MoveFactory {

    /**
     * Add a step to the move.
     * 
     * @param step the step to add.
     */
    void addStep(Step step);

    /**
     * Removes the last step inserted.
     * 
     * @return the Step removed.
     */
    Step removeStep();

    /**
     * Delete all the steps of the list.
     */
    void resetMove();

    /**
     * Get the move generated.
     * 
     * @return The move generated.
     */
    Move returnMove();

    /**
     * Create a Move from a Tree. Note that every node of the tree can't have more
     * than one son.
     * 
     * @param stepTree the not-balanced-at-all tree.
     * @return The move generated.
     */
    Move fromTree(Tree<Step> stepTree);
}
