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
        } else {
            toggleTurn(); // Chuyển lượt nếu không ghi điểm
        }

        return scored;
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
}