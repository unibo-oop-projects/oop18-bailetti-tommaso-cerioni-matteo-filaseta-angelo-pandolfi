package it.unibo.modularcheckers.controller;

import java.util.List;

import it.unibo.modularcheckers.model.GameType;
import it.unibo.modularcheckers.model.Player;

/**
 * The Checkers GameLoop class. Notable facts: 1) A move is made of >=2 steps.
 * 2) A man that arrives on the opponent's King row becomes a King.
 */
public class CheckersGameLoop extends AbstractGameLoop {

    /**
     * 
     * @param players the player List, used to create the Engine.
     * @param game    the game to play, for engine creation.
     */
    public CheckersGameLoop(final List<Player> players, final GameType game) {
        super(players, game);
    }

    @Override
    public void startLoop() {
        // TODO
    }

}
