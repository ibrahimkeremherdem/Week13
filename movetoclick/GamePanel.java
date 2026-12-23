package movetoclick;

import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.*;

public class GamePanel extends JPanel {

    int ballX;
    int ballY;
    int ballWidth = 20;
    int mouseX;
    int mouseY;
    int step = 5;
    boolean initialized = false;
    boolean clicked = false;

    Timer timer;

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);

        if (!initialized) {
            ballX = getWidth() / 2;
            ballY = getHeight() / 2;
            mouseX = ballX;
            mouseY = ballY;
            initialized = true;
        }

        g.setColor(Color.BLUE);
        g.fillOval(ballX - ballWidth / 2, ballY - ballWidth / 2, ballWidth, ballWidth);

        if (clicked) {
            g.setColor(Color.RED);
            g.fillOval(mouseX - 2, mouseY - 2, 5, 5);
        }
    }

    public GamePanel() {
        setPreferredSize(new Dimension(500, 500));
        setFocusable(true);

        addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                mouseX = e.getX();
                mouseY = e.getY();
                clicked = true;

                if (!timer.isRunning()) {
                    timer.start();
                }
            }
        });

        timer = new Timer(16, e -> {
            int dx = mouseX - ballX;
            int dy = mouseY - ballY;

            if (Math.abs(dx) <= step) {
                ballX = mouseX;
            } else if (dx > 0) {
                ballX += step;
            } else {
                ballX -= step;
            }

            if (Math.abs(dy) <= step) {
                ballY = mouseY;
            } else if (dy > 0) {
                ballY += step;
            } else {
                ballY -= step;
            }

            if (ballX == mouseX && ballY == mouseY) {
                timer.stop();
            }

            repaint();
        });
    }
}
