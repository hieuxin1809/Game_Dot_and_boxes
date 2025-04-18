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
    private boolean isFirstPlayer; // Lưu người chơi thực hiện nước đi
    private boolean isLatestMove; // Xác định xem đây có phải là nước đi mới nhất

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
                    isFirstPlayer = gamePanel.getGameBoard().isFirstPlayerTurn(); // Lưu người chơi hiện tại
                    isLatestMove = true; // Đánh dấu là nước đi mới nhất
                    Move move = new Move(col, row, isHorizontalLine);
                    gamePanel.applyMove(move, isFirstPlayer); // Truyền thông tin người chơi
                    repaint();
                }
            }
        });

        // Kiểm tra trạng thái ban đầu từ GameBoard
        updateSelectionStatus();
    }

    public void setSelected(boolean selected, boolean isLatest, boolean isFirstPlayer) {
        this.isSelected = selected;
        this.isClicked = selected;
        this.isLatestMove = isLatest;
        this.isFirstPlayer = isFirstPlayer;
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
            if (isLatestMove) {
                // Màu đỏ cho người chơi 1, màu xanh cho người chơi 2
                g.setColor(isFirstPlayer ? new Color(255, 0, 0) : new Color(0, 0, 255));
            } else {
                // Các nước đi cũ hiển thị màu xám
                g.setColor(Color.LIGHT_GRAY);
            }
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

    public void setLatestMove(boolean latest) {
        this.isLatestMove = latest;
        repaint();
    }
}