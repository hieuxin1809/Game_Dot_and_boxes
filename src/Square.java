import java.util.ArrayList;
import java.util.Arrays;

import javax.swing.JPanel;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class Square extends JPanel {
    public static boolean isFirstPlayerTurn = true;

    public static ArrayList<Boolean> isChoosenLine = new ArrayList<>(Arrays.asList(false, false, false, false));

    public static int cnt = 0;

    public Square(int sizeOfOneEle) {
        this.setBackground(Color.WHITE);
        this.setLayout(null);

        createLine();
    }

    private void createLine() {
        Line lineAbove = new Line(40, 20, 170, 10, 0);
        Line lineLeft = new Line(20, 40, 10, 170, 1);
        Line lineUnder = new Line(40, 220, 170, 10, 2);
        Line lineRight = new Line(220, 40, 10, 170, 3);

        this.add(lineAbove);
        this.add(lineLeft);
        this.add(lineUnder);
        this.add(lineRight);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        if (cnt == 4) {
            g.setColor(isFirstPlayerTurn ? Color.BLUE : Color.RED);
            g.fillRect(25, 25, 200,200);

            cnt = 0;
        }

        g.setColor(Color.cyan);
        g.fillOval(10, 10, 30, 30);// top left
        g.fillOval(10, 210, 30, 30);// bottom left
        g.fillOval(210, 10, 30, 30);// top right
        g.fillOval(210, 210, 30, 30);// bottom right
    }

}

class Line extends JPanel {
    private boolean isClicked = false;
    private boolean isHovered = false;

    public Line(int positionX, int positionY, int width, int height, int index) {
        this.setBounds(positionX, positionY, width, height);
        this.setBackground(Color.LIGHT_GRAY);

        // Lắng nghe sự kiện chuột
        this.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                isHovered = true;
                repaint();
            }

            @Override
            public void mouseExited(MouseEvent e) {
                isHovered = false;
                repaint();
            }

            @Override
            public void mousePressed(MouseEvent e) {
                if (!Square.isChoosenLine.get(index)) {
                    isClicked = true;
                    Square.isChoosenLine.set(index, true);
                    Square.cnt++;

                    repaint();
                    getParent().repaint();
                    Square.isFirstPlayerTurn = !Square.isFirstPlayerTurn;
                }
            }
        });
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        if (isClicked) {
            g.setColor(Color.GRAY);
        } else if (isHovered) {
            g.setColor(Color.LIGHT_GRAY);
        } else {
            g.setColor(Color.BLACK);
        }

        g.fillRect(0, 0, getWidth(), getHeight());
    }
}