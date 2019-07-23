package it.unibo.modularcheckers.view;

/**
 * Observer for the Start View.
 */
public interface StartViewObservable {

    /**
     * Exit the application.
     */
    void exit();

    /**
     * Start a new game.
     */
    void newGame();
}
