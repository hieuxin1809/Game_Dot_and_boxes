import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.*;

class Line extends JPanel {
    public boolean isClicked = false;
    private boolean isHovered = false;
    private boolean isHorizontalLine;
    private boolean isSelected = false;

    public Line(int positionX, int positionY, int width, int height, GamePanel gamePanel, int row, int col, boolean isHorizontalLine) {
        this.isHorizontalLine = isHorizontalLine;
        this.setBounds(positionX, positionY, width, height);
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
                isClicked = true;
                repaint();
                if(!isSelected) {
                    GamePanel.setIsSelectedLine(row, col, isHorizontalLine, gamePanel);
                }
                isSelected = true;
            }
        });
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        if (isClicked) {
            g.setColor(Color.LIGHT_GRAY);
        } else if (isHovered) {
            g.setColor(Color.GRAY);
        } else {
            g.setColor(new Color(255, 255, 255, 0));
        }

        g.fillRect(0, 0, getWidth(), getHeight());
    }
}

class Dot extends JPanel{
    public Dot (int positionX, int positionY, int width, int height) {
        this.setBounds(positionX,positionY,width,height);
        this.setOpaque(false);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.setColor(Color.black);
        g.fillOval(0,0, getWidth(), getHeight());
    }
}