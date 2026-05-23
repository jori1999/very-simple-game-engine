package gameengine;

import java.awt.Color;
import java.awt.Graphics;

public class Player extends Entity {

    private final InputHandler input;
    private final float speed = 800f;

    public Player(InputHandler input, float x, float y) {

        this.input = input;
	this.x = x;
	this.y = y;

	width = 50;
        height = 50;
    }

    @Override
    public void update(double dt) {

        if (input.up) y -= speed * dt;
        if (input.down) y += speed * dt;
	if (input.left) x -= speed * dt;
        if (input.right) x += speed * dt;
    }

    @Override
    public void render(Graphics g) {

        g.setColor(Color.YELLOW);

        g.fillRect(
            (int)x,
            (int)y,
            (int)width,
            (int)height
        );
    }
}
