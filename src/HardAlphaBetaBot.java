import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class HardAlphaBetaBot implements BotStrategy {
    private static final long TIME_LIMIT = 2000; // Giới hạn thời gian 2 giây (2000ms)
    private static final int MIN_DEPTH = 4; // Độ sâu tối thiểu
    private static final int MAX_DEPTH = 6; // Độ sâu tối đa

    @Override
    public Move getBestMove(GameBoard board) {
        List<Move> possibleMoves = board.getPossibleMoves();
        if (possibleMoves.isEmpty()) {
            return null;
        }

        // Xác định độ sâu dựa trên số lượng nước đi hợp lệ
        int moveCount = possibleMoves.size();
        int depth = calculateDynamicDepth(moveCount);

        long startTime = System.currentTimeMillis();
        int bestScore = Integer.MIN_VALUE;
        Move bestMove = possibleMoves.get(0); // Nước đi mặc định nếu hết thời gian
        int alpha = Integer.MIN_VALUE;
        int beta = Integer.MAX_VALUE;

        // Sao chép trạng thái bảng
        GameBoard boardCopy = board.copy();

        for (Move move : possibleMoves) {
            // Kiểm tra thời gian
            if (System.currentTimeMillis() - startTime >= TIME_LIMIT) {
                break; // Hết thời gian, trả về nước đi tốt nhất hiện tại
            }

            // Áp dụng nước đi giả lập
            boolean scored = boardCopy.applyMove(move);
            int score = alphaBeta(boardCopy, depth - 1, alpha, beta, false, startTime);
            // Hoàn tác nước đi
            boardCopy.undoMove(move, scored);

            if (score > bestScore) {
                bestScore = score;
                bestMove = move;
            }
            alpha = Math.max(alpha, bestScore);
            if (beta <= alpha) {
                break; // Cắt tỉa
            }
        }

        return bestMove;
    }

    private int alphaBeta(GameBoard board, int depth, int alpha, int beta, boolean maximizingPlayer, long startTime) {
        // Kiểm tra thời gian
        if (System.currentTimeMillis() - startTime >= TIME_LIMIT) {
            return evaluate(board); // Trả về đánh giá hiện tại nếu hết thời gian
        }

        if (depth == 0 || board.getPossibleMoves().isEmpty()) {
            return evaluate(board);
        }

        List<Move> possibleMoves = board.getPossibleMoves();
        GameBoard boardCopy = board.copy();

        if (maximizingPlayer) {
            int maxEval = Integer.MIN_VALUE;
            for (Move move : possibleMoves) {
                if (System.currentTimeMillis() - startTime >= TIME_LIMIT) {
                    return maxEval == Integer.MIN_VALUE ? evaluate(board) : maxEval;
                }
                boolean scored = boardCopy.applyMove(move);
                int eval = alphaBeta(boardCopy, depth - 1, alpha, beta, scored, startTime);
                boardCopy.undoMove(move, scored);
                maxEval = Math.max(maxEval, eval);
                alpha = Math.max(alpha, maxEval);
                if (beta <= alpha) {
                    break;
                }
            }
            return maxEval;
        } else {
            int minEval = Integer.MAX_VALUE;
            for (Move move : possibleMoves) {
                if (System.currentTimeMillis() - startTime >= TIME_LIMIT) {
                    return minEval == Integer.MAX_VALUE ? evaluate(board) : minEval;
                }
                boolean scored = boardCopy.applyMove(move);
                int eval = alphaBeta(boardCopy, depth - 1, alpha, beta, !scored, startTime);
                boardCopy.undoMove(move, scored);
                minEval = Math.min(minEval, eval);
                beta = Math.min(beta, minEval);
                if (beta <= alpha) {
                    break;
                }
            }
            return minEval;
        }
    }

    private int evaluate(GameBoard board) {
        // Hàm đánh giá đơn giản: hiệu số điểm
        return board.getSecondPlayerScore() - board.getFirstPlayerScore();
    }

    private int calculateDynamicDepth(int moveCount) {
        // Điều chỉnh độ sâu dựa trên số lượng nước đi hợp lệ
        if (moveCount > 50) {
            return MIN_DEPTH; // Nhiều nước đi, giảm độ sâu
        } else {
            return MAX_DEPTH; // Ít nước đi, tăng độ sâu
        }
    }
}