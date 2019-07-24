package it.unibo.modularcheckers.controller;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import it.unibo.modularcheckers.model.AIPlayer;
import it.unibo.modularcheckers.model.GameType;
import it.unibo.modularcheckers.model.HumanPlayer;
import it.unibo.modularcheckers.model.Player;
import it.unibo.modularcheckers.model.PlayerType;

/**
 * Basic controller implementation.
 */
public class GameControllerImpl implements Controller {

    private GameLoop gameLoop;

    @Override
    public final List<Player> insertPlayers(final Map<String, PlayerType> players) {
        return players.entrySet().stream()
                .map(e -> e.getValue().equals(PlayerType.HUMAN_PLAYER) ? new HumanPlayer(e.getKey())
                        : new AIPlayer(e.getKey()))
                .collect(Collectors.toList());
    }

    @Override
    public void createNewGame(final GameType game) {
        // TODO
    }

    @Override
    public final void startGame() {
        this.gameLoop.startLoop();
    }

    @Override
    public void endGame() {
    }
}
