package it.unibo.modularcheckers.model.moveset;

import java.util.stream.Stream;

import it.unibo.modularcheckers.model.Coordinate;

public class CoordinateStreamFactoryImpl implements CoordinateStreamFactory {

    private Stream<Coordinate> stream;
    private static final int INVERTER = -1;

    /**
     * {@inheritDoc}
     */
    @Override
    public void setStartSteam(final Stream<Coordinate> stream) {
        this.stream = stream;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void translate(final Coordinate coord) {
        stream = stream.map(c -> new Coordinate(c.getX() + coord.getX(), c.getY() + coord.getY()));
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void invertY() {
        stream = stream.map(c -> new Coordinate(c.getX(), c.getY() * INVERTER));
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void exclude(final int maxX, final int maxY) {
        stream = stream.filter(c -> c.getX() < maxX && c.getY() < maxY);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Stream<Coordinate> returnStream() {
        return stream;
    }

}
