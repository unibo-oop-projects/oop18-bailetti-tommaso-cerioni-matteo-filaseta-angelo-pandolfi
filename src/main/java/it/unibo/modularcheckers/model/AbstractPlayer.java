package it.unibo.modularcheckers.model;

import java.util.Set;

/** 
 */
public abstract class AbstractPlayer implements Player {

    private final String playerName;

    /** Sole constructor.
     * @param playerName The name to give to the player.
     */
    public AbstractPlayer(final String playerName) {
        this.playerName = playerName;
    }

    /** Get the Player name.
     * @return the Player name. 
     */
    public final String getPlayerName() {
        return playerName;
    }

    /** The move is chosen based on the type of the player (Human, AI, etc.).
     *  @param possibleMoves all the possible moves of the piece selected.
     *  @return the move chosen by the player.
     */
    public abstract Move chooseMove(Set<Move> possibleMoves);

}
