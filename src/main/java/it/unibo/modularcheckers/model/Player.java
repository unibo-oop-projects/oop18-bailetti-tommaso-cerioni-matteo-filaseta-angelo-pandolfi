package it.unibo.modularcheckers.model;

import it.unibo.modularcheckers.model.move.Step;
import it.unibo.modularcheckers.model.move.Tree;

/**
 * The Players playing the game.
 */
public interface Player {

    /**
     * Get the name of the Player.
     * 
     * @return A string containing the name of the Player.
     */
    String getName();

    /**
     * The player choose the step from all the possible pool of legal steps. Note: A
     * move is made of 2 or more steps, {
     * 
     * @param allSteps a tree containing all the possible steps.
     * @return a child of allSteps, which is the step chosen by the player.
     * 
     */
    Tree<Step> chooseStep(Tree<Step> allSteps);
}
