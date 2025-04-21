import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class HardAlphaBetaBot implements BotStrategy {
    private static final int MAX_DEPTH = 8;
    private static final long TIME_LIMIT_MS = 1000; // Giới hạn 1 giây
    private boolean timeExceeded;

    @Override
    public Move getBestMove(GameBoard board) {
        List<Move> possibleMoves = board.getPossibleMoves();
        if (possibleMoves.isEmpty()) {
            return null;
        }

        Move bestMove = null;
        int bestScore = Integer.MIN_VALUE;
        timeExceeded = false;
        long startTime = System.nanoTime();

        // Iterative Deepening: Tìm kiếm từ độ sâu 1 đến MAX_DEPTH
        for (int depth = 1; depth <= MAX_DEPTH; depth++) {
            int alpha = Integer.MIN_VALUE;
            int beta = Integer.MAX_VALUE;
            Move currentBestMove = null;
            int currentBestScore = Integer.MIN_VALUE;

            List<Move> sortedMoves = sortMoves(board, possibleMoves);
            GameBoard boardCopy = board.copy();

            for (Move move : sortedMoves) {
                // Kiểm tra thời gian
                if ((System.nanoTime() - startTime) / 1_000_000 > TIME_LIMIT_MS) {
                    timeExceeded = true;
                    break;
                }

                boolean scored = boardCopy.applyMove(move);
                int score = alphaBeta(boardCopy, depth - 1, alpha, beta, false, startTime);
                boardCopy.undoMove(move, scored);

                if (score > currentBestScore) {
                    currentBestScore = score;
                    currentBestMove = move;
                }
                alpha = Math.max(alpha, currentBestScore);
                if (beta <= alpha) {
                    break;
                }
            }

            // Cập nhật nước đi tốt nhất nếu hoàn thành độ sâu
            if (!timeExceeded) {
                bestMove = currentBestMove;
                bestScore = currentBestScore;
            } else {
                break; // Thoát nếu vượt quá thời gian
            }
        }

        return bestMove != null ? bestMove : possibleMoves.get(0); // Dự phòng: chọn nước đi đầu tiên nếu không tìm được
    }

    private int alphaBeta(GameBoard board, int depth, int alpha, int beta, boolean maximizingPlayer, long startTime) {
        if (timeExceeded || (System.nanoTime() - startTime) / 1_000_000 > TIME_LIMIT_MS) {
            timeExceeded = true;
            return 0; // Giá trị không ảnh hưởng đến kết quả
        }

        if (depth == 0 || board.getPossibleMoves().isEmpty()) {
            return evaluate(board);
        }

        List<Move> possibleMoves = sortMoves(board, board.getPossibleMoves());
        GameBoard boardCopy = board.copy();

        if (maximizingPlayer) {
            int maxEval = Integer.MIN_VALUE;
            for (Move move : possibleMoves) {
                boolean scored = boardCopy.applyMove(move);
                int eval = alphaBeta(boardCopy, depth - 1, alpha, beta, scored, startTime);
                boardCopy.undoMove(move, scored);
                if (timeExceeded) break;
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
                int eval = alphaBeta(boardCopy, depth - 1, alpha, beta, !scored, startTime);
                boardCopy.undoMove(move, scored);
                if (timeExceeded) break;
                minEval = Math.min(minEval, eval);
                beta = Math.min(beta, minEval);
                if (beta <= alpha) {
                    break;
                }
            }
            return minEval;
        }
    }

    private List<Move> sortMoves(GameBoard board, List<Move> moves) {
        List<MoveScore> moveScores = new ArrayList<>();
        GameBoard boardCopy = board.copy();

        for (Move move : moves) {
            boolean scored = boardCopy.applyMove(move);
            int score = 0;
            if (scored) {
                score += 10;
            } else {
                int thirdSideCount = countThirdSideSquares(boardCopy, move);
                score -= thirdSideCount * 5;
            }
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

    private int evaluate(GameBoard board) {
        int score = board.getSecondPlayerScore() - board.getFirstPlayerScore();
        score += calculateChainBonus(board);
        score -= calculateThirdSidePenalty(board);
        score += calculateControlBonus(board);
        return score;
    }

    private int calculateChainBonus(GameBoard board) {
        int bonus = 0;
        boolean[][] isSquareActivated = board.getActivatedSquares();
        boolean[][] isFirstPlayerScore = board.getFirstPlayerScores();
        int m = board.getM();
        int n = board.getN();

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (isSquareActivated[i][j] && !isFirstPlayerScore[i][j]) {
                    if (i > 0 && isSquareActivated[i - 1][j] && !isFirstPlayerScore[i - 1][j]) {
                        bonus += 5;
                    }
                    if (j > 0 && isSquareActivated[i][j - 1] && !isFirstPlayerScore[i][j - 1]) {
                        bonus += 5;
                    }
                }
            }
        }
        return bonus;
    }

    private int calculateThirdSidePenalty(GameBoard board) {
        int penalty = 0;
        int m = board.getM();
        int n = board.getN();
        boolean[][] hLines = board.getHorizontalLines();
        boolean[][] vLines = board.getVerticalLines();
        boolean[][] isSquareActivated = board.getActivatedSquares();

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (!isSquareActivated[i][j]) {
                    int sides = 0;
                    if (hLines[i][j]) sides++;
                    if (hLines[i + 1][j]) sides++;
                    if (vLines[i][j]) sides++;
                    if (vLines[i][j + 1]) sides++;
                    if (sides == 3) {
                        penalty += 8;
                    }
                }
            }
        }
        return penalty;
    }

    private int calculateControlBonus(GameBoard board) {
        int bonus = 0;
        int m = board.getM();
        int n = board.getN();
        boolean[][] hLines = board.getHorizontalLines();
        boolean[][] vLines = board.getVerticalLines();
        boolean[][] isSquareActivated = board.getActivatedSquares();

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (!isSquareActivated[i][j]) {
                    int sides = 0;
                    if (hLines[i][j]) sides++;
                    if (hLines[i + 1][j]) sides++;
                    if (vLines[i][j]) sides++;
                    if (vLines[i][j + 1]) sides++;
                    if (sides == 2) {
                        bonus += 3;
                    }
                }
            }
        }
        return bonus;
    }

    private int countThirdSideSquares(GameBoard board, Move move) {
        int count = 0;
        int m = board.getM();
        int n = board.getN();
        boolean[][] hLines = board.getHorizontalLines();
        boolean[][] vLines = board.getVerticalLines();
        boolean[][] isSquareActivated = board.getActivatedSquares();

        int row = move.getRow();
        int col = move.getCol();
        boolean isHorizontal = move.isHorizontal();

        if (isHorizontal) {
            if (row > 0 && !isSquareActivated[row - 1][col]) {
                int sides = 0;
                if (hLines[row - 1][col]) sides++;
                if (hLines[row][col]) sides++;
                if (vLines[row - 1][col]) sides++;
                if (vLines[row - 1][col + 1]) sides++;
                if (sides == 3) count++;
            }
            if (row < n && !isSquareActivated[row][col]) {
                int sides = 0;
                if (hLines[row][col]) sides++;
                if (hLines[row + 1][col]) sides++;
                if (vLines[row][col]) sides++;
                if (vLines[row][col + 1]) sides++;
                if (sides == 3) count++;
            }
        } else {
            if (col > 0 && !isSquareActivated[row][col - 1]) {
                int sides = 0;
                if (hLines[row][col - 1]) sides++;
                if (hLines[row + 1][col - 1]) sides++;
                if (vLines[row][col - 1]) sides++;
                if (vLines[row][col]) sides++;
                if (sides == 3) count++;
            }
            if (col < m && !isSquareActivated[row][col]) {
                int sides = 0;
                if (hLines[row][col]) sides++;
                if (hLines[row + 1][col]) sides++;
                if (vLines[row][col]) sides++;
                if (vLines[row][col + 1]) sides++;
                if (sides == 3) count++;
            }
        }
        return count;
    }
}