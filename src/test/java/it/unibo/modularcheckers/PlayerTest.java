package it.unibo.modularcheckers;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import java.util.List;
import java.util.Random;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.junit.Test;

import it.unibo.modularcheckers.model.AIPlayer;
import it.unibo.modularcheckers.model.Coordinate;
import it.unibo.modularcheckers.model.Player;
import it.unibo.modularcheckers.model.Move;
import it.unibo.modularcheckers.model.MoveImpl;


/**
 * Basic Player Test.
 */
public class PlayerTest {

    private final Random r = new Random();
    private static final int MIN_MOVE_SIZE = 2;
    private static final int RANDOM_BOUND_COORDINATE = 5;
    private static final int RANDOM_BOUND_MOVE = 10;
    private static final int AI_CYCLE_TEST = 50;

    /**
     * 
     * @param size the size of the move, must be >= 2 or 0.
     * @return the Move created.
     */
    private Move randomMove(final int size) {
        if (size == 0 || size >= MIN_MOVE_SIZE) {
            final List<Coordinate> randomCoordinates = Stream.generate(() -> 
            new Coordinate(r.nextInt(), r.nextInt())).
            limit(size).collect(Collectors.toList());
            return new MoveImpl(randomCoordinates);
        }
       throw new IllegalArgumentException();
    }
    /**
     * test Player Equals.
     */
    @Test
    public void testPlayer() {
        final Player p0 = new AIPlayer("Mario");
        final Player p1 = new AIPlayer("Susanna");
        final Player p2 = new AIPlayer("Gianna");
        final Player p3 = new AIPlayer("Mario");
        assertFalse("Testing Equals for p0 and p1.", p0.equals(p1));
        assertFalse("Testing Equals for p0 and p2.", p0.equals(p2));
        assertEquals("Testing Equals for p0 and p3.", p0, p3);
        assertFalse("Testing Equals for p1 and p2.", p1.equals(p2));
        assertFalse("Testing Equals for p1 and p3.", p1.equals(p3));
        assertFalse("Testing Equals for p1 and p3.", p2.equals(p3));
        System.out.println("testPlayer Passed! OK!");
    }

    /**
     * Test AI Player.
     */
    @Test
    public void testAIPlayer() {
        final Player p0 = new AIPlayer("Mario");
        final Set<Move> possibleMoves = Stream.generate(() -> 
                                  randomMove(r.nextInt(RANDOM_BOUND_COORDINATE) + MIN_MOVE_SIZE)).
                                  limit(r.nextInt(RANDOM_BOUND_MOVE) + 1).collect(Collectors.toSet());
        for (int i = 0; i < AI_CYCLE_TEST; i++) {
            assertTrue("Move not found in possibleMoves.", possibleMoves.contains(p0.chooseMove(possibleMoves)));
        }
        System.out.println("testAIPlayer Passed! OK!");
    }
}
