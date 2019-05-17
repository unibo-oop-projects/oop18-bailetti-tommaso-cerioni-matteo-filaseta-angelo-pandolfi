package it.unibo.modularcheckers.engine;

import java.util.Set;
import it.unibo.modularcheckers.model.Coordinate;
import it.unibo.modularcheckers.model.Color;
import it.unibo.modularcheckers.model.Move;
import it.unibo.modularcheckers.model.Player;

/**Engine is an Interface that model a sort of "referee" for every game played.
 * The rule-set is chosen based on the game, and any move can be executed only if the Engine
 * decide it is legal.
 */
public interface Engine {

    /** A piece on a board is able to do more than just one move. 
     * @param coordinate The coordinate of the chosen piece.
     * @return A list containing all the possible moves doable by the selected piece.
     */
    Set<Move> getAvailableMoves(Coordinate coordinate);

    /** This method is called to know who's turn is it.
     * @return The Color that has to do the move in the turn in which this method is called.
     */
    Color getActualTurn();

    /** After the method {@link #getAvailableMoves(Coordinate) getAvailableMoves} is called,
     * a piece can do one of the moves returned by it. If the move is legal, this method can do it.
     * @param move The move that has to be done.
     */
    void makeMove(Move move);

    /** Undo the last move done. This is useful if a Player committed an error or just for practice.
     */
    void undoMove();

    /** Check if the game ended, turn by turn.
     * @return An Empty Set if there's no winner yet, a set with only one Player if someone won, 
     * or a Set with more Players if there was a Tie. 
     */
    Set<Player> winCondition();
    
    /** Removes all the pieces of the player that decide to surrender.
     */
    void surrender();

}
