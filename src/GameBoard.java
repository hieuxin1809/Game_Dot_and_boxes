import java.awt.Color;
import java.util.ArrayList;
import java.util.List;

public class GameBoard {
    private int m, n; // Số cột (m) x số hàng (n)
    private boolean[][] isSelectedHorizontalLine; // Trạng thái đường ngang
    private boolean[][] isSelectedVerticalLine; // Trạng thái đường dọc
    private boolean[][] isSquareActivated; // Ô vuông đã được hoàn thành
    private boolean[][] isFirstPlayerScore; // Ô vuông thuộc về người chơi 1 hay 2
    private int firstPlayerScore; // Điểm số người chơi 1
    private int secondPlayerScore; // Điểm số người chơi 2
    private boolean isFirstPlayerTurn; // Lượt chơi hiện tại

    public GameBoard(String boardSize) {
        initializeBoard(boardSize);
        firstPlayerScore = 0;
        secondPlayerScore = 0;
        isFirstPlayerTurn = true; // Người chơi 1 bắt đầu
    }

    private void initializeBoard(String boardSize) {
        switch (boardSize) {
            case "Medium":
                m = 5;
                n = 4;
                break;
            case "Large":
                m = 8;
                n = 6;
                break;
            case "Extra Large":
                m = 11;
                n = 9;
                break;
            default:
                m = 3;
                n = 2;
                if (!boardSize.equals("Small")) {
                    System.err.println("Kích thước bảng không hợp lệ, mặc định là Small");
                }
        }

        isSelectedHorizontalLine = new boolean[n + 1][m];
        isSelectedVerticalLine = new boolean[n][m + 1];
        isSquareActivated = new boolean[n][m];
        isFirstPlayerScore = new boolean[n][m];
    }

    public int getM() {
        return m;
    }

    public int getN() {
        return n;
    }

    public boolean[][] getHorizontalLines() {
        return isSelectedHorizontalLine;
    }

    public boolean[][] getVerticalLines() {
        return isSelectedVerticalLine;
    }

    public boolean[][] getActivatedSquares() {
        return isSquareActivated;
    }

    public boolean[][] getFirstPlayerScores() {
        return isFirstPlayerScore;
    }

    public int getFirstPlayerScore() {
        return firstPlayerScore;
    }

    public int getSecondPlayerScore() {
        return secondPlayerScore;
    }

    public boolean isFirstPlayerTurn() {
        return isFirstPlayerTurn;
    }

    public void toggleTurn() {
        isFirstPlayerTurn = !isFirstPlayerTurn;
    }

    public boolean applyMove(Move move) {
        int row = move.getRow();
        int col = move.getCol();
        boolean isHorizontal = move.isHorizontal();

        // Đánh dấu đường đã chọn
        if (isHorizontal) {
            isSelectedHorizontalLine[row][col] = true;
        } else {
            isSelectedVerticalLine[row][col] = true;
        }

        // Kiểm tra xem có ô vuông nào được hoàn thành không
        List<int[]> scoredSquares = checkScoredSquares(row, col, isHorizontal);

        // Cập nhật điểm số
        boolean scored = !scoredSquares.isEmpty();
        if (scored) {
            System.out.println("Nước đi: " + move + ", Hoàn thành " + scoredSquares.size() + " ô vuông: " + scoredSquares);
            for (int[] square : scoredSquares) {
                int r = square[0];
                int c = square[1];
                isSquareActivated[r][c] = true;
                isFirstPlayerScore[r][c] = isFirstPlayerTurn;
                if (isFirstPlayerTurn) {
                    firstPlayerScore++;
                } else {
                    secondPlayerScore++;
                }
            }
            System.out.println("Điểm số (GameBoard): Người chơi 1 = " + firstPlayerScore + ", Bot = " + secondPlayerScore);
        } else {
            toggleTurn(); // Chuyển lượt nếu không ghi điểm
        }

        return scored;
    }

    public void undoMove(Move move, boolean scored) {
        int row = move.getRow();
        int col = move.getCol();
        boolean isHorizontal = move.isHorizontal();

        // Hoàn tác đường đã chọn
        if (isHorizontal) {
            isSelectedHorizontalLine[row][col] = false;
        } else {
            isSelectedVerticalLine[row][col] = false;
        }

        // Hoàn tác điểm số và trạng thái ô vuông nếu có
        if (scored) {
            List<int[]> scoredSquares = checkScoredSquares(row, col, isHorizontal);
            System.out.println("Hoàn tác: " + move + ", Ô vuông: " + scoredSquares);
            for (int[] square : scoredSquares) {
                int r = square[0];
                int c = square[1];
                if (isSquareActivated[r][c]) { // Chỉ hoàn tác nếu ô đã được kích hoạt
                    isSquareActivated[r][c] = false;
                    isFirstPlayerScore[r][c] = false;
                    if (isFirstPlayerTurn) {
                        firstPlayerScore--;
                    } else {
                        secondPlayerScore--;
                    }
                }
            }
            System.out.println("Điểm số sau hoàn tác (GameBoard): Người chơi 1 = " + firstPlayerScore + ", Bot = " + secondPlayerScore);
        }

        // Hoàn tác lượt
        if (!scored) {
            toggleTurn();
        }
    }

    public List<Move> getPossibleMoves() {
        List<Move> moves = new ArrayList<>();
        // Các đường ngang
        for (int i = 0; i < isSelectedHorizontalLine.length; i++) {
            for (int j = 0; j < isSelectedHorizontalLine[0].length; j++) {
                if (!isSelectedHorizontalLine[i][j]) {
                    moves.add(new Move(j, i, true));
                }
            }
        }
        // Các đường dọc
        for (int i = 0; i < isSelectedVerticalLine.length; i++) {
            for (int j = 0; j < isSelectedVerticalLine[0].length; j++) {
                if (!isSelectedVerticalLine[i][j]) {
                    moves.add(new Move(j, i, false));
                }
            }
        }
        return moves;
    }

    public GameBoard copy() {
        GameBoard copy = new GameBoard("Small"); // Khởi tạo với kích thước mặc định tạm thời
        copy.m = this.m;
        copy.n = this.n;
        copy.firstPlayerScore = this.firstPlayerScore;
        copy.secondPlayerScore = this.secondPlayerScore;
        copy.isFirstPlayerTurn = this.isFirstPlayerTurn;

        // Khởi tạo các mảng với kích thước chính xác
        copy.isSelectedHorizontalLine = new boolean[n + 1][m];
        copy.isSelectedVerticalLine = new boolean[n][m + 1];
        copy.isSquareActivated = new boolean[n][m];
        copy.isFirstPlayerScore = new boolean[n][m];

        // Sao chép dữ liệu
        for (int i = 0; i < n + 1; i++) {
            System.arraycopy(this.isSelectedHorizontalLine[i], 0, copy.isSelectedHorizontalLine[i], 0, m);
        }
        for (int i = 0; i < n; i++) {
            System.arraycopy(this.isSelectedVerticalLine[i], 0, copy.isSelectedVerticalLine[i], 0, m + 1);
            System.arraycopy(this.isSquareActivated[i], 0, copy.isSquareActivated[i], 0, m);
            System.arraycopy(this.isFirstPlayerScore[i], 0, copy.isFirstPlayerScore[i], 0, m);
        }

        return copy;
    }

    private void printData(String title, boolean[][] data) {
        System.out.println(title + ":");
        for (boolean[] row : data) {
            for (boolean val : row) {
                System.out.print(val ? "1 " : "0 ");
            }
            System.out.println();
        }
    }

    private List<int[]> checkScoredSquares(int row, int col, boolean isHorizontal) {
        List<int[]> scoredSquares = new ArrayList<>();
        if (isHorizontal) {
            // Kiểm tra ô vuông phía trên (nếu tồn tại)
            if (row > 0 && !isSquareActivated[row - 1][col]) {
                if (isSelectedHorizontalLine[row - 1][col] &&
                        isSelectedHorizontalLine[row][col] &&
                        isSelectedVerticalLine[row - 1][col] &&
                        isSelectedVerticalLine[row - 1][col + 1]) {
                    scoredSquares.add(new int[]{row - 1, col});
                    System.out.println("Hoàn thành ô phía trên: (" + (row - 1) + ", " + col + ")");
                }
            }
            // Kiểm tra ô vuông phía dưới (nếu tồn tại)
            if (row < n && !isSquareActivated[row][col]) {
                if (isSelectedHorizontalLine[row][col] &&
                        isSelectedHorizontalLine[row + 1][col] &&
                        isSelectedVerticalLine[row][col] &&
                        isSelectedVerticalLine[row][col + 1]) {
                    scoredSquares.add(new int[]{row, col});
                    System.out.println("Hoàn thành ô phía dưới: (" + row + ", " + col + ")");
                }
            }
        } else {
            // Kiểm tra ô vuông bên trái (nếu tồn tại)
            if (col > 0 && !isSquareActivated[row][col - 1]) {
                if (isSelectedHorizontalLine[row][col - 1] &&
                        isSelectedHorizontalLine[row + 1][col - 1] &&
                        isSelectedVerticalLine[row][col - 1] &&
                        isSelectedVerticalLine[row][col]) {
                    scoredSquares.add(new int[]{row, col - 1});
                    System.out.println("Hoàn thành ô bên trái: (" + row + ", " + (col - 1) + ")");
                }
            }
            // Kiểm tra ô vuông bên phải (nếu tồn tại)
            if (col < m && !isSquareActivated[row][col]) {
                if (isSelectedHorizontalLine[row][col] &&
                        isSelectedHorizontalLine[row + 1][col] &&
                        isSelectedVerticalLine[row][col] &&
                        isSelectedVerticalLine[row][col + 1]) {
                    scoredSquares.add(new int[]{row, col});
                    System.out.println("Hoàn thành ô bên phải: (" + row + ", " + col + ")");
                }
            }
        }
        return scoredSquares;
    }
    public boolean isGameOver() {
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (!isSquareActivated[i][j]) {
                    return false; // Nếu còn ô vuông chưa được kích hoạt, trò chơi chưa kết thúc
                }
            }
        }
        return true; // Tất cả ô vuông đã được kích hoạt, trò chơi kết thúc
    }
}