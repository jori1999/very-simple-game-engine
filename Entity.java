package gameengine;

import java.awt.Graphics;

public abstract class Entity {

    protected float x;
    protected float y;

    protected float width;
    protected float height;

    public abstract void update(double dt);

    public abstract void render(Graphics g);
}
