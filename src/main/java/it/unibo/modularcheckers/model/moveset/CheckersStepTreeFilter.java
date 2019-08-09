package it.unibo.modularcheckers.model.moveset;

import java.util.stream.Collectors;

/**
 * Checkers implementation for AbstractStepTreeFilter.
 */
public class CheckersStepTreeFilter extends AbstractStepTreeFilter {

    /**
     * {@inheritDoc}. In checkers, only the most convenient move is possible.
     */
    @Override
    protected void applyProperFilters() {
        filterByHeight();
    }

    /**
     * Removes all the trees that have a height < of the tree with max height.
     */
    private void filterByHeight() {
        if (getStepTrees().values().isEmpty()) {
            throw new IllegalStateException("No moves are possible anymore.");
        }
        int maxHeight = getStepTrees().values().stream().mapToInt(t -> t.height()).max().getAsInt();
        setStepTrees(getStepTrees().entrySet().stream().filter(e -> e.getValue().height() >= maxHeight)
                .collect(Collectors.toMap(e -> e.getKey(), e -> e.getValue())));
    }
}
