//import java.util.ArrayList;
//import java.util.Arrays;
//import java.util.List;
//
//public class BoardState {
//    public int m, n;
//    public boolean[][] horizontalLines;
//    public boolean[][] verticalLines;
//    public boolean[][] activatedSquares;
//    public boolean isFirstPlayer;
//    public int firstPlayerScore;
//    public int secondPlayerScore;
//
//    public BoardState(){}
//
//    // copy constructor
//    public BoardState(BoardState other) {
//        // deep copy
//        horizontalLines = deepCopy(other.horizontalLines);
//        verticalLines = deepCopy(other.verticalLines);
//        activatedSquares = deepCopy(other.activatedSquares);
//        isFirstPlayer = other.isFirstPlayer;
//        firstPlayerScore = other.firstPlayerScore;
//        secondPlayerScore = other.secondPlayerScore;
//    }
//
//    @Override
//    public String toString() {
//        return "BoardState{" +
//                "m=" + m +
//                ", n=" + n +
//                ", horizontalLines=" + Arrays.toString(horizontalLines) +
//                ", verticalLines=" + Arrays.toString(verticalLines) +
//                ", activatedSquares=" + Arrays.toString(activatedSquares) +
//                ", isFirstPlayer=" + isFirstPlayer +
//                ", firstPlayerScore=" + firstPlayerScore +
//                ", secondPlayerScore=" + secondPlayerScore +
//                '}';
//    }
//
//    // deep copy tiện ích
//    private static boolean[][] deepCopy(boolean[][] original) {
//        boolean[][] copy = new boolean[original.length][];
//        for (int i = 0; i < original.length; i++) {
//            copy[i] = Arrays.copyOf(original[i], original[i].length);
//        }
//        return copy;
//    }
//
//    // Trả về danh sách các nước đi có thể
//    public List<Move> getPossibleMoves() {
//        List<Move> moves = new ArrayList<>();
//        // ngang
//        for (int i = 0; i < horizontalLines.length; i++) {
//            for (int j = 0; j < horizontalLines[0].length; j++) {
//                if (!horizontalLines[i][j]) moves.add(new Move(i, j, true));
//            }
//        }
//        // dọc
//        for (int i = 0; i < verticalLines.length; i++) {
//            for (int j = 0; j < verticalLines[0].length; j++) {
//                if (!verticalLines[i][j]) moves.add(new Move(i, j, false));
//            }
//        }
//        return moves;
//    }
//
//    // Thực hiện nước đi và trả về bản sao trạng thái mới
//    public BoardState applyMove(Move move) {
//        BoardState newState = new BoardState(this);
//        if (move.isHorizontal) {
//            newState.horizontalLines[move.row][move.col] = true;
//        } else {
//            newState.verticalLines[move.row][move.col] = true;
//        }
//
//        // kiểm tra điểm
//        boolean scored = newState.updateScore(move);
//        if (!scored) newState.isFirstPlayer = !newState.isFirstPlayer;
//
//        return newState;
//    }
//
//    // cập nhật điểm sau khi đi
//    private boolean updateScore(Move move) {
//        for(int i = 0; i < n; i++) {
//            for(int j = 0; j < m; j++) {
//                if(horizontalLines[i+1][j]&&horizontalLines[i][j]
//                        &&verticalLines[i][j+1]&&verticalLines[i][j]){
//                    if(!activatedSquares[i][j]){
//                        activatedSquares[i][j] = true;
//                        return true;
//                    }
//                }
//            }
//        }
//        return false;
//    }
//    public static BoardState fromGamePanel(GamePanel gamePanel, boolean isFirstPlayer) {
//        BoardState state = new BoardState();
//
//        // Copy m và n
//        state.m = gamePanel.getM();
//        state.n = gamePanel.getN();
//
//        // Sao chép trạng thái các đường kẻ
//        state.horizontalLines = deepCopy(GamePanel.isSelectedHorizontalLine);
//        state.verticalLines = deepCopy(GamePanel.isSelectedVerticalLine);
//
//        // Sao chép trạng thái ô đã hoàn thành
//        state.activatedSquares = deepCopy(gamePanel.getIsSquareActived());
//
//        // Lượt chơi hiện tại
//        state.isFirstPlayer = isFirstPlayer;
//
//        // Điểm hiện tại
//        state.firstPlayerScore = Panel.firstPlayerScore;
//        state.secondPlayerScore = Panel.secondPlayerScore;
//
//        System.out.println(state.toString());
//        System.out.println(gamePanel.toString());
//
//        return state;
//    }
//
//}
