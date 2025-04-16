import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.*;

public class Line extends JPanel {
    private boolean isClicked = false;
    private boolean isHovered = false;
    private boolean isHorizontalLine;
    private boolean isSelected = false;
    private int row;
    private int col;
    private GamePanel gamePanel;

    public Line(int positionX, int positionY, int width, int height, GamePanel gamePanel, int row, int col, boolean isHorizontalLine) {
        this.gamePanel = gamePanel;
        this.row = row;
        this.col = col;
        this.isHorizontalLine = isHorizontalLine;
        this.setBounds(positionX, positionY, width, height);
        this.setOpaque(true);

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
                if (!isSelected) {
                    isClicked = true;
                    isSelected = true;
                    Move move = new Move(col, row, isHorizontalLine);
                    gamePanel.applyMove(move);
                    repaint();
                }
            }
        });

        // Kiểm tra trạng thái ban đầu từ GameBoard
        updateSelectionStatus();
    }

    public void setSelected(boolean selected) {
        this.isSelected = selected;
        this.isClicked = selected;
        updateSelectionStatus();
        repaint();
    }

    private void updateSelectionStatus() {
        boolean[][] horizontalLines = gamePanel.getGameBoard().getHorizontalLines();
        boolean[][] verticalLines = gamePanel.getGameBoard().getVerticalLines();
        if (isHorizontalLine) {
            if (row >= 0 && row < horizontalLines.length && col >= 0 && col < horizontalLines[0].length) {
                isSelected = horizontalLines[row][col];
                isClicked = isSelected;
            }
        } else {
            if (row >= 0 && row < verticalLines.length && col >= 0 && col < verticalLines[0].length) {
                isSelected = verticalLines[row][col];
                isClicked = isSelected;
            }
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        if (isClicked || isSelected) {
            g.setColor(Color.LIGHT_GRAY);
        } else if (isHovered) {
            g.setColor(Color.GRAY);
        } else {
            g.setColor(new Color(255, 255, 255, 0)); // Trong suốt
        }

        g.fillRect(0, 0, getWidth(), getHeight());
    }

    public boolean isHorizontal() {
        return isHorizontalLine;
    }

    public int getRow() {
        return row;
    }

    public int getCol() {
        return col;
    }
}