package it.unibo.modularcheckers;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotEquals;
import static org.junit.Assert.fail;

import java.util.Arrays;
import java.util.Collections;

import org.junit.Test;

import it.unibo.modularcheckers.model.Coordinate;
import it.unibo.modularcheckers.model.Move;
import it.unibo.modularcheckers.model.MoveImpl;

/** Test for the Move classes.
 */
public class MoveClassTest {
    //CHECKSTYLE: MagicNumber OFF
    /**
     * Testing move constructor & exceptions.
     */
    @Test
    public void testBasic() {
        final Move m0 = new MoveImpl(Arrays.asList(new Coordinate(7, 0), new Coordinate(6, 1)));
        assertEquals("The first position of the move is (7,0)", new Coordinate(7, 0), m0.getSteps().get(0));
        assertEquals("The second position is (6,1)", new Coordinate(6, 1), m0.getSteps().get(1));
        try {
            System.out.println("Trying to get another Coordinate...");
            m0.getSteps().get(2);
            fail("What?! ArrayIndexOutOfBoundsException didn't show up!  T_T");
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("First Exception thrown correctly: " + e.toString());
        }
        try {
            System.out.println("Trying to add a coordinate in the unmodifiableList...");
            m0.getSteps().add(new Coordinate(5, 2));
            fail("What?! It worked! I added an element in an unmodifiableList! O.O");
        } catch (UnsupportedOperationException e) { 
            System.out.println("Second Exception thrown correctly: " + e); 
        }
        try {
            System.out.println("Creating a move with only a coordinate...");
            new MoveImpl(Arrays.asList(new Coordinate(7, 0)));
            fail("What?! A move needs at least 2 coordinates! OwO");
        } catch (IllegalArgumentException e) {
            System.out.println("Third Exception thrown correctly: " + e);
        }
        try {
            System.out.println("Creating a move with null values...");
            new MoveImpl(Arrays.asList((Coordinate[]) null));
            fail("What?! You really accepted a null value? >.>");
        } catch (NullPointerException e) {  //NOPMD
            System.out.println("Fourth Exception thrown correctly: " + e);
        }
    }

    /**
     * Testing moves equals.
     */
    @Test
    public void testEquals() {
        final Move m0 = new MoveImpl(Collections.emptyList());
        final Move m1 = new MoveImpl(Arrays.asList(new Coordinate(6, 1), new Coordinate(5, 2)));
        final Move m2 = new MoveImpl(Arrays.asList(new Coordinate(6, 1), new Coordinate(5, 2)));
        final Move m3 = new MoveImpl(Arrays.asList(new Coordinate(6, 1), new Coordinate(5, 3)));
        final Move m4 = new MoveImpl(Arrays.asList(new Coordinate(6, 1), 
                                    new Coordinate(5, 2), new Coordinate(4, 3)));
        assertNotEquals(m0, m1);
        assertNotEquals(m0, m2);
        assertNotEquals(m0, m3);
        assertNotEquals(m0, m4);
        assertEquals("M1 must be equals to M2", m1, m2);
        assertNotEquals(m1, m3);
        assertNotEquals(m1, m4);
        assertNotEquals(m2, m3);
        assertNotEquals(m2, m4);
        assertNotEquals(m3, m4);
    }
    //CHECKSTYLE: MagicNumber ON
}
