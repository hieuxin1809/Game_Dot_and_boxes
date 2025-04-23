import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class MediumAlphaBetaBot implements BotStrategy {
    private static final int MAX_DEPTH = 4; // Độ sâu tìm kiếm tối đa
    @Override
    public Move getBestMove(GameBoard board) {
        List<Move> possibleMoves = board.getPossibleMoves();
        if (possibleMoves.isEmpty()) {
            return null;
        }

        int bestScore = Integer.MIN_VALUE;
        Move bestMove = null;
        int alpha = Integer.MIN_VALUE;
        int beta = Integer.MAX_VALUE;

        // Sao chép trạng thái bảng để không ảnh hưởng đến bảng gốc
        GameBoard boardCopy = board.copy();

        for (Move move : possibleMoves) {
            // Áp dụng nước đi giả lập
            boolean scored = boardCopy.applyMove(move);
            int score = alphaBeta(boardCopy, MAX_DEPTH - 1, alpha, beta, false);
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
        if(Panel.firstPlayerHuman) {
            return board.getSecondPlayerScore() - board.getFirstPlayerScore();
        }
        return board.getFirstPlayerScore() - board.getSecondPlayerScore();
    }
}