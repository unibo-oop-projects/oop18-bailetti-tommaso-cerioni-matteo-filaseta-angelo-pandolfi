package it.unibo.modularcheckers.model.move;

public interface TreeFactory extends BaseConstructionFactory<Step> {

    /**
     * Get the move generated.
     * 
     * @return The move generated.
     */
    Tree<Step> returnTree();

}
