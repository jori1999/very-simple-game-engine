package gameengine;

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

public class InputHandler implements KeyListener {

    private final boolean[] keys = new boolean[256];

    public boolean up;
    public boolean down;
    public boolean left;
    public boolean right;

    public void update() {

        up = keys[KeyEvent.VK_W]
            || keys[KeyEvent.VK_UP];

        down = keys[KeyEvent.VK_S]
            || keys[KeyEvent.VK_DOWN];

        left = keys[KeyEvent.VK_A]
            || keys[KeyEvent.VK_LEFT];

        right = keys[KeyEvent.VK_D]
            || keys[KeyEvent.VK_RIGHT];
    }

    @Override
    public void keyPressed(KeyEvent e) {

        int key = e.getKeyCode();

        if (key < keys.length) {
            keys[key] = true;
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {

        int key = e.getKeyCode();

        if (key < keys.length) {
            keys[key] = false;
        }
    }

    @Override
    public void keyTyped(KeyEvent e) {

    }
}
