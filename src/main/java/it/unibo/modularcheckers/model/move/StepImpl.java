package it.unibo.modularcheckers.model.move;

import java.util.Optional;

import it.unibo.modularcheckers.model.Coordinate;
import it.unibo.modularcheckers.model.Pair;
import it.unibo.modularcheckers.model.Piece;

/**
 *  Basic implementation of Step.
 */
public class StepImpl implements Step {

    private final Coordinate coordinate;
    private Pair<Coordinate, Piece> deadPiece;

    /**
     * @param coordinate The coordinate of the piece in this step.
     */
    public StepImpl(final Coordinate coordinate) {
        this.coordinate = coordinate;
    }

    /**
     * @param coordinate The coordinate of the piece in this step.
     * @param deadPiece The information on the dead piece in this step.
     */
    public StepImpl(final Coordinate coordinate, final Pair<Coordinate, Piece> deadPiece) {
        this.coordinate = coordinate;
        this.deadPiece = deadPiece;
    }

    /**
     * @return the coordinate of this step.
     */
    @Override
    public Coordinate getCoordinate() {
        return this.coordinate;
    }

    /**
     * @return the info of the dead piece in this step if present.
     */
    @Override
    public Optional<Pair<Coordinate, Piece>> getDeadPiece() {
        return Optional.ofNullable(this.deadPiece);
    }

    /* 
     * @see java.lang.Object#toString()
     */
    @Override
    public String toString() {
        return "Step: [Coordinate: (" + getCoordinate() + "), Dead Piece: (" 
                + ((getDeadPiece().isPresent()) ? getDeadPiece().get().getX() 
                + " " + getDeadPiece().get().getY().toString() : "None") + ")]";
    }

}
