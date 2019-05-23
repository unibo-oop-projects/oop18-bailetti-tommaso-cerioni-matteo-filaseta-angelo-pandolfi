package it.unibo.modularcheckers;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.junit.Test;

import it.unibo.modularcheckers.model.AIPlayer;
import it.unibo.modularcheckers.model.Coordinate;
import it.unibo.modularcheckers.model.Pair;
import it.unibo.modularcheckers.model.Player;
import it.unibo.modularcheckers.model.move.Step;
import it.unibo.modularcheckers.model.move.StepImpl;
import it.unibo.modularcheckers.util.CoordinateFactory;
import it.unibo.modularcheckers.util.InfiniteXCoordinateFactory;


/**
 * Basic Player Test.
 */
public class PlayerTest {

    private final Random randGen = new Random();
    private final CoordinateFactory coordFactory = new InfiniteXCoordinateFactory();
    private static final int MAX_MOVABLE_PIECES = 10;
    private static final int MAX_STEPS = 3;
    private static final int TEST_ITERATIONS = 50;

    private Map<Coordinate, List<Step>> generatePossibleSteps() {
        return Stream.generate(() -> coordFactory.next()).limit(MAX_MOVABLE_PIECES).
               collect(Collectors.toMap(
                        c -> c, //Key
                        c -> Stream.generate(() -> new StepImpl(coordFactory.next())).
                        limit(randGen.nextInt(MAX_STEPS)).collect(Collectors.toList()) //Value
               ));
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
        Map<Coordinate, List<Step>> possibleSteps;
        Pair<Coordinate, Step> stepChosen;
        for (int i = 0; i < TEST_ITERATIONS; i++) {
            possibleSteps = generatePossibleSteps();
            System.out.println(possibleSteps.toString());
            stepChosen = p0.chooseStep(possibleSteps);
            assertTrue("Testing if the step is present in the pool...",
                    possibleSteps.get(stepChosen.getX()).contains(stepChosen.getY()));
            System.out.println("Is" + stepChosen.toString() + " in " + possibleSteps.toString() + "?");
        }
        System.out.println("testAIPlayer Passed! OK!");
    }

}
