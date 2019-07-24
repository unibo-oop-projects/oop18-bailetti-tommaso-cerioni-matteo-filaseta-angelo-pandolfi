package it.unibo.modularcheckers.view;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.Toolkit;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;

/**
 * Start ModularCheckers!
 */
public class StartViewImpl implements StartView {

    private static final int PROPORTION = 5;
    private final JFrame frame;
    private final JLabel hello;

    /**
     * Builds the view.
     * 
     * @param obs observer of the view, spoiler: is the controller
     */
    public StartViewImpl(final StartViewObservable obs) {
        this.frame = new JFrame();
        this.frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        this.hello = new JLabel("Hello World!");
        this.hello.setVisible(false);

        final JButton buttonTest = new JButton("Click Me!");
        buttonTest.addActionListener((l) -> obs.newGame());

        final JButton buttonExit = new JButton("We should go now.");
        buttonExit.addActionListener((l) -> obs.exit());

        final JPanel panel = new JPanel(new BorderLayout());
        panel.add(buttonTest, BorderLayout.NORTH);
        panel.add(hello, BorderLayout.CENTER);
        panel.add(buttonExit, BorderLayout.SOUTH);

        frame.add(panel);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public final void start() {
        final Dimension screen = Toolkit.getDefaultToolkit().getScreenSize();
        final int sw = (int) screen.getWidth();
        final int sh = (int) screen.getHeight();
        this.frame.setSize(sw / PROPORTION, sh / PROPORTION);
        this.frame.setLocationByPlatform(true);
        this.frame.setVisible(true);
    }

    /**
     * Toggle the state of the Label.
     */
    public final void toggleLabel() {
        this.hello.setVisible(this.hello.isVisible() ? false : true);
    }
}
