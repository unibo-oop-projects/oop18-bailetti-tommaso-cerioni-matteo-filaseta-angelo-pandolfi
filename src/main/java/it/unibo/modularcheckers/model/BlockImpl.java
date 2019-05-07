package it.unibo.modularcheckers.model;

import java.util.Objects;
import java.util.Optional;

/**
 * Block implementation.
 */
public class BlockImpl implements Block {
    private Optional<Piece> piece = Optional.empty();

    /**
     * BlockImpl Constructor with piece parameter.
     * @param piece the initial piece. 
     */
    public BlockImpl(final Piece piece) {
        this.setPiece(piece);
    }

    /**
     * return the Optional of the piece over the block.
     */
    @Override
    public Optional<Piece> getPiece() {
        return this.piece;
    }

    /**
     * set the piece over the block , overwriting current piece.
     */
    @Override
    public void setPiece(final Piece piece) {
        this.piece = Optional.of(Objects.requireNonNull(piece));
    }

    /**
     * remove the piece over the block.
     */
    @Override
    public void removePiece() {
        this.piece = Optional.empty();
    }

    /**
     * check if exists the piece over the block.
     * @return true if piece exists.
     */
    @Override
    public boolean pieceExists() {
        return this.piece.isPresent();
    }
}
 
