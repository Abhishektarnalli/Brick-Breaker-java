package game;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class GamePanel extends JPanel implements KeyListener, ActionListener {

    private boolean play = false;
    private int score = 0;

    private Timer timer;
    private int delay = 8;

    private Paddle paddle;
    private Ball ball;
    private Brick bricks;

    public GamePanel() {
        paddle = new Paddle();
        ball = new Ball();
        bricks = new Brick(3, 7); // 3 rows, 7 columns

        addKeyListener(this);
        setFocusable(true);
        setFocusTraversalKeysEnabled(false);

        timer = new Timer(delay, this);
        timer.start();
    }

    public void paint(Graphics g) {
        // background
        g.setColor(Color.black);
        g.fillRect(1, 1, 692, 592);

        // draw bricks
        bricks.draw((Graphics2D) g);

        // draw paddle
        paddle.draw(g);

        // draw ball
        ball.draw(g);

        // draw score
        g.setColor(Color.white);
        g.setFont(new Font("serif", Font.BOLD, 25));
        g.drawString("Score: " + score, 520, 30);

        // game over
        if (!play && ball.getY() > 570) {
            g.setColor(Color.red);
            g.setFont(new Font("serif", Font.BOLD, 40));
            g.drawString("Game Over", 230, 300);
        }

        // win condition
        if (score == bricks.getTotalBricks() * 5) {
            g.setColor(Color.green);
            g.setFont(new Font("serif", Font.BOLD, 40));
            g.drawString("You Won!", 250, 300);
        }

        g.dispose();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        timer.start();

        if (play) {
            ball.move();

            // ball hits paddle
            if (ball.getRect().intersects(paddle.getRect())) {
                ball.reverseY();
            }

            // ball hits brick
            A: for (int i = 0; i < bricks.map.length; i++) {
                for (int j = 0; j < bricks.map[0].length; j++) {
                    if (bricks.map[i][j] > 0) {
                        Rectangle brickRect = bricks.getBrickRect(i, j);
                        if (ball.getRect().intersects(brickRect)) {
                            bricks.setBrickValue(0, i, j);
                            score += 5;
                            ball.reverseY();
                            break A;
                        }
                    }
                }
            }

            // ball hits walls
            if (ball.getX() < 0 || ball.getX() > 670) ball.reverseX();
            if (ball.getY() < 0) ball.reverseY();
        }
        repaint();
    }

    @Override
    public void keyPressed(KeyEvent e) {
        if (e.getKeyCode() == KeyEvent.VK_RIGHT) {
            play = true;
            paddle.moveRight();
        }
        if (e.getKeyCode() == KeyEvent.VK_LEFT) {
            play = true;
            paddle.moveLeft();
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {}
    @Override
    public void keyTyped(KeyEvent e) {}
}