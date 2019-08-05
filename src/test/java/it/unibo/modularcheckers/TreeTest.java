package it.unibo.modularcheckers;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import java.util.ArrayList;
import java.util.List;

import org.junit.Test;


import it.unibo.modularcheckers.model.move.Tree;
import it.unibo.modularcheckers.model.move.TreeImpl;

/**
 * Test class for Tree.
 * CHECKSTYLE: MagicNumber OFF
 */
public class TreeTest {

    /**
     * Testing one level tree functionality.
     */
    @Test
    public void testOneLevelTree() {
        final Tree<Integer> t1 = new TreeImpl<Integer>(5);
        assertEquals("Root value is changed", t1.getRoot().intValue(), 5);
        assertEquals("Childrens default must be empty", t1.getChildren().size(), 0);
        assertEquals("First Childrens must be empty", t1.getFirstChildren().size(), 0);
    }

    /**
     * Testing multiple levels tree functionality.
     */
    @Test
    public void testMultipleLevelsTree() {
        final Tree<String> t = initMultipleLevelTree();
        assertEquals("Root value is changed", t.getRoot(), "A");
        assertEquals("First childrens of A must be 3", t.getFirstChildren().size(), 3);
        assertTrue("First childrens of A must contain AA", t.getFirstChildren().contains("AA"));
        final List<Tree<String>> childrens = t.getChildren();
        assertEquals("The childrend of A must be 3", childrens.size(), 3);
        final Tree<String> aa = childrens.get(0);
        assertEquals("The first children of A must be AA", aa.getRoot(), "AA");
        assertEquals("AA should not contain childrens", aa.getChildren().size(), 0);

        final Tree<String> ab = childrens.get(1);
        assertEquals("The second children of A must be AB", ab.getRoot(), "AB");
        assertEquals("AB should contain 3 childrens", ab.getChildren().size(), 3);

        final Tree<String> ac = childrens.get(2);
        assertEquals("The third children of A must be AC", ac.getRoot(), "AC");
        assertEquals("AC should contain 1 children", ac.getChildren().size(), 1);
    }

    /**
     * Initialize a tree like this.
     * A (root)
     *     -AA
     *     -AB
     *             -ABA
     *             -ABB
     *             -ABC
     *     -AC
     *             -ACA 
     *
     * @return the multilevel tree
     */
    private Tree<String> initMultipleLevelTree() {
        List<Tree<String>> childrens;

        final Tree<String> aa = new TreeImpl<String>("AA");

        final Tree<String> aba = new TreeImpl<String>("ABA");
        final Tree<String> abb = new TreeImpl<String>("ABB");
        final Tree<String> abc = new TreeImpl<String>("ABC");
        childrens = new ArrayList<Tree<String>>();
        childrens.add(aba);
        childrens.add(abb);
        childrens.add(abc);
        final Tree<String> ab = new TreeImpl<String>("AB", childrens);

        final Tree<String> aca = new TreeImpl<String>("ACA");
        childrens = new ArrayList<Tree<String>>();
        childrens.add(aca);
        final Tree<String> ac = new TreeImpl<String>("AC", childrens);

        childrens = new ArrayList<Tree<String>>();
        childrens.add(aa);
        childrens.add(ab);
        childrens.add(ac);
        return new TreeImpl<String>("A", childrens);
    }
}
