package it.unibo.modularcheckers.model;

import com.google.common.base.Optional;

/**
 * The block of a chessboard.
 */
public interface Block {
    /**
     * Get the piece over the block.
     * @return optional of the piece.
     */
    Optional<Piece> getPiece();

    /**
     * Set the piece over the block, if piece already exists, it will removed.
     * @param piece the piece to be placed in the block.
     */
    void setPiece(Piece piece);

    /**
     * Remove the piece over the block.
     */
    void removePiece();

    /**
     * Check if the block contains a piece.
     * @return true if the piece exists.
     */
    Boolean pieceExists();
}
