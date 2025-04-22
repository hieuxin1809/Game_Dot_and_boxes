import javax.swing.JPanel;
import java.awt.*;
import javax.swing.SwingUtilities;

public class GamePanel extends JPanel {
    private int sizeOfOneEle;
    private int objectSize;
    private int default_dx;
    private int default_dy;
    private GameBoard gameBoard;
    private Panel panel;
    private BotStrategy bot;
    private Move latestMove; // Lưu nước đi mới nhất
    private String boardSize; // Lưu kích thước bảng
    private App app; // Tham chiếu đến App để chuyển màn hình
    private boolean onePlayerMode; // Lưu chế độ chơi (1 người hay 2 người)
    private String difficulty; // Lưu mức độ khó

    public GamePanel(String boardSize, Panel panel, boolean onePlayerMode, String difficulty, App app) {
        this.panel = panel;
        this.app = app;
        this.boardSize = boardSize;
        this.onePlayerMode = onePlayerMode;
        this.difficulty = difficulty;
        this.gameBoard = new GameBoard(boardSize);

        // Chọn bot dựa trên mức độ khó (từ phiên bản 1)
        if (difficulty.equals("Hard")) {
            this.bot = new HardAlphaBetaBot(); // Bot khó
        } else if (difficulty.equals("Medium")) {
            this.bot = new MediumAlphaBetaBot(); // Bot trung bình
        } else {
            this.bot = new GreedyBot(); // Bot dễ
        }

        this.setBackground(Color.WHITE);
        this.setSize(970, 580);
        this.setLayout(null);

        // Lưu chế độ chơi (chống lại bot hay không)
        Panel.isAgainstBot = onePlayerMode;

        loadDimensions(boardSize);
        generateGameBoard();
    }

    // Constructor phụ (từ cả hai phiên bản)
    public GamePanel(String boardSize, Panel panel, App app) {
        this(boardSize, panel, true, "Easy", app);
    }

    private void loadDimensions(String boardSize) {
        int m = gameBoard.getM();
        int n = gameBoard.getN();
        if (n == 2) {
            sizeOfOneEle = 220;
            default_dy = 60;
        } else {
            sizeOfOneEle = (580 - 40) / n;
            default_dy = 20;
        }
        objectSize = sizeOfOneEle / 4;
        default_dx = (970 - sizeOfOneEle * m) / 2;
    }

    private void generateGameBoard() {
        int m = gameBoard.getM();
        int n = gameBoard.getN();

        // Tạo các chấm (Dot)
        for (int i = 0; i <= n; i++) {
            for (int j = 0; j <= m; j++) {
                this.add(new Dot(
                        default_dx + j * sizeOfOneEle - objectSize / 2, // Tọa độ x căn giữa
                        default_dy + i * sizeOfOneEle - objectSize / 2, // Tọa độ y căn giữa
                        objectSize, // Đường kính Dot
                        objectSize
                ));
            }
        }

        // Tạo các đường ngang và dọc (Line)
        for (int i = 0; i < 2 * n + 1; i++) {
            int x = i / 2;
            if (i % 2 == 0) {
                // Đường ngang
                for (int j = 0; j < m; j++) {
                    Line line = new Line(
                            default_dx + sizeOfOneEle * j, // Tọa độ x
                            default_dy + x * sizeOfOneEle - objectSize / 2, // Tọa độ y
                            sizeOfOneEle, // Chiều dài
                            objectSize, // Chiều rộng
                            this, x, j, true
                    );
                    this.add(line);
                }
            } else {
                // Đường dọc
                for (int j = 0; j <= m; j++) {
                    Line line = new Line(
                            default_dx + sizeOfOneEle * j - objectSize / 2, // Tọa độ x
                            default_dy + x * sizeOfOneEle, // Tọa độ y
                            objectSize, // Chiều rộng
                            sizeOfOneEle, // Chiều dài
                            this, x, j, false
                    );
                    this.add(line);
                }
            }
        }

        this.revalidate();
        this.repaint();
    }

    public void bringToFront(Line line) {
        setComponentZOrder(line, 0); // Đưa Line lên trên cùng (z-order thấp nhất)
        revalidate();
        repaint();
    }

    public void bringToBack(Line line) {
        setComponentZOrder(line, getComponentCount() - 1); // Đưa Line xuống dưới cùng (z-order cao nhất)
        revalidate();
        repaint();
    }

    public void applyMove(Move move, boolean isFirstPlayer) {
        // Kiểm tra hiệu ứng động (từ phiên bản 1)
        if (isAnyAnimationRunning()) {
            return; // Không xử lý nếu có hiệu ứng đang chạy
        }

        boolean scored = gameBoard.applyMove(move);
        if (scored) {
            // Cập nhật điểm số
            SoundManager.playSound("res/sounds/complete_square.wav");
            Panel.firstPlayerScore = gameBoard.getFirstPlayerScore();
            Panel.secondPlayerScore = gameBoard.getSecondPlayerScore();
            panel.updatePlayerScoreLabel();
            System.out.println("Điểm số: Người chơi 1 = " + Panel.firstPlayerScore + ", Bot = " + Panel.secondPlayerScore);
        } else {
            Panel.toggleTurn(panel); // Chuyển lượt nếu không ghi điểm
        }

        // Cập nhật trạng thái Line
        updateLinesForMove(move, isFirstPlayer);

        // Không cập nhật nhãn lượt ngay, chờ hiệu ứng hoàn tất (từ phiên bản 1)
        repaint();
        revalidate();
    }

    private void updateLinesForMove(Move move, boolean isFirstPlayer) {
        // Đặt tất cả Line về trạng thái không phải mới nhất
        for (Component comp : getComponents()) {
            if (comp instanceof Line) {
                Line line = (Line) comp;
                line.setLatestMove(false);
            }
        }

        // Cập nhật Line tương ứng với nước đi mới
        for (Component comp : getComponents()) {
            if (comp instanceof Line) {
                Line line = (Line) comp;
                if (line.getRow() == move.getRow() &&
                        line.getCol() == move.getCol() &&
                        line.isHorizontal() == move.isHorizontal()) {
                    line.setSelected(true, true, isFirstPlayer);
                    bringToFront(line);
                    line.repaint();
                    break;
                }
            }
        }

        // Lưu nước đi mới nhất
        latestMove = move;
    }

    public boolean isAnyAnimationRunning() {
        // Kiểm tra xem có hiệu ứng nào đang chạy (từ phiên bản 1)
        for (Component comp : getComponents()) {
            if (comp instanceof Line) {
                Line line = (Line) comp;
                if (line.isAnimationRunning()) {
                    return true;
                }
            }
        }
        return false;
    }

    public void onAnimationComplete() {
        // Cập nhật nhãn lượt chơi (từ phiên bản 1)
        panel.updatePlayerTurnLabel();

        // Kiểm tra game over
        if (gameBoard.isGameOver()) {
            Panel.isFirstPlayerTurn = true;
            setEnabled(false);
            for (Component comp : getComponents()) {
                comp.setEnabled(false);
            }
            // Cập nhật GameOverScreen
            app.mainPanel.remove(app.mainPanel.getComponentCount() - 1);
            GameOverScreen gameOverScreen = new GameOverScreen(
                    Panel.firstPlayerScore, Panel.secondPlayerScore, boardSize, app, onePlayerMode, difficulty, panel.firstPlayerHuman
            );
            app.mainPanel.add(gameOverScreen, "GameOverScreen");
            app.showScreen("GameOverScreen");
            return;
        }

        // Xử lý lượt bot (kết hợp cả hai phiên bản)
        if (Panel.isAgainstBot && !isAnyAnimationRunning()) {
            if ((Panel.isFirstPlayerTurn && !this.panel.firstPlayerHuman) ||
                    (!Panel.isFirstPlayerTurn && !this.panel.secondPlayerIsHuman)) {
                SwingUtilities.invokeLater(() -> {
                    Move botMove = bot.getBestMove(gameBoard);
                    if (botMove != null) {
                        applyMove(botMove, Panel.isFirstPlayerTurn);
                    }
                });
            }
        }

        repaint();
        revalidate();
    }

    public void triggerComputerFirstMove() {
        // Đảm bảo đây là lượt của bot
        if (Panel.isAgainstBot && !panel.isCurrentPlayerComputer()) {
            return;
        }

        SwingUtilities.invokeLater(() -> {
            Move botMove = bot.getBestMove(gameBoard);
            if (botMove != null) {
                applyMove(botMove, Panel.isFirstPlayerTurn);
            }
        });
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        int m = gameBoard.getM();
        int n = gameBoard.getN();
        boolean[][] isSquareActivated = gameBoard.getActivatedSquares();
        boolean[][] isFirstPlayerScore = gameBoard.getFirstPlayerScores();

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (isSquareActivated[i][j]) {
                    boolean isFirstPlayer = isFirstPlayerScore[i][j];
                    if (Panel.isAgainstBot) {
                        // Chế độ 1 người: Bot = xanh, Người = đỏ
                        boolean isComputer = (isFirstPlayer && !panel.firstPlayerHuman) ||
                                (!isFirstPlayer && !panel.secondPlayerIsHuman);
                        g.setColor(isComputer ? new Color(127, 109, 242) : new Color(245, 95, 130));
                    } else {
                        // Chế độ 2 người: Người 1 = đỏ, Người 2 = xanh
                        g.setColor(isFirstPlayer ? new Color(245, 95, 130) : new Color(127, 109, 242));
                    }
                    g.fillRect(default_dx + j * sizeOfOneEle, default_dy + i * sizeOfOneEle, sizeOfOneEle, sizeOfOneEle);
                }
            }
        }
    }

    public GameBoard getGameBoard() {
        return gameBoard;
    }
}