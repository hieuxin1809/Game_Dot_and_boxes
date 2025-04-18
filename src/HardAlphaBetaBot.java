//import java.util.ArrayList;
//import java.util.List;
//
//public class HardAlphaBetaBot extends AlphaBetaBot {
//    private int maxDepth = 2;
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
//        List<Pair> sortedMoves = new ArrayList<>();
//        GameBoard boardCopy = board.copy();
//        for (Move move : possibleMoves) {
//            boolean scored = boardCopy.applyMove(move);
//            int score = heuristic(boardCopy, false);
//            sortedMoves.add(new Pair(move, score));
//            boardCopy.undoMove(move, scored);
//        }
//        sortedMoves.sort((p1, p2) -> Integer.compare(p2.getUtility(), p1.getUtility()));
//
//        while (maxDepth <= possibleMoves.size() && (System.nanoTime() - startTime) < moveTime) {
//            bestScore = Integer.MIN_VALUE;
//            alpha = Integer.MIN_VALUE;
//            beta = Integer.MAX_VALUE;
//
//            boardCopy = board.copy();
//            for (Pair pair : sortedMoves) {
//                Move move = pair.getMove();
//                boolean scored = boardCopy.applyMove(move);
//                int score = alphaBeta(boardCopy, maxDepth - 1, alpha, beta, false, false, true);
//                boardCopy.undoMove(move, scored);
//                if (score > bestScore) {
//                    bestScore = score;
//                    bestMove = move;
//                }
//                alpha = Math.max(alpha, bestScore);
//                if (beta <= alpha) {
//                    break;
//                }
//            }
//
//            maxDepth++;
//            if ((System.nanoTime() - startTime) >= moveTime) {
//                break;
//            }
//        }
//
//        return bestMove;
//    }
//}