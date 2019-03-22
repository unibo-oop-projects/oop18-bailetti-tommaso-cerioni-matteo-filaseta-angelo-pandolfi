package it.unibo.modularcheckers.engine;

import java.util.List;
import java.util.Optional;

/**Engine is an Interface that model a sort of "referee" for every game played.
 * The rule-set is chosen based on the game, and any move can be executed only if the Engine
 * decide it is legal
 */
public interface Engine {

    /** A piece on a board is able to do more than just one move. 
     * @param coordinate The coordinate of the chosen piece.
     * @return A list containing all the possible moves doable by the selected piece.
     */
    List<Move> getAvailableMoves(Coordinate coordinate);

    /** This method is called to know who's turn is it.
     * @return The Color that has to do the move in the turn in which this method is called.
     */
    Color getTurno();

    /** After the method {@link #getAvailableMoves(Coordinate) getAvailableMoves} is called,
     * a piece can do one of the moves returned by it. If the move is legal, this method can do it.
     * @param coordinate The coordinate of the piece to move.
     * @param move The move that has to be done.
     */
    void makeMove(Coordinate coordinate, Move move);

    /** Start the game.
     */
    void start();

    /** Undo the last move done. This is useful if a Player committed an error or just for practice.
     */
    void undoMove();

    /** Check if a player won the game, turn by turn.
     * @return An Optional<Empty> if there's no winner yet and an Optional<Player> instance if
     * a player matches the win condition. Note that the win condition is different in every game.
     */
    Optional<Player> winCondition();

}
