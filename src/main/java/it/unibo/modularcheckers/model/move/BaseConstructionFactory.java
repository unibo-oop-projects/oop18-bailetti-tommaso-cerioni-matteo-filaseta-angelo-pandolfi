package it.unibo.modularcheckers.model.move;

public interface BaseConstructionFactory<X> {

    /**
     * Add a value to the factory.
     * 
     * @param value the value to add.
     */
    void addValue(X value);

    /**
     * Removes the last value inserted.
     * 
     * @return the value removed.
     */
    X removeValue();

    /**
     * Delete all the values.
     */
    void reset();

}
