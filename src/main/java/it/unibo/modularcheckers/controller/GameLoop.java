package it.unibo.modularcheckers.controller;

/**
 * The game repeats itself over and over. GameLoop can be seen as a consecutive
 * sequence of actions that every player performs each turn. It's the Controller
 * of the MVC pattern.
 */
public interface GameLoop {

    /**
     * Start the loop of the relative Game.
     */
    void startLoop();

    /**
     * When the player decide to surrender.
     */
    void surrender();

    /**
     * Select the Piece to move.
     */
    void selectPiece();

    /**
     * Make the step chosen for the selected piece.
     */
    void makeStepChosen();
}
