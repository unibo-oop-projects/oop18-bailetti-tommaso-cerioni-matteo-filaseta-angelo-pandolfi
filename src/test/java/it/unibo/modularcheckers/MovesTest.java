package it.unibo.modularcheckers;
import org.junit.Test;

/**  Test Class for the moves.
 */
public class MovesTest {

   /** Test men basic moves and kings basic moves.
    *  @result Every piece can move in any possible direction, as it should be.
    */
    @Test 
    public void testMove() {
        //TODO
    }

   /** Test a normal eat move, forward for men, forward and backward for kings.
    *  @result Every piece can eat any other.
    */
    @Test 
    public void testEat() {
        //TODO
    }

    /** Test if the only possible move is the most effective (for a single eat).
     *  @result Any piece, between a man and a king, prefer to eat the king.
     */
    @Test 
    public void testBasicImportantEat() {
        //TODO
    }
    /**Test if the only possible move is the most effective (for consecutive eats).
     * @result Any piece, prefer the most effective move.
     */
    @Test 
    public void testAdvancedImportantEat() {
        //TODO
    }
    /**Test if between a man and a king that can do the same move (in terms of importance) 
     * to eat multiple pieces, only the king can eat.
     * @result The most effective move is done by the correct piece.
     */
    @Test 
    public void optionalTestEvenMoreAdvancedImportantEat() {
        //TODO
    }
    /**Test if a man moving is the Kings Row of the opponent becomes a King.
     * @result Men converts correctly into King.
     */
    @Test 
    public void testManBecomesKing() {
        //TODO
    }
    /**Test if the winner is correctly declared at the end of a match.
     * @result One of the two players will be declared the winner at the end of a match if all
     * the oppenent's pieces are gone.
     */
    @Test 
    public void testWinner() {

    }
}
