package it.unibo.modularcheckers.model;

import it.unibo.modularcheckers.model.move.Step;
import java.util.List;
import java.util.Map;

/** The Players playing the game.
 */
public interface Player {

    /** Get the name of the Player.
     * @return A string containing the name of the Player.
     */
    String getName();

    /**
     * The player choose the step from all the possible pool of legal steps.
     * @param allSteps a Map representing all the possible legal steps of all the pieces of the player.
     * @return the Step chosen.
     */
    Pair<Coordinate, Step> chooseStep(Map<Coordinate, List<Step>> allSteps);
}
