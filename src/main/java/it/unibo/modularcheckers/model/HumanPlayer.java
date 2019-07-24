package it.unibo.modularcheckers.model;

import it.unibo.modularcheckers.model.move.Step;
import it.unibo.modularcheckers.model.move.Tree;

/**
 * Implementation of Player. He needs to interact with the view to choose the
 * move.
 */
public class HumanPlayer extends AbstractPlayer {

    /**
     * Superclass constructor.
     * 
     * @param playerName the player name.
     */
    public HumanPlayer(final String playerName) {
        super(playerName);
    }

    /**
     * Return the step chosen by the player that interact with the view.
     */
    @Override
    public final Tree<Step> chooseStep(final Tree<Step> allSteps) {
        // TODO Auto-generated method stub
        return null;
    }

}
