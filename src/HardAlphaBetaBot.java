import java.util.ArrayList;
import java.util.List;

public class HardAlphaBetaBot implements BotStrategy {
    private static final long TIME_LIMIT_MS = 2000; // Giới hạn thời gian 2 giây
    private static final int MIN_DEPTH = 2; // Độ sâu tối thiểu
    private static final int MAX_DEPTH = 6; // Độ sâu tối đa

    @Override
    public Move getBestMove(GameBoard board) {
        List<Move> possibleMoves = board.getPossibleMoves();
        if (possibleMoves.isEmpty()) {
            return null;
        }

        // Xác định độ sâu dựa trên số lượng nước đi hợp lệ
        int numMoves = possibleMoves.size();
        int depth = calculateDepth(numMoves);

        int bestScore = Integer.MIN_VALUE;
        Move bestMove = possibleMoves.get(0); // Nước đi mặc định
        int alpha = Integer.MIN_VALUE;
        int beta = Integer.MAX_VALUE;

        long startTime = System.currentTimeMillis();
        GameBoard boardCopy = board.copy();

        // Iterative Deepening
        for (int currentDepth = MIN_DEPTH; currentDepth <= depth; currentDepth++) {
            Move tempBestMove = null;
            int tempBestScore = Integer.MIN_VALUE;

            for (Move move : possibleMoves) {
                // Kiểm tra thời gian
                if (System.currentTimeMillis() - startTime >= TIME_LIMIT_MS) {
                    return bestMove; // Trả về nước đi tốt nhất trong thời gian cho phép
                }

                boolean scored = boardCopy.applyMove(move);
                int score = alphaBeta(boardCopy, currentDepth - 1, alpha, beta, false);
                boardCopy.undoMove(move, scored);

                if (score > tempBestScore) {
                    tempBestScore = score;
                    tempBestMove = move;
                }
                alpha = Math.max(alpha, tempBestScore);
                if (beta <= alpha) {
                    break; // Cắt tỉa
                }
            }

            // Cập nhật nước đi tốt nhất nếu tìm thấy
            if (tempBestMove != null) {
                bestMove = tempBestMove;
                bestScore = tempBestScore;
            }
        }

        return bestMove;
    }

    private int calculateDepth(int numMoves) {
        // Điều chỉnh độ sâu dựa trên số lượng nước đi
        if (numMoves > 50) {
            return MIN_DEPTH; // Nhiều nước đi, giảm độ sâu
        } else if (numMoves > 30) {
            return (MIN_DEPTH + MAX_DEPTH) / 2; // Trung bình
        } else {
            return MAX_DEPTH; // Ít nước đi, tăng độ sâu
        }
    }

    private int alphaBeta(GameBoard board, int depth, int alpha, int beta, boolean maximizingPlayer) {
        if (depth == 0 || board.getPossibleMoves().isEmpty()) {
            return evaluate(board);
        }

        List<Move> possibleMoves = board.getPossibleMoves();
        GameBoard boardCopy = board.copy();

        if (maximizingPlayer) {
            int maxEval = Integer.MIN_VALUE;
            for (Move move : possibleMoves) {
                boolean scored = boardCopy.applyMove(move);
                int eval = alphaBeta(boardCopy, depth - 1, alpha, beta, scored);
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
                boolean scored = boardCopy.applyMove(move);
                int eval = alphaBeta(boardCopy, depth - 1, alpha, beta, !scored);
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
}