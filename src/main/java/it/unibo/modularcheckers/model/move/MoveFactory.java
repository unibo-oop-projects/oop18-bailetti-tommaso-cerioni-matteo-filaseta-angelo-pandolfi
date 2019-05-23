package it.unibo.modularcheckers.model.move;

/**
 * Factory to create moves.
 */
public interface MoveFactory {

    /** 
     * Add a step to the move.
     * @param step the step to add.
     */
    void addStep(Step step);

    /**
     * Removes the last step inserted.
     */
    void removeStep();

    /**
     * Delete all the steps of the list.
     */
    void resetMove();

    /**
     * Get the move generated.
     * @return The move generated.
     */
    Move returnMove();
}
