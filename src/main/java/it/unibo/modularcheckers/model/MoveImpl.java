package it.unibo.modularcheckers.model;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/**
 * Move Implementation.
 */
public class MoveImpl implements Move { 
    private final List<Coordinate> steps;

    /**
     * MoveImpl constructor.
     * @param steps ordered array of steps.
     */
    public MoveImpl(final Coordinate... steps) {
        this.steps = Arrays.asList(steps);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public List<Coordinate> getSteps() {
        return Collections.unmodifiableList(this.steps);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public int hashCode() {
        return this.steps.hashCode();
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public boolean equals(final Object obj) {
        if (this == obj) { 
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (!(obj instanceof Move)) {
            return false;
        }

        return this.steps.equals(((Move) obj).getSteps());
    }
}
