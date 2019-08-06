package it.unibo.modularcheckers.model.move;

public interface TreeFactory extends BaseConstructionFactory<Step> {
    /**
     * Get the move generated.
     * 
     * @return The move generated.
     */
    Tree<Step> returnMove();

    /**
     * Create a Move from a Tree. Note that every node of the tree can't have more
     * than one son.
     * 
     * @param stepTree the not-balanced-at-all tree.
     * @return The move generated.
     */
    Move fromTree(Tree<Step> stepTree);
}
