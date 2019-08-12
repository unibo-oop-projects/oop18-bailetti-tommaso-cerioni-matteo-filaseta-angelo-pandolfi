package it.unibo.modularcheckers;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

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

/** Test for StepTreeBuilder. **/
public class StepTreeBuilderTest {

    private StepTreeBuilder builder = new CheckersStepTreeBuilder(Color.BLACK);
    private TreeFactory<Step> treeFact = new StepTreeFactoryImpl();

    private final class CheckersStepTreeBuilder implements StepTreeBuilder {

        private CheckersStepTreeBuilder(final Color black) {

        }

        @Override
        public Tree<Step> build(final Chessboard chessboard, final Coordinate coordinate) {
            // TODO Auto-generated method stub
            return null;
        }
    }
    // CHECKSTYLE: MagicNumber OFF

    /** Test the single man basic movements. */
    @Test
    public void testSingleManForward() {
        Chessboard exampleBoard = new ChessboardImpl();
        exampleBoard.getBlock(new Coordinate(2, 0)).setPiece(new Man(Color.WHITE));
        Tree<Step> resultingTree = builder.build(exampleBoard, new Coordinate(2, 0));
        treeFact.startNewTree(new StepImpl(new Coordinate(2, 0)));
        treeFact.addValue(new StepImpl(new Coordinate(1, 1)));
        treeFact.addValue(new StepImpl(new Coordinate(3, 1)));
        Tree<Step> actualTree = treeFact.returnTree();
        assertEquals("Testing white Man normal movements.", resultingTree, actualTree);
        exampleBoard.getBlock(new Coordinate(1, 7)).setPiece(new Man(Color.BLACK));
        resultingTree = builder.build(exampleBoard, new Coordinate(1, 7));
        treeFact.startNewTree(new StepImpl(new Coordinate(1, 7)));
        treeFact.addValue(new StepImpl(new Coordinate(0, 6)));
        treeFact.addValue(new StepImpl(new Coordinate(2, 6)));
        actualTree = treeFact.returnTree();
        assertEquals("Testing black Man normal movements.", resultingTree, actualTree);
    }

    /**
     * Test the single man basic movements, but pieces are in the corners of the
     * board.
     */
    @Test
    public void testSingleManForwardBlocked() {
        Chessboard exampleBoard = new ChessboardImpl();
        exampleBoard.getBlock(new Coordinate(0, 0)).setPiece(new Man(Color.WHITE));
        Tree<Step> resultingTree = builder.build(exampleBoard, new Coordinate(0, 0));
        treeFact.startNewTree(new StepImpl(new Coordinate(0, 0)));
        treeFact.addValue(new StepImpl(new Coordinate(1, 1)));
        Tree<Step> actualTree = treeFact.returnTree();
        assertEquals("Testing white Man normal movements in the corner.", resultingTree, actualTree);
        exampleBoard.getBlock(new Coordinate(7, 7)).setPiece(new Man(Color.BLACK));
        resultingTree = builder.build(exampleBoard, new Coordinate(7, 7));
        treeFact.startNewTree(new StepImpl(new Coordinate(7, 7)));
        treeFact.addValue(new StepImpl(new Coordinate(6, 6)));
        actualTree = treeFact.returnTree();
        assertEquals("Testing black Man normal movements in the corner.", resultingTree, actualTree);
    }

    /** Test the single King basic movements. */
    @Test
    public void testSimpleKingMovements() {
        Chessboard exampleBoard = new ChessboardImpl();
        exampleBoard.getBlock(new Coordinate(3, 1)).setPiece(new King(Color.WHITE));
        Tree<Step> resultingTree = builder.build(exampleBoard, new Coordinate(3, 1));
        treeFact.startNewTree(new StepImpl(new Coordinate(3, 1)));
        treeFact.addValue(new StepImpl(new Coordinate(2, 2)));
        treeFact.addValue(new StepImpl(new Coordinate(4, 2)));
        treeFact.addValue(new StepImpl(new Coordinate(2, 0)));
        treeFact.addValue(new StepImpl(new Coordinate(4, 0)));
        Tree<Step> actualTree = treeFact.returnTree();
        assertEquals("Testing white King normal movements.", resultingTree, actualTree);
        exampleBoard.getBlock(new Coordinate(5, 5)).setPiece(new King(Color.BLACK));
        resultingTree = builder.build(exampleBoard, new Coordinate(5, 5));
        treeFact.startNewTree(new StepImpl(new Coordinate(5, 5)));
        treeFact.addValue(new StepImpl(new Coordinate(4, 6)));
        treeFact.addValue(new StepImpl(new Coordinate(6, 6)));
        treeFact.addValue(new StepImpl(new Coordinate(4, 4)));
        treeFact.addValue(new StepImpl(new Coordinate(6, 4)));
        actualTree = treeFact.returnTree();
        assertEquals("Testing black King normal movements.", resultingTree, actualTree);
    }

    /** Test the single King basic movements in the corner. */
    @Test
    public void testSimpleKingMovementsBlocked() {
        Chessboard exampleBoard = new ChessboardImpl();
        exampleBoard.getBlock(new Coordinate(0, 2)).setPiece(new King(Color.WHITE));
        Tree<Step> resultingTree = builder.build(exampleBoard, new Coordinate(0, 2));
        treeFact.startNewTree(new StepImpl(new Coordinate(0, 2)));
        treeFact.addValue(new StepImpl(new Coordinate(1, 1)));
        treeFact.addValue(new StepImpl(new Coordinate(1, 3)));
        Tree<Step> actualTree = treeFact.returnTree();
        assertEquals("Testing white King normal movements in the corner.", resultingTree, actualTree);
        exampleBoard.getBlock(new Coordinate(7, 5)).setPiece(new King(Color.BLACK));
        resultingTree = builder.build(exampleBoard, new Coordinate(7, 5));
        treeFact.startNewTree(new StepImpl(new Coordinate(7, 5)));
        treeFact.addValue(new StepImpl(new Coordinate(6, 6)));
        treeFact.addValue(new StepImpl(new Coordinate(6, 4)));
        actualTree = treeFact.returnTree();
        assertEquals("Testing black King normal movements in the corner.", resultingTree, actualTree);
    }

    /** Test the single Man basic Eat. */
    @Test
    public void testSimpleManEat() {
        Chessboard exampleBoard = new ChessboardImpl();
        exampleBoard.getBlock(new Coordinate(2, 0)).setPiece(new Man(Color.WHITE));
        exampleBoard.getBlock(new Coordinate(3, 1)).setPiece(new Man(Color.BLACK));
        Tree<Step> resultingTree = builder.build(exampleBoard, new Coordinate(2, 0));
        treeFact.startNewTree(new StepImpl(new Coordinate(2, 0)));
        treeFact.addValue(new StepImpl(new Coordinate(1, 1)));
        treeFact.addValue(new StepImpl(new Coordinate(4, 2), new Pair<>(new Coordinate(3, 1), new Man(Color.BLACK))));
        Tree<Step> actualTree = treeFact.returnTree();
        assertEquals("Testing white Man normal eat move.", resultingTree, actualTree);
        exampleBoard.getBlock(new Coordinate(5, 7)).setPiece(new Man(Color.BLACK));
        exampleBoard.getBlock(new Coordinate(4, 6)).setPiece(new Man(Color.WHITE));
        resultingTree = builder.build(exampleBoard, new Coordinate(5, 7));
        treeFact.startNewTree(new StepImpl(new Coordinate(5, 7)));
        treeFact.addValue(new StepImpl(new Coordinate(3, 5), new Pair<>(new Coordinate(4, 6), new Man(Color.WHITE))));
        treeFact.addValue(new StepImpl(new Coordinate(6, 6)));
        actualTree = treeFact.returnTree();
        assertEquals("Testing black Man normal eat move.", resultingTree, actualTree);
    }

    /** Test the single King basic Eat. */
    @Test
    public void testSimpleKingEat() {
        Chessboard exampleBoard = new ChessboardImpl();
        exampleBoard.getBlock(new Coordinate(2, 2)).setPiece(new King(Color.WHITE));
        exampleBoard.getBlock(new Coordinate(1, 3)).setPiece(new Man(Color.BLACK));
        exampleBoard.getBlock(new Coordinate(1, 1)).setPiece(new Man(Color.BLACK));
        exampleBoard.getBlock(new Coordinate(4, 6)).setPiece(new Man(Color.BLACK));
        exampleBoard.getBlock(new Coordinate(4, 6)).setPiece(new Man(Color.BLACK));
        Tree<Step> resultingTree = builder.build(exampleBoard, new Coordinate(2, 2));
        treeFact.startNewTree(new StepImpl(new Coordinate(2, 2)));
        treeFact.addValue(new StepImpl(new Coordinate(0, 4), new Pair<>(new Coordinate(1, 3), new Man(Color.BLACK))));
        treeFact.addValue(new StepImpl(new Coordinate(0, 0), new Pair<>(new Coordinate(1, 1), new Man(Color.BLACK))));
        treeFact.addValue(new StepImpl(new Coordinate(4, 0), new Pair<>(new Coordinate(3, 1), new Man(Color.BLACK))));
        treeFact.addValue(new StepImpl(new Coordinate(4, 4), new Pair<>(new Coordinate(3, 3), new Man(Color.BLACK))));
        Tree<Step> actualTree = treeFact.returnTree();
        assertEquals("Testing all white King normal eat move.", resultingTree, actualTree);
        exampleBoard.reset();
        exampleBoard.getBlock(new Coordinate(2, 2)).setPiece(new King(Color.BLACK));
        exampleBoard.getBlock(new Coordinate(1, 3)).setPiece(new Man(Color.WHITE));
        exampleBoard.getBlock(new Coordinate(1, 1)).setPiece(new Man(Color.WHITE));
        exampleBoard.getBlock(new Coordinate(4, 6)).setPiece(new Man(Color.WHITE));
        exampleBoard.getBlock(new Coordinate(4, 6)).setPiece(new Man(Color.WHITE));
        resultingTree = builder.build(exampleBoard, new Coordinate(2, 2));
        treeFact.startNewTree(new StepImpl(new Coordinate(2, 2)));
        treeFact.addValue(new StepImpl(new Coordinate(0, 4), new Pair<>(new Coordinate(1, 3), new Man(Color.WHITE))));
        treeFact.addValue(new StepImpl(new Coordinate(0, 0), new Pair<>(new Coordinate(1, 1), new Man(Color.WHITE))));
        treeFact.addValue(new StepImpl(new Coordinate(4, 0), new Pair<>(new Coordinate(3, 1), new Man(Color.WHITE))));
        treeFact.addValue(new StepImpl(new Coordinate(4, 4), new Pair<>(new Coordinate(3, 3), new Man(Color.WHITE))));
        actualTree = treeFact.returnTree();
        assertEquals("Testing all black King normal eat move.", resultingTree, actualTree);
    }

    /** Test the multiple Man Eat. */
    @Test
    public void testMultipleManEat() {
        Chessboard exampleBoard = new ChessboardImpl();
        exampleBoard.getBlock(new Coordinate(2, 0)).setPiece(new Man(Color.WHITE));
        exampleBoard.getBlock(new Coordinate(3, 1)).setPiece(new Man(Color.BLACK));
        exampleBoard.getBlock(new Coordinate(3, 3)).setPiece(new Man(Color.BLACK));
        Tree<Step> resultingTree = builder.build(exampleBoard, new Coordinate(2, 0));
        treeFact.startNewTree(new StepImpl(new Coordinate(2, 0)));
        treeFact.addValue(new StepImpl(new Coordinate(4, 2), new Pair<>(new Coordinate(3, 1), new Man(Color.BLACK))));
        treeFact.addValue(new StepImpl(new Coordinate(1, 1)));
        treeFact.goToNextChild();
        treeFact.addValue(new StepImpl(new Coordinate(2, 4)));
        Tree<Step> actualTree = treeFact.returnTree();
        assertEquals("Testing white Man multiple eat move.", resultingTree, actualTree);
        // TODO
    }

}
