package it.unibo.modularcheckers.model.moveset;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

import it.unibo.modularcheckers.model.Chessboard;
import it.unibo.modularcheckers.model.Color;
import it.unibo.modularcheckers.model.Coordinate;
import it.unibo.modularcheckers.model.move.Step;
import it.unibo.modularcheckers.model.move.StepImpl;
import it.unibo.modularcheckers.model.move.Tree;
import it.unibo.modularcheckers.model.move.TreeImpl;

public abstract class AbstractMoveSetCalculator implements MoveSetCalculator {

    private Set<Color> invertedColors;

    public AbstractMoveSetCalculator(List<Color> colorList) {
        super();
        invertedColors = new HashSet<>();
        for (int i = 0; i < colorList.size(); i++) {
            if (i % 2 == 1) {
                invertedColors.add(colorList.get(i));
            }
        }
    }

    /**
     * Calculate the entire Tree of steps for the selected coordinate.
     * 
     * @param coord      the coordinate of the piece.
     * @param logicBoard the actual board.
     * @return The final Tree of steps.
     */
    @Override
    public Tree<Step> returnFilteredTree(Coordinate coord, Chessboard logicBoard) {
        final Tree<Step> treeToReturn = new TreeImpl<Step>(new StepImpl(coord));
        return treeToReturn;// TODO
    }

}
