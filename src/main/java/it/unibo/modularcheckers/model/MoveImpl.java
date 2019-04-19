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
     * @param steps sorted list of steps
     */
    public MoveImpl(final List<Coordinate> steps) {
        if (steps == null) {
            throw new NullPointerException("the steps cannot be null");
        }
        if (steps.size() <= 1) {
            throw new IllegalArgumentException("the move must have at least 2 steps");
        }
        this.steps = Collections.unmodifiableList(steps);
    }

    /**
     * MoveImpl constructor.
     * @param steps sorted array of steps.
     */
    public MoveImpl(final Coordinate... steps) {
        this(Arrays.asList(steps));
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public List<Coordinate> getSteps() {
        return this.steps;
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
