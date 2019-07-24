package it.unibo.modularcheckers.engine;

import it.unibo.modularcheckers.model.Color;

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
     * Start the game.
     */
    void start();

    /**
     * Removes all the pieces of the player that decide to surrender.
     */
    void surrender();

}
