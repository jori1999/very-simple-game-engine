package gameengine;

import javax.swing.JFrame;

import java.awt.Canvas;
import java.awt.Dimension;

public class GameWindow {

    private final JFrame frame;
    private final Canvas canvas;

    public GameWindow(
        String title,
        int width,
        int height
    ) {

        frame = new JFrame(title);
	canvas = new Canvas();

        Dimension size =
            new Dimension(width, height);

        canvas.setPreferredSize(size);
        canvas.setMinimumSize(size);
        canvas.setMaximumSize(size);

        canvas.setFocusable(true);

        frame.setDefaultCloseOperation(
            JFrame.EXIT_ON_CLOSE
        );

        frame.add(canvas);
	frame.pack();
	frame.setLocationRelativeTo(null);
	frame.setResizable(false);
	frame.setVisible(true);

        canvas.requestFocusInWindow();
    }

    public Canvas getCanvas() {
        return canvas;
    }
}
