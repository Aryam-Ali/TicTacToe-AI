
import java.util.Random;

public class AI {

    Logic logic = new Logic();
    Random random = new Random();

    // Evaluates the current board state
    public int evaluateBoard(String[] board) {

        int[] winner = logic.winnerChecker(board);

        if (winner != null) {

            if (board[winner[0]].equals("O"))
                return 10;

            if (board[winner[0]].equals("X"))
                return -10;
        }

        return 0;
    }

    // Checks whether there are available moves
    public boolean hasMoves(String[] board) {

        for (int i = 0; i < 9; i++) {
            if (board[i].equals(""))
                return true;
        }

        return false;
    }

    // Easy difficulty: selects a random available cell
    public int easyMove(String[] board) {

        if (!hasMoves(board))
            return -1;

        int move;

        do {
            move = random.nextInt(9);
        } while (!board[move].equals(""));

        return move;
    }

    // Medium difficulty: attempts to win or block the opponent
    public int mediumMove(String[] board) {

        // Check if the AI can win
        for (int i = 0; i < 9; i++) {

            if (board[i].equals("")) {

                board[i] = "O";

                if (evaluateBoard(board) == 10) {
                    board[i] = "";
                    return i;
                }

                board[i] = "";
            }
        }

        // Check if the human can win and block them
        for (int i = 0; i < 9; i++) {

            if (board[i].equals("")) {

                board[i] = "X";

                if (evaluateBoard(board) == -10) {
                    board[i] = "";
                    return i;
                }

                board[i] = "";
            }
        }

        // Otherwise, select a random move
        return easyMove(board);
    }

    // Minimax algorithm with Alpha-Beta Pruning
    public int minimax(String[] board, boolean isMax,
                       int alpha, int beta) {

        int score = evaluateBoard(board);

        // Check terminal states
        if (score == 10 || score == -10)
            return score;

        if (!hasMoves(board))
            return 0;

        // Maximizing player (AI)
        if (isMax) {

            int best = Integer.MIN_VALUE;

            for (int i = 0; i < 9; i++) {

                if (board[i].equals("")) {

                    board[i] = "O";

                    best = Math.max(best,
                            minimax(board, false, alpha, beta));

                    board[i] = "";

                    alpha = Math.max(alpha, best);

                    if (alpha >= beta)
                        break;
                }
            }

            return best;
        }

        // Minimizing player (Human)
        else {

            int best = Integer.MAX_VALUE;

            for (int i = 0; i < 9; i++) {

                if (board[i].equals("")) {

                    board[i] = "X";

                    best = Math.min(best,
                            minimax(board, true, alpha, beta));

                    board[i] = "";

                    beta = Math.min(beta, best);

                    if (alpha >= beta)
                        break;
                }
            }

            return best;
        }
    }

    // Hard difficulty: selects the optimal move using Minimax
    public int chooseMove(String[] board) {

        int bestScore = Integer.MIN_VALUE;
        int bestMove = -1;

        for (int i = 0; i < 9; i++) {

            if (board[i].equals("")) {

                board[i] = "O";

                int score = minimax(board, false,
                        Integer.MIN_VALUE, Integer.MAX_VALUE);

                board[i] = "";

                if (score > bestScore) {

                    bestScore = score;
                    bestMove = i;
                }
            }
        }

        return bestMove;
    }

    // Selects a move based on the chosen difficulty
    public int selectMove(String[] board, String difficulty) {

        switch (difficulty) {

            case "Easy":
                return easyMove(board);

            case "Medium":
                return mediumMove(board);

            case "Hard":
                return chooseMove(board);

            default:
                return chooseMove(board);
        }
    }
}
