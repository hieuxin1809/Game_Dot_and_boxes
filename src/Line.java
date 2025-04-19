import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.geom.Area;
import java.awt.geom.Ellipse2D;
import java.awt.geom.Rectangle2D;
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
        this.setOpaque(false); // Đặt nền trong suốt để hiển thị GamePanel bên dưới
        this.isFirstPlayer = Panel.isFirstPlayerTurn;

        // Lắng nghe sự kiện chuột
        this.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                if (!isSelected) { // Chỉ đưa lên khi chưa được chọn
                    isHovered = true;
                    gamePanel.bringToFront(Line.this); // Đưa Line lên trên cùng khi hover
                    repaint();
                }
            }

            @Override
            public void mouseExited(MouseEvent e) {
                if(!isSelected) {
                    isHovered = false;
                    gamePanel.bringToBack(Line.this);
                    repaint();
                }
            }

            @Override
            public void mousePressed(MouseEvent e) {
                if (!isSelected) { // Chỉ xử lý khi chưa được chọn
                    isClicked = true;
                    isSelected = true;
                    isFirstPlayer = gamePanel.getGameBoard().isFirstPlayerTurn(); // Lưu người chơi hiện tại
                    isLatestMove = true; // Đánh dấu là nước đi mới nhất
                    Move move = new Move(col, row, isHorizontalLine);
                    gamePanel.bringToFront(Line.this); // Đưa Line lên trên cùng khi click
                    gamePanel.applyMove(move, isFirstPlayer); // Truyền thông tin người chơi
                    SoundManager.playSound("res/sounds/pop_sound.wav");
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
        Graphics2D g2d = (Graphics2D) g;
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        // Xác định màu sắc
        if (isClicked || isSelected) {
            if (isLatestMove) {
                // Màu đỏ cho người chơi 1, màu xanh cho người chơi 2
                g2d.setColor(Color.GRAY);
            } else {
                // Các nước đi cũ hiển thị màu xám
                g2d.setColor(Color.LIGHT_GRAY);
            }
        } else if (isHovered) {
            g2d.setColor(isFirstPlayer ? new Color(255, 0, 0) : new Color(0, 0, 255));
        } else {
            g2d.setColor(new Color(250, 250, 250, 255)); // Trong suốt
        }

        // Vẽ hình dạng tùy chỉnh nếu không trong suốt
        if (g2d.getColor().getAlpha() != 0) {
            Area lineArea;
            if (isHorizontalLine) {
                // Tạo hình chữ nhật chính
                Rectangle2D rect = new Rectangle2D.Double(0, 0, getWidth(), getHeight());
                lineArea = new Area(rect);

                // Tạo hai hình tròn ở hai đầu để trừ đi (lõm nửa hình tròn)
                double diameter = getHeight(); // Đường kính bằng chiều rộng của Line (height)
                Ellipse2D circleLeft = new Ellipse2D.Double(-diameter / 2, 0, diameter, diameter);
                Ellipse2D circleRight = new Ellipse2D.Double(getWidth() - diameter / 2, 0, diameter, diameter);

                // Trừ hai hình tròn khỏi hình chữ nhật
                lineArea.subtract(new Area(circleLeft));
                lineArea.subtract(new Area(circleRight));
            } else {
                // Tạo hình chữ nhật chính cho đường dọc
                Rectangle2D rect = new Rectangle2D.Double(0, 0, getWidth(), getHeight());
                lineArea = new Area(rect);

                // Tạo hai hình tròn ở đầu trên và dưới
                double diameter = getWidth(); // Đường kính bằng chiều rộng của Line (width)
                Ellipse2D circleTop = new Ellipse2D.Double(0, -diameter / 2, diameter, diameter);
                Ellipse2D circleBottom = new Ellipse2D.Double(0, getHeight() - diameter / 2, diameter, diameter);

                // Trừ hai hình tròn khỏi hình chữ nhật
                lineArea.subtract(new Area(circleTop));
                lineArea.subtract(new Area(circleBottom));
            }

            // Vẽ hình dạng
            g2d.fill(lineArea);
        }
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