package it.unibo.modularcheckers.model.move;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.NoSuchElementException;

/**
 *  Simple implementation for MoveFactory.
 */
public class MoveFactoryImpl implements MoveFactory {

    private final List<Step> stepList;

    /**
     * Constructor to initialize the list.
     */
    public MoveFactoryImpl() {
        this.stepList = new ArrayList<>();
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void addStep(final Step step) {
        this.stepList.add(step);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void removeStep() {
        this.stepList.remove(this.stepList.size() - 1);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void resetMove() {
        this.stepList.clear();
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Move returnMove() {
        if (this.stepList.size() == 0) {
            throw new NoSuchElementException();
        }
        return new MoveImpl(Collections.unmodifiableList(this.stepList));
    }

}
