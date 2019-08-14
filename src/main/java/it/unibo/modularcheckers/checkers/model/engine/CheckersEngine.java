package it.unibo.modularcheckers.checkers.model.engine;

import java.io.IOException;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Predicate;
import java.util.stream.Collectors;

import it.unibo.modularcheckers.checkers.model.piece.King;
import it.unibo.modularcheckers.model.Chessboard;
import it.unibo.modularcheckers.model.Color;
import it.unibo.modularcheckers.model.Coordinate;
import it.unibo.modularcheckers.model.Player;
import it.unibo.modularcheckers.model.engine.AbstractEngine;
import it.unibo.modularcheckers.model.engine.GameStatus;
import it.unibo.modularcheckers.model.engine.StepTreeBuilder;
import it.unibo.modularcheckers.model.move.Step;
import it.unibo.modularcheckers.model.move.Tree;
import it.unibo.modularcheckers.model.moveset.CheckersStepTreeFilter;
import it.unibo.modularcheckers.model.moveset.StepTreeFilter;
import it.unibo.modularcheckers.model.piece.PieceType;
import it.unibo.modularcheckers.util.GameDataDeserializer;

/**
 * The Engine designated to play the game "Checkers".
 */
public class CheckersEngine extends AbstractEngine {

    /**
     * Counts the moves that any Color do without eating something, for tie
     * condition.
     */
    private final Map<Color, Integer> movesCounter;

    private final StepTreeFilter treeFilter;

    private final StepTreeBuilder treeBuilder;

    /** Max Number of moves before a Tie condition. */
    private static final int MOVES_BEFORE_TIE = 40;

    /**
     * Uses super Constructor; added only a move counter for the Checker game rule.
     * 
     * @param logicBoard the board configuration.
     * @param colorList  The ordered list of colors.
     * @param playerList The ordered list of players.
     */
    public CheckersEngine(final Chessboard logicBoard, final List<Color> colorList, final List<Player> playerList) {
        super(logicBoard, colorList, playerList);
        this.movesCounter = colorList.stream().collect(Collectors.toMap(c -> c, c -> 0));
        this.treeBuilder = new CheckersStepTreeBuilder(colorList.get(1));
        this.treeFilter = new CheckersStepTreeFilter();
    }

    /**
     * Same as the other constructor, but the configuration are taken from an XML
     * file.
     * 
     * @param playerList the players of the game.
     * @throws IOException if the deserialzation fails.
     */
    public CheckersEngine(final List<Player> playerList) throws IOException {
        this(GameDataDeserializer.deserializeCheckersBoard(), GameDataDeserializer.deserializeColor(), playerList);
    }

    /*
     * A winner is declared if only a color have any piece left on the board.
     * 
     * @see it.unibo.modularcheckers.model.engine.AbstractEngine#winCondition()
     */
    @Override
    protected Set<Player> winCondition() {
        if (getPiecesOnBoard().values().stream().filter(l -> !l.isEmpty()).count() == 1) {
            setStatus(GameStatus.PLAYER_WON);
            final Color winnerColor = getPiecesOnBoard().keySet().stream()
                    .filter(c -> !getPiecesOnBoard().get(c).isEmpty()).findFirst().get();
            getWinners().add(getPlayers().get(winnerColor));
        } else if (this.movesCounter.values().stream().anyMatch(v -> v >= MOVES_BEFORE_TIE)) {
            setStatus(GameStatus.TIE);
            getPlayers().keySet().stream().filter(c -> !getPiecesOnBoard().get(c).isEmpty())
                    .map(c -> getPlayers().get(c)).forEach(p -> getWinners().add(p));
        }
        return getWinners();
    }

    @Override
    /**
     * {@inerithDoc}
     * 
     * @param condition In this case, if the actual color ate something, the counter
     *                  resets.
     */
    protected void checkIfSomeoneDied(final boolean condition) {
        if (condition) {
            this.movesCounter.replace(getActualTurn(), 0);
        } else {
            this.movesCounter.replace(getActualTurn(), this.movesCounter.get(getActualTurn()) + 1);
        }
    }

    /**
     * {@inheritDoc}
     */
    @Override
    protected void replacePieces() {
        placeKings(c -> c.getY() == getLogicBoard().getSize().getY() - 1, Color.WHITE);
        placeKings(c -> c.getY() == 0, Color.BLACK);
    }

    /**
     * place Kings instead of men in certain coordinates of the board.
     * 
     * @param whereToReplace the predicate containing the filter to select the
     *                       coordinates where to replace the pieces.
     * @param colorOfKings   the color of
     */
    private void placeKings(final Predicate<Coordinate> whereToReplace, final Color colorOfKings) {
        getLogicBoard().getBlocks().keySet().stream().filter(whereToReplace)
                .filter(c -> getLogicBoard().getBlock(c).getPiece().isPresent())
                .filter(c -> getLogicBoard().getBlock(c).getPiece().get().getType().equals(PieceType.MAN))
                .filter(c -> getLogicBoard().getBlock(c).getPiece().get().getColor().equals(colorOfKings))
                .forEach(c -> getLogicBoard().getBlock(c).setPiece(new King(colorOfKings)));
    }

    /**
     * {@inheritDoc}
     */
    @Override
    protected Tree<Step> buildTree(final Coordinate coord) {
        return treeBuilder.build(getLogicBoard(), coord);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    protected Map<Coordinate, Tree<Step>> filterSteps(final Map<Coordinate, Tree<Step>> treeMap) {
        return treeFilter.filter(treeMap, getLogicBoard(), getActualTurn());
    }

}
