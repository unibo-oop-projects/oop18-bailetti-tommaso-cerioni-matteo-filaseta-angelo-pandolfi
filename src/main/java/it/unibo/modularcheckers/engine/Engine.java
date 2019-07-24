package it.unibo.modularcheckers.engine;

import it.unibo.modularcheckers.model.Color;
import it.unibo.modularcheckers.model.Pair;
import it.unibo.modularcheckers.model.move.Step;

/**
 * Engine is an Interface that model a sort of "referee" for every game played.
 * The rule-set is chosen based on the game, and any move can be executed only
 * if the Engine decide it is legal.
 */
public interface Engine {

    /**
     * This method is called to know who's turn is it.
     * 
     * @return The Color that has to do the move in the turn in which this method is
     *         called.
     */
    Color getActualTurn();

    /**
     * This method is called when a color ended its turn.
     * 
     * @return the next color in the turn iteration.
     */
    Color nextTurn();

    /**
     * Execute the steps chosen by the player. (Method ChooseStep)
     * 
     * @param steps X: the step containing the coordinate where the piece is. Y: The
     *              step containing the coordinate where to move.
     */
    void executeStep(Pair<Step, Step> steps);

    /**
     * Start the game.
     */
    void start();

    /**
     * Removes all the pieces of the player that decide to surrender.
     */
    void surrender();

    /**
     * Execute the step passed. This method can be called multiple time if a move is
     * made of more than 2 steps.
     * 
     * @param steps X: the position of the piece (dead pieces available for special
     *              modes) Y: the effective movement.
     */

}
