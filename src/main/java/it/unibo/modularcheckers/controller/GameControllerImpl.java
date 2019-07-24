package it.unibo.modularcheckers.controller;

import java.util.List;

import it.unibo.modularcheckers.model.GameType;
import it.unibo.modularcheckers.model.Player;

/**
 * Basic game controller implementation.
 */
public class GameControllerImpl implements GameController {

    private final GameLoop gameLoop;

    /**
     * Constructor to create the GameLoop.
     * 
     * @param players the players which play the game.
     * @param game    the game to play, used to create the Engine. NOTE: At the
     *                moment it is only possible to use the Engine that corresponds
     *                to the GameLoop type.
     */
    public GameControllerImpl(final List<Player> players, final GameType game) {
        super();
        switch (game) {
        case CHECKERS:
            this.gameLoop = new CheckersGameLoop(players, game);
            break;
        case CHESS:
            throw new IllegalArgumentException("Function not yet implemented.");
        default:
            throw new IllegalArgumentException("Unknown Game.");
        }

    }

    @Override
    public final void startGame() {
        this.gameLoop.startLoop();
    }

    @Override
    public void endGame() {
        // TODO, is this needed
    }
}
