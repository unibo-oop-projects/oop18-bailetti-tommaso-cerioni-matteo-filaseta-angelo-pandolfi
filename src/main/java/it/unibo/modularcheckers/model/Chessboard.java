package it.unibo.modularcheckers.model;

/**
 *  Interface for the Chessboard class.
 */

public interface Chessboard {
    
    /**
     * Get the Block in the coordinate.
     * @param coordinate the coordinate where get the block.
     * @return the block in the coordinate.
     */
     Block getBlock(Coordinate coordinate);
     
     /**
      * Get the size of the chessboard.
      * @return a pair with the x and y components of the chessboard size.
      */
     Pair<Integer, Integer> getSize();
   
}
