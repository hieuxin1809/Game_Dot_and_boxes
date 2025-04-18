//import java.util.List;
//
//public class MediumAlphaBetaBot extends AlphaBetaBot {
//    private static final int MAX_DEPTH = 2;
//
//    @Override
//    public Move getBestMove(GameBoard board) {
//        startTime = System.nanoTime();
//        referenceIsFirstPlayer = false; // Bot là người chơi 2
//
//        List<Move> possibleMoves = board.getPossibleMoves();
//        if (possibleMoves.isEmpty()) {
//            return null;
//        }
//
//        Move bestMove = null;
//        int bestScore = Integer.MIN_VALUE;
//        int alpha = Integer.MIN_VALUE;
//        int beta = Integer.MAX_VALUE;
//
//        GameBoard boardCopy = board.copy();
//        for (Move move : possibleMoves) {
//            boolean scored = boardCopy.applyMove(move);
//            int score = alphaBeta(boardCopy, MAX_DEPTH - 1, alpha, beta, false, false, false);
//            boardCopy.undoMove(move, scored);
//            if (score > bestScore) {
//                bestScore = score;
//                bestMove = move;
//            }
//            alpha = Math.max(alpha, bestScore);
//            if (beta <= alpha) {
//                break;
//            }
//        }
//
//        return bestMove;
//    }
//}