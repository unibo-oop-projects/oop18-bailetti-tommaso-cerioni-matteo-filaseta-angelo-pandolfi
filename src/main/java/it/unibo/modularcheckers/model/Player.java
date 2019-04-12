package it.unibo.modularcheckers.model;

import java.util.Set;

/** The Players playing the game.
 */
public interface Player {

    /** Get the name of the Player.
     * @return A string containing the name of the Player.
     */
    String getName();

    /** The player chooses one of the possible moves for the piece selected.
     *  All the possible moves are passed by the Engine, using the method
     *  {@link it.unibo.modularcheckers.engine.Engine#getAvailableMoves(Coordinate)}.
     *  The move chosen is then sent again to the Engine, which will use it in the method
     *  {@link it.unibo.modularcheckers.engine.Engine#makeMove(Move)} to make the move.
     * @param possibleMoves The set containing all the possible moves.
     * @return The move choosen by the player.
     */
    Move chooseMove(Set<Move> possibleMoves);


}
