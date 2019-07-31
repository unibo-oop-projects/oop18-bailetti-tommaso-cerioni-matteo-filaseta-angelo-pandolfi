package it.unibo.modularcheckers.controller;

import java.util.List;

import it.unibo.modularcheckers.engine.CheckersEngine;
import it.unibo.modularcheckers.engine.Engine;
import it.unibo.modularcheckers.model.GameType;
import it.unibo.modularcheckers.model.Player;

/**
 * Basic implementation of GameLoop. This class is the implementation of the
 * controller part in the MVC pattern.
 */
public class GameLoopImpl implements GameLoop {

    private final Engine engine;

    /**
     * Create the GameLoop and choose the engine to use.
     * 
     * @param players the Player list, used to create the engine.
     * @param game    the game to be played.
     */
    public GameLoopImpl(final List<Player> players, final GameType game) {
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
     * Start the gameLoop.
     */
    @Override
    public void startLoop() {
        getEngine().start();
        // TODO View part.
    }

    /**
     * {@inheritDoc}
     */
    public final void surrender() {
        getEngine().surrender();
        // TODO View part.
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void selectPiece() {
        // TODO everything.

    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void makeStepChosen() {
        // TODO everything.

    }

}
