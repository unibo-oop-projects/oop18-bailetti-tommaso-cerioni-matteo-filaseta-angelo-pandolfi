package it.unibo.modularcheckers.controller;

import java.util.List;

import it.unibo.modularcheckers.engine.CheckersEngine;
import it.unibo.modularcheckers.engine.Engine;
import it.unibo.modularcheckers.model.GameType;
import it.unibo.modularcheckers.model.Player;

/**
 * Abstract class for GameLoop. Only the constructor is in common. It's possible
 * to use a specific type of Engine but play with a different loop ( for
 * example, play Checkers with Chess rule, etc.)
 */
public abstract class AbstractGameLoop implements GameLoop {

    private final Engine engine;

    /**
     * Create the GameLoop and choose the engine to use.
     * 
     * @param players the Player list, used to create the engine.
     * @param game    the game to be played.
     */
    public AbstractGameLoop(final List<Player> players, final GameType game) {
        switch (game) {
        case CHECKERS:
            this.engine = new CheckersEngine(players);
            break;
        case CHESS:
            throw new IllegalArgumentException("Function not yet implemented.");
        default:
            throw new IllegalArgumentException("Unknown Game.");

        }
    }

    /**
     * @return the Engine of the GameLoop.
     */
    public final Engine getEngine() {
        return engine;
    }

    /**
     * Start the gameLoop. It changes on the implementation.
     */
    @Override
    public abstract void startLoop();

}
