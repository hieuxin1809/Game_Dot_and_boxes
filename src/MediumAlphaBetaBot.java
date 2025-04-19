import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class MediumAlphaBetaBot implements BotStrategy {
    private static final int MAX_DEPTH = 4;

    @Override
    public Move getBestMove(GameBoard board) {
        List<Move> possibleMoves = board.getPossibleMoves();
        if (possibleMoves.isEmpty()) {
            return null;
        }

        List<Move> sortedMoves = sortMoves(board, possibleMoves);

        int bestScore = Integer.MIN_VALUE;
        Move bestMove = null;
        int alpha = Integer.MIN_VALUE;
        int beta = Integer.MAX_VALUE;

        GameBoard boardCopy = board.copy();

        for (Move move : sortedMoves) {
            boolean scored = boardCopy.applyMove(move);
            int score = alphaBeta(boardCopy, MAX_DEPTH - 1, alpha, beta, false);
            boardCopy.undoMove(move, scored);

            if (score > bestScore) {
                bestScore = score;
                bestMove = move;
                alpha = Math.max(alpha, bestScore);
                if (beta <= alpha) {
                    break;
                }
            }
        }
            return bestMove;
    }

    private int alphaBeta (GameBoard board,int depth, int alpha, int beta, boolean maximizingPlayer){
        if (depth == 0 || board.getPossibleMoves().isEmpty()) {
            return evaluate(board);
        }

        List<Move> possibleMoves = sortMoves(board, board.getPossibleMoves());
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

    private List<Move> sortMoves (GameBoard board, List < Move > moves){
        List<MoveScore> moveScores = new ArrayList<>();
        GameBoard boardCopy = board.copy();

        for (Move move : moves) {
            boolean scored = boardCopy.applyMove(move);
            int score = scored ? 10 : 0; // Chỉ ưu tiên nước đi hoàn thành ô
            moveScores.add(new MoveScore(move, score));
            boardCopy.undoMove(move, scored);
        }

        moveScores.sort(Comparator.comparingInt(ms -> -ms.score));
        List<Move> sortedMoves = new ArrayList<>();
        for (MoveScore ms : moveScores) {
            sortedMoves.add(ms.move);
        }
        return sortedMoves;
    }

    private static class MoveScore {
        Move move;
        int score;

        MoveScore(Move move, int score) {
            this.move = move;
            this.score = score;
        }
    }

    private int evaluate (GameBoard board){
        return board.getSecondPlayerScore() - board.getFirstPlayerScore();
    }
}