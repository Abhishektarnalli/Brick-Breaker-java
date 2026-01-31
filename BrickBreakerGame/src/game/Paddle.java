package game;

import java.awt.*;

public class Paddle {
    private int x = 310;
    private final int y = 520;
    private final int width = 100;
    private final int height = 10;

    public void draw(Graphics g) {
        g.setColor(Color.green);
        g.fillRect(x, y, width, height);
    }

    public void moveRight() {
        if (x < 600) x += 20;
    }

    public void moveLeft() {
        if (x > 10) x -= 20;
    }

    public Rectangle getRect() {
        return new Rectangle(x, y, width, height);
    }
}