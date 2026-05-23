package gameengine;

import java.awt.Graphics;
import java.awt.Color;
import java.awt.image.BufferStrategy;

import java.util.ArrayList;
import java.util.List;

public class GameEngine implements Runnable {

    private final int width = 800;
    private final int height = 600;

    private final GameWindow window;
    private final InputHandler input;

    private Thread gameThread;

    private boolean running = false;

    private final List<Entity> entities =
        new ArrayList<>();

    public GameEngine() {

        window = new GameWindow(
            "Java Game Engine",
            width,
            height
        );

        input = new InputHandler();
        window.getCanvas().addKeyListener(input);
        entities.add(new Player(input, 100, 100));
    }

    public synchronized void start() {

        if (running) return;
        running = true;

        gameThread =
            new Thread(this, "GameLoopThread");

        gameThread.start();
    }

    @Override
    public void run() {

        final double targetUPS = 60.0;

        final double nsPerUpdate =
            1_000_000_000.0 / targetUPS;

        long lastTime = System.nanoTime();
        double delta = 0;
        long timer = System.currentTimeMillis();
        int frames = 0;

        while (running) {

            long now = System.nanoTime();
            delta += (now - lastTime) / nsPerUpdate;

	    double dt = (now - lastTime) / 1_000_000_000.0;
            lastTime = now;

            while (delta >= 1) {

                update(dt);
                delta--;
            }

            render();
            frames++;

            if (
                System.currentTimeMillis() - timer >= 1000
            ) {

                System.out.println(
                    "FPS: " + frames
                );

                frames = 0;
                timer += 1000;
            }

            try {

                Thread.sleep(1);

            } catch (InterruptedException e) {

                e.printStackTrace();
            }
        }
    }

    private void update(double dt) {

        input.update();

        for (Entity e : entities) {
            e.update(dt);
        }
    }

    private void render() {

        BufferStrategy bs = window.getCanvas().getBufferStrategy();

        if (bs == null) {

            window.getCanvas()
                  .createBufferStrategy(3);

            return;
        }

        Graphics g = bs.getDrawGraphics();
        g.setColor(Color.BLACK);
        g.fillRect(0, 0, width, height);

        for (Entity e : entities) {
            e.render(g);
        }

        g.dispose();
        bs.show();
    }
}
