package it.unibo.modularcheckers.view.components;

import java.awt.Color;
import java.awt.Insets;

import javax.swing.JButton;

/**
 * JButton for the Chess Board.
 */
public class BlockComponent extends JButton {

    private static final long serialVersionUID = -2897691187240352157L;
    private final Color selectableColor = new Color(163, 200, 152);
    private boolean nextMove;


    /**
     * Build it easily.
     */
    public BlockComponent() {
        super();
        nextMove = false;
        setMargin(new Insets(0, 0, 0, 0));
        setOpaque(true);
        setBorderPainted(false);
    }

    /**
     * Overrides the getBackground, so we can actually use all bool stuff as a switch.
     * @return color of the background
     */
    @Override
    public Color getBackground() {
        return nextMove ? selectableColor : super.getBackground();
    }

    /**
     * Setter for isNextMove.
     * @param isNextMove boolean
     */
    public void setNextMove(final boolean isNextMove) {
        this.nextMove = isNextMove;
        repaint();
    }

    /**
     * Getter for isNextMove.
     * @return boolean
     */
    public boolean isNextMove() {
        return this.nextMove;
    }
}
