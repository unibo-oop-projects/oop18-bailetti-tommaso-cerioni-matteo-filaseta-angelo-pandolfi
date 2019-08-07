package it.unibo.modularcheckers.model.moveset;

import it.unibo.modularcheckers.model.Chessboard;
import it.unibo.modularcheckers.model.Coordinate;
import it.unibo.modularcheckers.model.move.Step;
import it.unibo.modularcheckers.model.move.Tree;

public interface MoveSetCalculator {

    Tree<Step> returnFilteredTree(Coordinate coord, Chessboard logicBoard);

}
