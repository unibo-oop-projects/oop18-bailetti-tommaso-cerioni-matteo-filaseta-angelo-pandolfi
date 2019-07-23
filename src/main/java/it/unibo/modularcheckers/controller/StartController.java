package it.unibo.modularcheckers.controller;

import it.unibo.modularcheckers.view.StartView;
import it.unibo.modularcheckers.view.StartViewImpl;
import it.unibo.modularcheckers.view.StartViewObservable;

/**
 * Startup Controller.
 */
public class StartController implements StartViewObservable {

    private final StartView view;

    /**
     * Constructor for the Controller, just starts the view.
     */
    public StartController() {
        view = new StartViewImpl(this);
        view.start();
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void exit() {
       System.exit(0);
    }

    /*
     * {@inheritDoc}
     */
    @Override
    public void newGame() {
        this.view.toggleLabel();
    }

}
