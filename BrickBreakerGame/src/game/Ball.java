package game;

import java.awt.*;

public class Ball {
    private int x = 120, y = 350;
    private int xDir = -1, yDir = -2;
    private final int size = 20;

    public void move() {
        x += xDir;
        y += yDir;
    }

    public void draw(Graphics g) {
        g.setColor(Color.yellow);
        g.fillOval(x, y, size, size);
    }

    public Rectangle getRect() {
        return new Rectangle(x, y, size, size);
    }

    public void reverseX() { xDir = -xDir; }
    public void reverseY() { yDir = -yDir; }

    public int getX() { return x; }
    public int getY() { return y; }
}
