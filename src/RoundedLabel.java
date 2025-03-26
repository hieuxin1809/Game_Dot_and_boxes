import javax.swing.*;
import java.awt.*;

class RoundedLabel extends JLabel {
    private int arcWidth, arcHeight;
    public RoundedLabel(String text, int arcWidth, int arcHeight) {
        super(text, SwingConstants.CENTER);
        this.arcWidth = arcWidth;
        this.arcHeight = arcHeight;
        setOpaque(false); // Cho phép vẽ nền tùy chỉnh
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        // Vẽ nền bo góc (Lùi 1px để tránh bị cắt viền)
        g2.setColor(Color.WHITE);
        g2.fillRoundRect(1, 1, getWidth() - 2, getHeight() - 2, arcWidth, arcHeight);

        super.paintComponent(g); // Vẽ chữ sau khi đã vẽ nền
        g2.dispose();
    }
}