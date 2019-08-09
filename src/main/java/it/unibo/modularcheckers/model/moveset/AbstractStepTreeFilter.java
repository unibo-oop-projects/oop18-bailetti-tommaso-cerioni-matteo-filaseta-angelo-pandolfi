package it.unibo.modularcheckers.model.moveset;

import java.util.Map;

import it.unibo.modularcheckers.model.Coordinate;
import it.unibo.modularcheckers.model.move.Step;
import it.unibo.modularcheckers.model.move.Tree;

/**
 * Abstract class for StepTreeFilter.
 */
public abstract class AbstractStepTreeFilter implements StepTreeFilter {

    private Map<Coordinate, Tree<Step>> stepTrees;

    /**
     * {@inheritDoc}
     */
    @Override
    public Map<Coordinate, Tree<Step>> filter(final Map<Coordinate, Tree<Step>> allStepTrees) {
        setStepTrees(allStepTrees);
        applyProperFilters();
        return getStepTrees();
    }

    /**
     * @return the StepTree.
     */
    protected Map<Coordinate, Tree<Step>> getStepTrees() {
        return stepTrees;
    }

    /**
     * @param stepTrees the new stepTrees to filter.
     */
    protected void setStepTrees(final Map<Coordinate, Tree<Step>> stepTrees) {
        this.stepTrees = stepTrees;
    }

    /**
     * Apply to the not-filtered map some filters depending on the implementation.
     */
    protected abstract void applyProperFilters();

}
