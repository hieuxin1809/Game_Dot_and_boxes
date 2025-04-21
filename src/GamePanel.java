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

    private boolean onePlayerMode; // Thêm biến này để lưu chế độ chơi
    private String difficulty; // Thêm biến này để lưu độ khó

    public GamePanel(String boardSize, Panel panel, boolean onePlayerMode, String difficulty, App app) {
        this.panel = panel;
        this.app = app;
        this.boardSize = boardSize;
        this.onePlayerMode = onePlayerMode; // Lưu chế độ chơi
        this.difficulty = difficulty;
        this.gameBoard = new GameBoard(boardSize);

        // Select correct bot based on difficulty
        if (difficulty.equals("Hard")) {
            this.bot = new HardAlphaBetaBot(); // Use AlphaBetaBot for hard difficulty
        } else if (difficulty.equals("Medium")) {
            this.bot = new MediumAlphaBetaBot(); // Use AlphaBetaBot for medium difficulty
        } else {
            this.bot = new GreedyBot(); // Use GreedyBot for easy difficulty
        }

        this.setBackground(Color.WHITE);
        this.setSize(970, 580);
        this.setLayout(null);

        // Store whether it's one player mode (against bot)
        Panel.isAgainstBot = onePlayerMode;

        loadDimensions(boardSize);
        generateGameBoard();
    }

    public GamePanel(String boardSize, Panel panel, App app) {
        this(boardSize, panel, true, "Easy", app);
    }

    private void loadDimensions(String boardSize) {
        int m = gameBoard.getM();
        int n = gameBoard.getN();
        if(n == 2) {
            sizeOfOneEle = 220;
            default_dy = 60;
        } else {
            sizeOfOneEle = (580 - 40) / n;
            default_dy = 20;
        }
        objectSize = sizeOfOneEle/4;
        default_dx = (970 - sizeOfOneEle * m) / 2;
    }

    private void generateGameBoard() {
        int m = gameBoard.getM();
        int n = gameBoard.getN();

        // Tạo các chấm (Dot)
        for (int i = 0; i <= n; i++) {
            for (int j = 0; j <= m; j++) {
                this.add(new Dot(
                        default_dx + j * sizeOfOneEle - objectSize/2, // Tọa độ x căn giữa giao điểm
                        default_dy + i * sizeOfOneEle - objectSize/2, // Tọa độ y căn giữa giao điểm
                        objectSize, // Đường kính Dot
                        objectSize // Đường kính Dot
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
                            default_dx + sizeOfOneEle * j, // Tọa độ x bắt đầu từ Dot
                            default_dy + x * sizeOfOneEle - objectSize / 2, // Tọa độ y căn giữa giữa các Dot
                            sizeOfOneEle, // Chiều dài bằng khoảng cách giữa 2 Dot
                            objectSize, // Chiều rộng dựa trên objectSize
                            this, x, j, true
                    );
                    this.add(line);
                }
            } else {
                // Đường dọc
                for (int j = 0; j <= m; j++) {
                    Line line = new Line(
                            default_dx + sizeOfOneEle * j - objectSize / 2, // Tọa độ x căn giữa giữa các Dot
                            default_dy + x * sizeOfOneEle, // Tọa độ y bắt đầu từ Dot
                            objectSize, // Chiều rộng dựa trên objectSize
                            sizeOfOneEle, // Chiều dài bằng khoảng cách giữa 2 Dot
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
        setComponentZOrder(line, 0); // Đặt Line ở vị trí z-order thấp nhất (hiển thị trên cùng)
        revalidate();
        repaint();
    }

    public void bringToBack(Line line) {
        setComponentZOrder(line, getComponentCount() - 1); // Đặt Line ở vị trí z-order thấp nhất (hiển thị trên cùng)
        revalidate();
        repaint();
    }

    public void applyMove(Move move, boolean isFirstPlayer) {
        if (isAnyAnimationRunning()) {
            return; // Không xử lý nước đi nếu có hiệu ứng đang chạy
        }

        boolean scored = gameBoard.applyMove(move);
        if (scored) {
            // Cập nhật điểm số dựa trên GameBoard
            SoundManager.playSound("res/sounds/complete_square.wav");
            Panel.firstPlayerScore = gameBoard.getFirstPlayerScore();
            Panel.secondPlayerScore = gameBoard.getSecondPlayerScore();
            panel.updatePlayerScoreLabel();
            System.out.println("Điểm số (Panel): Người chơi 1 = " + Panel.firstPlayerScore + ", Bot = " + Panel.secondPlayerScore);
        } else {
            Panel.toggleTurn(panel);
        }

        // Cập nhật trạng thái cạnh được chọn và màu sắc
        updateLinesForMove(move, isFirstPlayer);

        // Không cập nhật nhãn hoặc gọi bot ngay, đợi hiệu ứng hoàn tất
        repaint();
        revalidate();
    }

    private void updateLinesForMove(Move move, boolean isFirstPlayer) {
        // Đặt tất cả các Line không phải là nước đi mới nhất về trạng thái không phải mới nhất
        for (Component comp : getComponents()) {
            if (comp instanceof Line) {
                Line line = (Line) comp;
                line.setLatestMove(false);
            }
        }

        // Tìm và cập nhật Line tương ứng với nước đi mới
        for (Component comp : getComponents()) {
            if (comp instanceof Line) {
                Line line = (Line) comp;
                if (line.getRow() == move.getRow() &&
                        line.getCol() == move.getCol() &&
                        line.isHorizontal() == move.isHorizontal()) {
                    line.setSelected(true, true, isFirstPlayer); // Kích hoạt hiệu ứng
                    bringToFront(line); // Đưa Line lên trên cùng
                    line.repaint();
                    break;
                }
            }
        }

        // Lưu nước đi mới nhất
        latestMove = move;
    }

    public boolean isAnyAnimationRunning() {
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
        // Cập nhật nhãn lượt chơi
        panel.updatePlayerTurnLabel();

        // Kiểm tra xem trò chơi đã kết thúc chưa
        if (gameBoard.isGameOver()) {
            Panel.isFirstPlayerTurn = true;
            // Vô hiệu hóa bảng chơi
            setEnabled(false);
            for (Component comp : getComponents()) {
                comp.setEnabled(false);
            }

            // Cập nhật GameOverScreen với điểm số mới
            app.mainPanel.remove(app.mainPanel.getComponentCount() - 1); // Xóa GameOverScreen cũ
            GameOverScreen gameOverScreen = new GameOverScreen(Panel.firstPlayerScore, Panel.secondPlayerScore, boardSize, app, onePlayerMode, difficulty,panel.firstPlayerHuman);
            app.mainPanel.add(gameOverScreen, "GameOverScreen");
            app.showScreen("GameOverScreen");
            return;
        }

        // Nếu đến lượt bot, để bot tự động đi
        if (Panel.isAgainstBot && !Panel.isFirstPlayerTurn) {
            SwingUtilities.invokeLater(() -> {
                if (!isAnyAnimationRunning()) {
                    Move botMove = bot.getBestMove(gameBoard);
                    if (botMove != null) {
                        applyMove(botMove, false); // Bot là người chơi 2
                    }
                }
            });
        }

        repaint();
        revalidate();
    }

    public void triggerComputerFirstMove() {
        // Đảm bảo rằng đây là lượt của máy tính
        if (Panel.isAgainstBot && !panel.isCurrentPlayerComputer()) {
            return; // Không cần thực hiện nếu không phải lượt của máy tính
        }

        // Sử dụng SwingUtilities.invokeLater để đảm bảo UI đã được khởi tạo
        SwingUtilities.invokeLater(() -> {
            Move botMove = bot.getBestMove(gameBoard);
            if (botMove != null) {
                // Sử dụng Panel.isFirstPlayerTurn thay vì hardcode true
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
                    // Xác định người chơi đã hoàn thành ô này
                    boolean isFirstPlayer = isFirstPlayerScore[i][j];

                    if (Panel.isAgainstBot) {
                        // Chế độ 1 người chơi: Máy tính = xanh, Người = đỏ
                        boolean isComputer = (isFirstPlayer && !panel.firstPlayerHuman) ||
                                (!isFirstPlayer && !panel.secondPlayerIsHuman);
                        g.setColor(isComputer ? new Color(127, 109, 242) : new Color(245, 95, 130));
                    } else {
                        // Chế độ 2 người chơi: Người chơi 1 = đỏ, Người chơi 2 = xanh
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