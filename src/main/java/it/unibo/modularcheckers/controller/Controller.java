package it.unibo.modularcheckers.controller;

import java.util.List;
import java.util.Map;

import it.unibo.modularcheckers.model.GameType;
import it.unibo.modularcheckers.model.Player;
import it.unibo.modularcheckers.model.PlayerType;

/**
 * The game controller.
 */
public interface Controller {

    /**
     * Players are created and returned in a list.
     * 
     * @param players A map containing the names (String) and the types (PlayerType)
     *                of the players.
     * @return A list containing the players inserted.
     */
    List<Player> insertPlayers(Map<String, PlayerType> players);

    /**
     * Create the instance of the game chosen.
     * 
     * @param game the game chosen in the view.
     */
    void createNewGame(GameType game);

    /**
     * Start the game loop.
     */
    void startGame();

    /**
     * Kill the game loop.
     */
    void endGame();
}
