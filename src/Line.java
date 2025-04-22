import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.geom.Area;
import java.awt.geom.Ellipse2D;
import java.awt.geom.Rectangle2D;
import javax.swing.*;
import java.util.Timer;
import java.util.TimerTask;

public class Line extends JPanel {
    private boolean isClicked = false;
    private boolean isHovered = false;
    private boolean isHorizontalLine;
    private boolean isSelected = false;
    private int row;
    private int col;
    private GamePanel gamePanel;
    private boolean isFirstPlayer;
    private boolean isLatestMove;
    private float fillProgress = 0.0f; // Tiến trình tô màu (0.0 đến 1.0)
    private Timer animationTimer; // Timer cho hiệu ứng
    private boolean isAnimationRunning = false; // Trạng thái hiệu ứng

    public Line(int positionX, int positionY, int width, int height, GamePanel gamePanel, int row, int col, boolean isHorizontalLine) {
        this.gamePanel = gamePanel;
        this.row = row;
        this.col = col;
        this.isHorizontalLine = isHorizontalLine;
        this.setBounds(positionX, positionY, width, height);
        this.setOpaque(false);
        this.isFirstPlayer = Panel.isFirstPlayerTurn;

        // Lắng nghe sự kiện chuột
        this.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                if(Panel.isAgainstBot) {
                    if (!isSelected && Panel.firstPlayerHuman && isFirstPlayer) {//nếu là người và người đi trước là người
                        isHovered = true;
                        gamePanel.bringToFront(Line.this);
                        repaint();
                    }
                    if (!isSelected && !Panel.firstPlayerHuman && isFirstPlayer) {//nếu là người và người đi trước là máy
                        isHovered = true;
                        gamePanel.bringToFront(Line.this);
                        repaint();
                    }
                } else {
                    if (!isSelected) {
                        isHovered = true;
                        gamePanel.bringToFront(Line.this);
                        repaint();
                    }
                }
            }

            @Override
            public void mouseExited(MouseEvent e) {
                if (!isSelected) {
                    isHovered = false;
                    gamePanel.bringToBack(Line.this);
                    repaint();
                }
            }

            @Override
            public void mousePressed(MouseEvent e) {
                if (!isSelected && !gamePanel.isAnyAnimationRunning()) { // Kiểm tra không có hiệu ứng đang chạy
                    isClicked = true;
                    isSelected = true;
                    isFirstPlayer = gamePanel.getGameBoard().isFirstPlayerTurn();
                    isLatestMove = true;
                    Move move = new Move(col, row, isHorizontalLine);
                    gamePanel.bringToFront(Line.this);
                    gamePanel.applyMove(move, isFirstPlayer);
                    SoundManager.playSound("res/sounds/pop_sound.wav");
                    startFillAnimation();
                }
            }
        });

        // Kiểm tra trạng thái ban đầu từ GameBoard
        updateSelectionStatus();
    }

    // Bắt đầu hiệu ứng tô màu
    private void startFillAnimation() {
        fillProgress = 0.0f;
        isAnimationRunning = true;
        if (animationTimer != null) {
            animationTimer.cancel();
        }
        animationTimer = new Timer();
        animationTimer.scheduleAtFixedRate(new TimerTask() {
            @Override
            public void run() {
                fillProgress += 0.075f; // Tăng tiến trình
                if (fillProgress >= 1.0f) {
                    fillProgress = 1.0f;
                    isAnimationRunning = false;
                    animationTimer.cancel();
                    gamePanel.onAnimationComplete(); // Thông báo khi hiệu ứng hoàn tất
                }
                repaint();
            }
        }, 0, 20); // Cập nhật mỗi 20ms
    }

    public void setSelected(boolean selected, boolean isLatest, boolean isFirstPlayer) {
        this.isSelected = selected;
        this.isClicked = selected;
        this.isLatestMove = isLatest;
        this.isFirstPlayer = isFirstPlayer;
        if (selected && isLatest && !isAnimationRunning) {
            startFillAnimation(); // Kích hoạt hiệu ứng cho nước đi mới nhất
        } else if (selected) {
            fillProgress = 1.0f; // Tô đầy ngay nếu không phải nước đi mới nhất
            isAnimationRunning = false;
        } else {
            fillProgress = 0.0f;
            isAnimationRunning = false;
        }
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
            if(Panel.firstPlayerHuman) {
                g2d.setColor(Panel.isFirstPlayerTurn ? new Color(255, 0, 0) : new Color(0, 0, 255));
            } else {
                g2d.setColor(Panel.isFirstPlayerTurn ? new Color(0, 0, 255) : new Color(255, 0, 0));
            }
        } else {
            g2d.setColor(new Color(250, 250, 250, 255)); // Trong suốt
        }

        // Vẽ hình dạng tùy chỉnh nếu không trong suốt
        if (g2d.getColor().getAlpha() != 0) {
            Area lineArea;
            if (!isSelected && !isClicked) {
                // Vẽ toàn bộ hình dạng khi chưa chọn
                if (isHorizontalLine) {
                    Rectangle2D rect = new Rectangle2D.Double(0, 0, getWidth(), getHeight());
                    lineArea = new Area(rect);
                    double diameter = getHeight();
                    Ellipse2D circleLeft = new Ellipse2D.Double(-diameter / 2, 0, diameter, diameter);
                    Ellipse2D circleRight = new Ellipse2D.Double(getWidth() - diameter / 2, 0, diameter, diameter);
                    lineArea.subtract(new Area(circleLeft));
                    lineArea.subtract(new Area(circleRight));
                } else {
                    Rectangle2D rect = new Rectangle2D.Double(0, 0, getWidth(), getHeight());
                    lineArea = new Area(rect);
                    double diameter = getWidth();
                    Ellipse2D circleTop = new Ellipse2D.Double(0, -diameter / 2, diameter, diameter);
                    Ellipse2D circleBottom = new Ellipse2D.Double(0, getHeight() - diameter / 2, diameter, diameter);
                    lineArea.subtract(new Area(circleTop));
                    lineArea.subtract(new Area(circleBottom));
                }
            } else {
                // Logic hiện tại cho trạng thái đã chọn
                if (isHorizontalLine) {
                    double fillWidth = getWidth() * fillProgress;
                    Rectangle2D rect = new Rectangle2D.Double(0, 0, fillWidth, getHeight());
                    lineArea = new Area(rect);
                    double diameter = getHeight();
                    Ellipse2D circleLeft = new Ellipse2D.Double(-diameter / 2, 0, diameter, diameter);
                    Ellipse2D circleRight = new Ellipse2D.Double(fillWidth - diameter / 2, 0, diameter, diameter);
                    lineArea.subtract(new Area(circleLeft));
                    if (fillProgress >= 1.0f) {
                        lineArea.subtract(new Area(circleRight));
                    }
                } else {
                    double fillHeight = getHeight() * fillProgress;
                    Rectangle2D rect = new Rectangle2D.Double(0, 0, getWidth(), fillHeight);
                    lineArea = new Area(rect);
                    double diameter = getWidth();
                    Ellipse2D circleTop = new Ellipse2D.Double(0, -diameter / 2, diameter, diameter);
                    Ellipse2D circleBottom = new Ellipse2D.Double(0, fillHeight - diameter / 2, diameter, diameter);
                    lineArea.subtract(new Area(circleTop));
                    if (fillProgress >= 1.0f) {
                        lineArea.subtract(new Area(circleBottom));
                    }
                }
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
        if (latest && !isAnimationRunning) {
            startFillAnimation();
        }
        repaint();
    }

    public boolean isAnimationRunning() {
        return isAnimationRunning;
    }
}