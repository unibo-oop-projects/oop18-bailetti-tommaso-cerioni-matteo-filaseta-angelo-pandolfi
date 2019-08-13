package it.unibo.modularcheckers;

import static org.junit.Assert.assertEquals;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.junit.Test;

import it.unibo.modularcheckers.checkers.model.engine.CheckersStepTreeBuilder;
import it.unibo.modularcheckers.checkers.model.piece.Man;
import it.unibo.modularcheckers.model.Chessboard;
import it.unibo.modularcheckers.model.ChessboardImpl;
import it.unibo.modularcheckers.model.Color;
import it.unibo.modularcheckers.model.Coordinate;
import it.unibo.modularcheckers.model.engine.StepTreeBuilder;
import it.unibo.modularcheckers.model.move.Step;
import it.unibo.modularcheckers.model.move.Tree;
import it.unibo.modularcheckers.model.moveset.CheckersStepTreeFilter;
import it.unibo.modularcheckers.model.moveset.StepTreeFilter;

/**
 * Basic class test for StepTreeFilter.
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
        board.getBlock(new Coordinate(0, 2)).setPiece(new Man(Color.WHITE));
        board.getBlock(new Coordinate(0, 4)).setPiece(new Man(Color.WHITE));
        Map<Coordinate, Tree<Step>> unfiltered = board.getBlocks().keySet().stream()
                .filter(c -> board.getBlock(c).pieceExists())
                .collect(Collectors.toMap(c -> c, c -> treeBuilder.build(board, c)));
        Map<Coordinate, Tree<Step>> filtered = treeFilter.filter(unfiltered, board, Color.WHITE);
        List<Coordinate> coord = unfiltered.values().stream().map(t -> t.getRoot().getCoordinate())
                .collect(Collectors.toList());
        System.out.println(coord);
        assertEquals("No changes between the builded and the filtered", unfiltered, filtered);
    }

}
