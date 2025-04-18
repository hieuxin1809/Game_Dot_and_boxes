import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class GreedyBot implements BotStrategy {
    private Random random = new Random();
    @Override
    public Move getBestMove(GameBoard board) {
        // Bước 1: Kiểm tra xem có nước đi nào có thể ghi điểm ngay lập tức không
        List<Move> possibleMoves = board.getPossibleMoves();
        for (Move move : possibleMoves) {
            GameBoard copy = board.copy();
            if (copy.applyMove(move)) {
                return move; // Trả về nước đi ghi điểm
            }
        }

        // Bước 2: Nếu không có nước đi nào ghi điểm ngay lập tức,
        // tìm các nước an toàn (không để lại ô có 3 cạnh đã chọn)
        List<Move> safeMoves = new ArrayList<>();
        for (Move move : possibleMoves) {
            if (!wouldCreateThreeSidedBox(board, move)) {
                safeMoves.add(move);
            }
        }

        // Nếu có nước đi an toàn, chọn một trong số đó
        if (!safeMoves.isEmpty()) {
            return safeMoves.get(random.nextInt(safeMoves.size()));
        }

        // Bước 3: Nếu không có nước đi an toàn, chọn nước gây hại tối thiểu
        // (ưu tiên ô có ít cạnh được chọn nhất)
        Move bestMove = null;
        int minDanger = Integer.MAX_VALUE;

        for (Move move : possibleMoves) {
            int dangerLevel = calculateDangerLevel(board, move);
            if (dangerLevel < minDanger) {
                minDanger = dangerLevel;
                bestMove = move;
            }
        }

        return bestMove != null ? bestMove : (possibleMoves.isEmpty() ? null : possibleMoves.get(0));

    }

    // Phương thức kiểm tra xem nước đi có tạo ra ô có 3 cạnh đã chọn hay không
    private boolean wouldCreateThreeSidedBox(GameBoard board, Move move) {
        int row = move.getRow();
        int col = move.getCol();
        boolean isHorizontal = move.isHorizontal();
        boolean[][] horLines = board.getHorizontalLines();
        boolean[][] verLines = board.getVerticalLines();
        int m = board.getM();
        int n = board.getN();

        if (isHorizontal) {
            // Kiểm tra ô phía trên
            if (row > 0) {
                int selectedSides = 0;
                if (horLines[row-1][col]) selectedSides++;
                if (verLines[row-1][col]) selectedSides++;
                if (verLines[row-1][col+1]) selectedSides++;
                if (selectedSides == 2) return true;
            }

            // Kiểm tra ô phía dưới
            if (row < n) {
                int selectedSides = 0;
                if (horLines[row+1][col]) selectedSides++;
                if (verLines[row][col]) selectedSides++;
                if (verLines[row][col+1]) selectedSides++;
                if (selectedSides == 2) return true;
            }
        } else {
            // Kiểm tra ô bên trái
            if (col > 0) {
                int selectedSides = 0;
                if (horLines[row][col-1]) selectedSides++;
                if (horLines[row+1][col-1]) selectedSides++;
                if (verLines[row][col-1]) selectedSides++;
                if (selectedSides == 2) return true;
            }

            // Kiểm tra ô bên phải
            if (col < m) {
                int selectedSides = 0;
                if (horLines[row][col]) selectedSides++;
                if (horLines[row+1][col]) selectedSides++;
                if (verLines[row][col+1]) selectedSides++;
                if (selectedSides == 2) return true;
            }
        }

        return false;
    }

    // Tính toán mức độ nguy hiểm của một nước đi
    // (số lượng ô vuông có thể bị hoàn thành bởi đối thủ ở nước sau)
    private int calculateDangerLevel(GameBoard board, Move move) {
        GameBoard copy = board.copy();
        copy.applyMove(move);

        // Đếm số ô có 3 cạnh đã chọn sau khi thực hiện nước đi
        boolean[][] horLines = copy.getHorizontalLines();
        boolean[][] verLines = copy.getVerticalLines();
        int m = copy.getM();
        int n = copy.getN();
        int dangerCount = 0;

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                int selectedSides = 0;

                // Kiểm tra 4 cạnh của mỗi ô
                if (horLines[i][j]) selectedSides++;
                if (horLines[i+1][j]) selectedSides++;
                if (verLines[i][j]) selectedSides++;
                if (verLines[i][j+1]) selectedSides++;

                if (selectedSides == 3) {
                    dangerCount++;
                }
            }
        }

        return dangerCount;
    }
}