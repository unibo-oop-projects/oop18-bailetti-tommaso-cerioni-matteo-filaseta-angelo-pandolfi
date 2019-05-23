package it.unibo.modularcheckers.model;

import java.util.List;
import java.util.Map;

import it.unibo.modularcheckers.model.move.Step;

/**
 * Random player. The move to execute is chosen randomly.
 */
public class AIPlayer extends AbstractPlayer {

    /**
     * Superclass constructor.
     * @param playerName the player name.
     */
    public AIPlayer(final String playerName) {
        super(playerName);
    }

    @Override
    /**
     * Return a random decision.
     */
    public Pair<Coordinate, Step> chooseStep(final Map<Coordinate, List<Step>> allSteps) {
        return allSteps.entrySet().stream().filter(e -> !e.getValue().isEmpty()).
        map(e -> new Pair<>(e.getKey(), e.getValue().stream().findAny().get())).findAny().get();

    }

}
