import javax.swing.*;
import java.awt.*;

public class Dot extends JPanel {
    private Color dotColor = Color.BLACK;
    private int diameter;

    public Dot(int positionX, int positionY, int width, int height) {
        this.diameter = Math.min(width, height);
        this.setBounds(positionX, positionY, diameter, diameter);
        this.setOpaque(false);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2d.setColor(dotColor);
        g2d.fillOval(0, 0, diameter - 1, diameter - 1);
    }

    public void setDotColor(Color color) {
        this.dotColor = color;
        repaint();
    }

    public int getDiameter() {
        return diameter;
    }
}
