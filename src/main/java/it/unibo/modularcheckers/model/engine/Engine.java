package it.unibo.modularcheckers.model.engine;

import java.util.List;
import java.util.Map;
import java.util.Set;

import com.google.common.base.Optional;

import it.unibo.modularcheckers.model.Block;
import it.unibo.modularcheckers.model.Chessboard;
import it.unibo.modularcheckers.model.Coordinate;
import it.unibo.modularcheckers.model.Pair;
import it.unibo.modularcheckers.model.Player;
import it.unibo.modularcheckers.model.move.Step;
import it.unibo.modularcheckers.model.move.Tree;

/**
 * Engine is an Interface that model a sort of "referee" for every game played.
 * The rule-set is chosen based on the game, and any move can be executed only
 * if the Engine decide it is legal.
 */
public interface Engine {

    /**
     * This method is called to return the Board status in a certain situation.
     * 
     * @return the Board status.
     */
    Chessboard getLogicBoard();

    /**
     * This method is called to return the player that needs to choose the move to
     * do.
     * 
     * @return the Player whose turn is now.
     */
    Player getActualPlayer();

    /**
     * Calculate the Tree of Steps for every piece on the board of the actualTurn
     * color.
     * 
     * @return A map where every piece in that coordinate have its relative
     *         Step-Tree.
     */
    Map<Coordinate, Tree<Step>> calculateAllSteps();

    /**
     * Return the specific Tree of steps of a Piece.
     * 
     * @param coordSelected The Coordinate of the piece chosen.
     * @return An Optional tree containing the steps of the piece chosen. Optional
     *         empty if not present.
     */
    Optional<Tree<Step>> getStepTreeFromCoord(Coordinate coordSelected);

    /**
     * Execute the steps chosen by the player. (Method ChooseStep)
     * 
     * @param steps X: the step containing the coordinate where the piece is. Y: The
     *              step containing the coordinate where to move.
     * @return A list of the changes happened on the chessboard.
     */
    List<Pair<Coordinate, Block>> executeStep(Pair<Step, Step> steps);

    /**
     * Called when the Tree of step is over. Adds the move to the History, skips to
     * the next Turn and calculates all the new StepTrees.
     */
    void moveFinished();

    /**
     * Start the game.
     */
    void start();

    /**
     * Removes all the pieces of the player that decide to surrender.
     */
    void surrender();

    /**
     * Select a piece to move on the Chessboard.
     * 
     * @param movablePieces A set containing all the coordinates of the pieces that
     *                      can move on the Chessboard.
     * @return the coordinate of the piece that will move.
     */
    Optional<Coordinate> selectedPiece(Set<Coordinate> movablePieces);

    /**
     * The player choose the step from all the possible pool of legal steps. Note: A
     * move is made of 2 or more steps.
     * 
     * @param allSteps a tree containing all the possible steps.
     * @return A pair of step, the first is the actual position, the second is the
     *         step chosen.
     * 
     */
    Pair<Step, Step> chooseStep(Tree<Step> allSteps);

}
