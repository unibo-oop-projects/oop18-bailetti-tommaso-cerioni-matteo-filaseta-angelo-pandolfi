package it.unibo.modularcheckers.engine;

import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

import it.unibo.modularcheckers.model.Chessboard;
import it.unibo.modularcheckers.model.Color;
import it.unibo.modularcheckers.model.Coordinate;
import it.unibo.modularcheckers.model.History;
import it.unibo.modularcheckers.model.Move;
import it.unibo.modularcheckers.model.MoveImpl;
import it.unibo.modularcheckers.model.Piece;
import it.unibo.modularcheckers.model.Player;

/** The abstract Engine can be subclassed to create Engines with different rule-set.
 *
 */ 
public abstract class AbstractEngine implements Engine {
    /** The board situation. */
    private final Chessboard logicBoard;
    /** The history of the game. */
    private final History history;
    /** Every color is associated to a Player. */
    private final Map<Color, Player> players;
    /** Pieces that are NOT on board for each player. */
    private final Map<Color, List<Piece>> piecesRemoved;
    /** The turns sequence. */
    private final Iterator<Color> turns;
    /** The actual turn. */
    private Color actualTurn;
    /** Status of the Game. */
    private GameStatus status;
    /**  Contains the Player that won, the players that tied, or nothing is game is still in progress.*/
    private final Set<Player> winners;

    /** Sole constructor. (For invocation by subclass constructors, typically implicit.)
     * @param logicBoard the board configuration.
     * @param colorList The ordered list of colors.
     * @param playerList The ordered list of players.
     */
    public AbstractEngine(final Chessboard logicBoard, final List<Color> colorList,
                          final List<Player> playerList) {
        if (colorList.size() != playerList.size()) {
            throw new IllegalArgumentException();
        }
        this.logicBoard = logicBoard;
        this.history = new History();
        this.players = IntStream.range(0, colorList.size()).boxed().
                collect(Collectors.toMap(i -> colorList.get(i), i -> playerList.get(i)));
        this.piecesRemoved = colorList.stream().collect(Collectors.toMap(c -> c, c -> Collections.emptyList()));
        this.turns = Stream.generate(colorList::stream).flatMap(c -> c).iterator();
        this.actualTurn = turns.next();
        this.setStatus(GameStatus.IN_PROGRESS);
        this.winners = Collections.emptySet();
    }

    @Override
    public abstract Set<Move> getAvailableMoves(Coordinate coordinate);

    @Override
    public final void makeMove(final Move move) {

    }

    /** Additional controls based on the game. Called at the end of every Move made.
     * @param condition to check a certain situation, for example if a piece is eaten
     */
    protected abstract void afterMove(boolean condition);

    @Override
    public final void undoMove() {
        final List<Coordinate> moveCoord = this.history.undoLastMove().getSteps();
        final Coordinate lastCoordinate = moveCoord.remove(moveCoord.size() - 1);
        final Piece pieceToMove = this.logicBoard.getBlock(lastCoordinate).getPiece().get();
        this.logicBoard.getBlock(moveCoord.get(moveCoord.size() - 1)).setPiece(pieceToMove);
        //TODO revive dead pieces
        if (moveCoord.size() >= 2) { //if there were more than 2 coordinate in the move
            this.history.setMove(new MoveImpl(moveCoord));
        }
        IntStream.range(0, players.size() - 1).boxed().forEach(p -> turns.next()); //reset turn
    }

    @Override
    public abstract Set<Player> winCondition();

    @Override
    public final void surrender() {
        getLogicBoard().getBlocks().keySet().stream().
            filter(k -> getLogicBoard().getBlock(k).getPiece().isPresent()).
            filter(k -> getLogicBoard().getBlock(k).getPiece().get().getColor().equals(getActualTurn())).
            forEach(k -> getLogicBoard().getBlock(k).removePiece());
    }
    // GETTERS AND SETTERS METHOD

    /**
     * @return the logicBoard
     */
    protected Chessboard getLogicBoard() {
        return logicBoard;
    }

    /**
     * @return the history
     */
    protected History getHistory() {
        return history;
    }

    /**
     * @return the players
     */
    protected Map<Color, Player> getPlayers() {
        return players;
    }

    /**
     * @return the piecesOnBoard
     */
    protected Map<Color, List<Piece>> getPiecesOnBoard() {
        Map<Color, List<Piece>> piecesOnBoard;
        piecesOnBoard = getPlayers().keySet().stream().collect(Collectors.toMap(c -> c, c -> Collections.emptyList()));
        logicBoard.getBlocks().values().stream().filter(b -> b.getPiece().
                   isPresent()).map(b -> b.getPiece().get()).forEach(p -> piecesOnBoard.get(p.getColor()).add(p));
        return piecesOnBoard;
    }

    /**
     * @return the piecesRemoved
     */
    protected Map<Color, List<Piece>> getPiecesRemoved() {
        return piecesRemoved;
    }

    /**
     * @return the turns
     */
    protected Iterator<Color> getTurns() {
        return turns;
    }

    /**
     * @param actualTurn the actualTurn to set
     */
    protected void setActualTurn(final Color actualTurn) {
        this.actualTurn = actualTurn;
    }

    /**
     * @return the actualTurn
     */
    @Override
    public final Color getActualTurn() {
        return actualTurn;
    }

    /**
     * @return the status.
     */
    protected final GameStatus getStatus() {
        return status;
    }

    /**
     * @param status the updated status.
     */
    protected final void setStatus(final GameStatus status) {
        this.status = status;
    }

    /**
     * @return the winners
     */
    protected Set<Player> getWinners() {
        return winners;
    }

}
