import javax.swing.JPanel;
import java.awt.*;
import javax.swing.SwingUtilities;

public class GamePanel extends JPanel {
    private int sizeOfOneEle;
    private int default_dx;
    private int default_dy;
    private GameBoard gameBoard;
    private Panel panel;
    private BotStrategy bot;

    public GamePanel(String boardSize, Panel panel, boolean onePlayerMode, String difficulty) {
        this.panel = panel;
        this.gameBoard = new GameBoard(boardSize);

        // Select correct bot based on difficulty
        if (difficulty.equals("Hard")) {
            this.bot = new AlphaBetaBot(); // Use AlphaBetaBot for hard difficulty
        } else {
            this.bot = new GreedyBot(); // Use GreedyBot for medium difficulty
        }

        this.setBackground(Color.WHITE);
        this.setSize(970, 580);
        this.setLayout(null);

        // Store whether it's one player mode (against bot)
        Panel.isAgainstBot = onePlayerMode;

        loadDimensions(boardSize);
        generateGameBoard();
    }
    public GamePanel(String boardSize, Panel panel) {
        this(boardSize, panel, true, "Easy");
    }

    private void loadDimensions(String boardSize) {
        int m = gameBoard.getM();
        int n = gameBoard.getN();
        sizeOfOneEle = (580 - 40) / n;
        default_dx = (970 - sizeOfOneEle * m) / 2;
        default_dy = 20;
    }

    private void generateGameBoard() {
        int m = gameBoard.getM();
        int n = gameBoard.getN();

        // Tạo các đường ngang và dọc
        for (int i = 0; i < 2 * n + 1; i++) {
            int x = i / 2;
            if (i % 2 == 0) {
                for (int j = 0; j < m; j++) {
                    Line line = new Line(default_dx + sizeOfOneEle * j + 15, default_dy + x * sizeOfOneEle,
                            sizeOfOneEle - 20, 10, this, x, j, true);
                    this.add(line);
                }
            } else {
                for (int j = 0; j <= m; j++) {
                    Line line = new Line(default_dx + sizeOfOneEle * j, default_dy + x * sizeOfOneEle + 15,
                            10, sizeOfOneEle - 20, this, x, j, false);
                    this.add(line);
                }
            }
        }
        // Tạo các chấm
        for (int i = 0; i <= n; i++) {
            for (int j = 0; j <= m; j++) {
                this.add(new Dot(default_dx + j * sizeOfOneEle - 5, default_dy + i * sizeOfOneEle - 5, 20, 20));
            }
        }

        this.revalidate();
        this.repaint();
    }

    public void applyMove(Move move) {
        boolean scored = gameBoard.applyMove(move);
        if (scored) {
            if (Panel.isFirstPlayerTurn) {
                Panel.firstPlayerScore++;
            } else {
                Panel.secondPlayerScore++;
            }
            panel.updatePlayerScoreLabel();
        } else {
            Panel.toggleTurn(panel);
        }

        // Cập nhật trạng thái cạnh được chọn
        updateLineForMove(move);

        // Cập nhật nhãn lượt chơi
        panel.updatePlayerTurnLabel();

        repaint();
        revalidate();

        // Nếu đến lượt người chơi thứ hai (bot), để bot tự động đi
        if (Panel.isAgainstBot && !Panel.isFirstPlayerTurn) {
            SwingUtilities.invokeLater(() -> {
                Move botMove = bot.getBestMove(gameBoard);
                if (botMove != null) {
                    applyMove(botMove);
                }
            });
        }
    }

    private void updateLineForMove(Move move) {
        // Tìm đối tượng Line tương ứng với Move
        for (Component comp : getComponents()) {
            if (comp instanceof Line) {
                Line line = (Line) comp;
                if (line.getRow() == move.getRow() &&
                        line.getCol() == move.getCol() &&
                        line.isHorizontal() == move.isHorizontal()) {
                    line.setSelected(true); // Cập nhật trạng thái được chọn
                    line.repaint();
                    break;
                }
            }
        }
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
                    g.setColor(isFirstPlayerScore[i][j] ? new Color(245, 95, 130) : new Color(127, 109, 242));
                    g.fillRect(default_dx + j * sizeOfOneEle, default_dy + i * sizeOfOneEle, sizeOfOneEle, sizeOfOneEle);
                }
            }
        }
    }

    public GameBoard getGameBoard() {
        return gameBoard;
    }
}