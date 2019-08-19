package it.unibo.modularcheckers;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotEquals;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.stream.Collectors;

import org.junit.Test;

import it.unibo.modularcheckers.checkers.model.engine.CheckersStepTreeBuilder;
import it.unibo.modularcheckers.checkers.model.piece.King;
import it.unibo.modularcheckers.checkers.model.piece.Man;
import it.unibo.modularcheckers.model.Chessboard;
import it.unibo.modularcheckers.model.ChessboardImpl;
import it.unibo.modularcheckers.model.Color;
import it.unibo.modularcheckers.model.Coordinate;
import it.unibo.modularcheckers.model.Pair;
import it.unibo.modularcheckers.model.engine.StepTreeBuilder;
import it.unibo.modularcheckers.model.move.Step;
import it.unibo.modularcheckers.model.move.StepImpl;
import it.unibo.modularcheckers.model.move.StepTreeFactoryImpl;
import it.unibo.modularcheckers.model.move.Tree;
import it.unibo.modularcheckers.model.move.TreeFactory;
import it.unibo.modularcheckers.model.move.TreeImpl;
import it.unibo.modularcheckers.model.moveset.CheckersStepTreeFilter;
import it.unibo.modularcheckers.model.moveset.StepTreeFilter;

/**
 * Basic class test for StepTreeFilter. CHECKSTYLE: MagicNumber OFF
 */
public class StepTreeFilterTest {

    private StepTreeBuilder treeBuilder = new CheckersStepTreeBuilder(Color.BLACK);
    private StepTreeFilter treeFilter = new CheckersStepTreeFilter();

    /**
     * Test the map that doesn't need to be filtered.
     */
    @Test
    public void testNoChange() {
        Chessboard board = new ChessboardImpl();
        board.getBlock(new Coordinate(2, 0)).setPiece(new Man(Color.WHITE));
        board.getBlock(new Coordinate(4, 0)).setPiece(new Man(Color.WHITE));
        Map<Coordinate, Tree<Step>> unfiltered = board.getBlocks().keySet().stream()
                .filter(c -> board.getBlock(c).pieceExists())
                .collect(Collectors.toMap(c -> c, c -> treeBuilder.build(board, c)));
        Map<Coordinate, Tree<Step>> filtered = treeFilter.filter(unfiltered, board, Color.WHITE);
        assertEquals("No changes between the builded and the filtered", unfiltered, filtered);
    }

    /**
     * Test the map that has an eat step and a normal step.
     */
    @Test
    public void testDeleteSimpleEat() {
        Chessboard board = new ChessboardImpl();
        board.getBlock(new Coordinate(2, 0)).setPiece(new Man(Color.WHITE));
        board.getBlock(new Coordinate(3, 1)).setPiece(new Man(Color.BLACK));
        final Map<Coordinate, Tree<Step>> unfiltered = board.getBlocks().keySet().stream()
                .filter(c -> board.getBlock(c).pieceExists())
                .filter(c -> board.getBlock(c).getPiece().get().getColor().equals(Color.WHITE))
                .collect(Collectors.toMap(c -> c, c -> treeBuilder.build(board, c)));
        Map<Coordinate, Tree<Step>> filtered = treeFilter.filter(Collections.unmodifiableMap(unfiltered), board,
                Color.WHITE);
        assertNotEquals("No changes between the builded and the filtered", unfiltered, filtered);
    }

    /**
     * Test the king has not priority over the Man.
     */
    @Test
    public void testKingFilterPriority() {
        Chessboard board = new ChessboardImpl();
        board.getBlock(new Coordinate(4, 0)).setPiece(new King(Color.BLACK));
        board.getBlock(new Coordinate(5, 7)).setPiece(new Man(Color.BLACK));
        board.getBlock(new Coordinate(0, 0)).setPiece(new Man(Color.WHITE));
        Map<Coordinate, Tree<Step>> unfiltered = board.getBlocks().keySet().stream()
                .filter(c -> board.getBlock(c).pieceExists())
                .filter(c -> board.getBlock(c).getPiece().get().getColor().equals(Color.WHITE))
                .collect(Collectors.toMap(c -> c, c -> treeBuilder.build(board, c)));
        Map<Coordinate, Tree<Step>> filtered = treeFilter.filter(unfiltered, board, Color.BLACK);
        assertEquals("Must be no changes between the builded and the filtered", unfiltered, filtered);
    }

    /**
     * Test if the King can only eat where there are more pieces.
     */
    @Test
    public void testManConsecutiveEat() {
        Chessboard board = new ChessboardImpl();
        board.getBlock(new Coordinate(2, 0)).setPiece(new Man(Color.WHITE));
        board.getBlock(new Coordinate(3, 1)).setPiece(new Man(Color.BLACK));
        board.getBlock(new Coordinate(5, 3)).setPiece(new Man(Color.BLACK));
        Map<Coordinate, Tree<Step>> unfiltered = board.getBlocks().keySet().stream()
                .filter(c -> board.getBlock(c).pieceExists())
                .filter(c -> board.getBlock(c).getPiece().get().getColor().equals(Color.WHITE))
                .collect(Collectors.toMap(c -> c, c -> treeBuilder.build(board, c)));
        Map<Coordinate, Tree<Step>> filtered = treeFilter.filter(unfiltered, board, Color.BLACK);
        assertNotEquals("One Step is deleted.", unfiltered, filtered);
    }

    /**
     * Test if the King can only eat where there are more pieces.
     */
    @Test
    public void testManConsecutiveEatPriority() {
        Chessboard board = new ChessboardImpl();
        board.getBlock(new Coordinate(2, 0)).setPiece(new Man(Color.WHITE));
        board.getBlock(new Coordinate(3, 1)).setPiece(new Man(Color.BLACK));
        board.getBlock(new Coordinate(5, 3)).setPiece(new Man(Color.BLACK));
        board.getBlock(new Coordinate(1, 1)).setPiece(new Man(Color.BLACK));
        Map<Coordinate, Tree<Step>> unfiltered = board.getBlocks().keySet().stream()
                .filter(c -> board.getBlock(c).pieceExists())
                .filter(c -> board.getBlock(c).getPiece().get().getColor().equals(Color.WHITE))
                .collect(Collectors.toMap(c -> c, c -> treeBuilder.build(board, c)));
        Map<Coordinate, Tree<Step>> filtered = treeFilter.filter(unfiltered, board, Color.BLACK);
        assertNotEquals("One Step is deleted.", unfiltered, filtered);
    }

    /**
     * Test if the King can only eat where there are more pieces.
     */
    @Test
    public void testKingConsecutiveEatPriority() {
        Chessboard board = new ChessboardImpl();
        board.getBlock(new Coordinate(2, 0)).setPiece(new King(Color.WHITE));
        board.getBlock(new Coordinate(3, 1)).setPiece(new Man(Color.BLACK));
        board.getBlock(new Coordinate(5, 3)).setPiece(new Man(Color.BLACK));
        board.getBlock(new Coordinate(1, 1)).setPiece(new Man(Color.BLACK));
        Map<Coordinate, Tree<Step>> unfiltered = board.getBlocks().keySet().stream()
                .filter(c -> board.getBlock(c).pieceExists())
                .filter(c -> board.getBlock(c).getPiece().get().getColor().equals(Color.WHITE))
                .collect(Collectors.toMap(c -> c, c -> treeBuilder.build(board, c)));
        Map<Coordinate, Tree<Step>> filtered = treeFilter.filter(unfiltered, board, Color.BLACK);
        assertNotEquals("One Step is deleted.", unfiltered, filtered);
    }

    /**
     * Test the king eating 4 pieces in circular way.
     */
    @Test
    public void testKingCircularEat() {
        Chessboard board = new ChessboardImpl();
        board.getBlock(new Coordinate(2, 2)).setPiece(new King(Color.WHITE));
        board.getBlock(new Coordinate(3, 1)).setPiece(new Man(Color.BLACK));
        board.getBlock(new Coordinate(3, 3)).setPiece(new Man(Color.BLACK));
        board.getBlock(new Coordinate(5, 1)).setPiece(new Man(Color.BLACK));
        board.getBlock(new Coordinate(5, 3)).setPiece(new Man(Color.BLACK));

        // BUILDING
        Tree<Step> unfiltered = treeBuilder.build(board, new Coordinate(2, 2));
        // FILTER
        Map<Coordinate, Tree<Step>> unfilteredMap = new HashMap<Coordinate, Tree<Step>>();
        unfilteredMap.put(new Coordinate(2, 2), unfiltered);
        Map<Coordinate, Tree<Step>> filteredMap = treeFilter.filter(unfilteredMap, board, Color.WHITE);
        TreeFactory<Step> factory = new StepTreeFactoryImpl();
        factory.startNewTree(
                new StepImpl(new Coordinate(4, 4), new Pair<>(new Coordinate(3, 3), new Man(Color.BLACK))));
        factory.addValue(new StepImpl(new Coordinate(6, 2), new Pair<>(new Coordinate(5, 3), new Man(Color.BLACK))));
        factory.goToNextChild();
        factory.addValue(new StepImpl(new Coordinate(4, 0), new Pair<>(new Coordinate(5, 1), new Man(Color.BLACK))));
        factory.goToNextChild();
        factory.addValue(new StepImpl(new Coordinate(2, 2), new Pair<>(new Coordinate(3, 1), new Man(Color.BLACK))));
        Tree<Step> firstEat = factory.returnTree();
        factory.startNewTree(
                new StepImpl(new Coordinate(4, 0), new Pair<>(new Coordinate(3, 1), new Man(Color.BLACK))));
        factory.addValue(new StepImpl(new Coordinate(6, 2), new Pair<>(new Coordinate(5, 1), new Man(Color.BLACK))));
        factory.goToNextChild();
        factory.addValue(new StepImpl(new Coordinate(4, 4), new Pair<>(new Coordinate(5, 3), new Man(Color.BLACK))));
        factory.goToNextChild();
        factory.addValue(new StepImpl(new Coordinate(2, 2), new Pair<>(new Coordinate(3, 3), new Man(Color.BLACK))));
        Tree<Step> secondEat = factory.returnTree();
        Tree<Step> completeTree = new TreeImpl<Step>(new StepImpl(new Coordinate(2, 2)),
                Arrays.asList(firstEat, secondEat));
        assertEquals("The filtered map is not like the expected.", completeTree,
                filteredMap.values().stream().findFirst().get());
    }

    /**
     * Test if the King eats where there are more Kings.
     */
    @Test
    public void testKingEatWhereMoreKingsAreEaten() {
        Chessboard board = new ChessboardImpl();
        board.getBlock(new Coordinate(4, 0)).setPiece(new King(Color.WHITE));
        board.getBlock(new Coordinate(3, 1)).setPiece(new King(Color.BLACK));
        board.getBlock(new Coordinate(1, 3)).setPiece(new King(Color.BLACK));
        board.getBlock(new Coordinate(5, 1)).setPiece(new Man(Color.BLACK));
        board.getBlock(new Coordinate(5, 3)).setPiece(new King(Color.BLACK));
        Map<Coordinate, Tree<Step>> unfilteredMap = board.getBlocks().keySet().stream()
                .filter(c -> board.getBlock(c).pieceExists())
                .filter(c -> board.getBlock(c).getPiece().get().getColor().equals(Color.WHITE))
                .collect(Collectors.toMap(c -> c, c -> treeBuilder.build(board, c)));
        Map<Coordinate, Tree<Step>> filteredMap = treeFilter.filter(unfilteredMap, board, Color.BLACK);
        assertNotEquals(unfilteredMap, filteredMap);
    }

    /**
     * Test if the best move is when the king appears first in the Tree.
     */
    @Test
    public void testKingEatWhenKingIsFirst() {
        Chessboard board = new ChessboardImpl();
        board.getBlock(new Coordinate(4, 0)).setPiece(new King(Color.WHITE));
        board.getBlock(new Coordinate(3, 1)).setPiece(new King(Color.BLACK));
        board.getBlock(new Coordinate(1, 3)).setPiece(new Man(Color.BLACK));
        board.getBlock(new Coordinate(5, 1)).setPiece(new Man(Color.BLACK));
        board.getBlock(new Coordinate(5, 3)).setPiece(new King(Color.BLACK));
        Map<Coordinate, Tree<Step>> unfilteredMap = board.getBlocks().keySet().stream()
                .filter(c -> board.getBlock(c).pieceExists())
                .filter(c -> board.getBlock(c).getPiece().get().getColor().equals(Color.WHITE))
                .collect(Collectors.toMap(c -> c, c -> treeBuilder.build(board, c)));
        Map<Coordinate, Tree<Step>> filteredMap = treeFilter.filter(unfilteredMap, board, Color.BLACK);
        assertNotEquals(unfilteredMap, filteredMap);
    }
}
