import java.util.Scanner;

public class TicTacToe {
    private static final char EMPTY = ' ';
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("Welcome to Tic Tac Toe!");
        while (true) {
            System.out.println("Choose mode: 1) Two players  2) Play vs Computer");
            int mode = readIntInRange(1, 2);

            if (mode == 1) {
                playTwoPlayers();
            } else {
                playVsComputer();
            }

            System.out.println("Play again? (y/n)");
            String again = scanner.next();
            if (!again.equalsIgnoreCase("y")) {
                System.out.println("Goodbye!");
                break;
            }
        }
    }

    private static void playTwoPlayers() {
        char[] board = new char[9];
        for (int i = 0; i < 9; i++) board[i] = EMPTY;
        char current = 'X';

        while (true) {
            printBoard(board);
            System.out.println("Player " + current + ", enter your move (1-9):");
            int move = readMove(board) - 1;
            board[move] = current;

            if (hasWon(board, current)) {
                printBoard(board);
                System.out.println("Player " + current + " wins!");
                return;
            }
            if (isFull(board)) {
                printBoard(board);
                System.out.println("It's a draw!");
                return;
            }
            current = (current == 'X') ? 'O' : 'X';
        }
    }

    private static void playVsComputer() {
        char[] board = new char[9];
        for (int i = 0; i < 9; i++) board[i] = EMPTY;

        System.out.println("Do you want to be X or O? (X goes first)");
        char human = readSymbol();
        char ai = (human == 'X') ? 'O' : 'X';
        char current = 'X';

        while (true) {
            printBoard(board);
            if (current == human) {
                System.out.println("Your turn (" + human + "). Enter move (1-9):");
                int move = readMove(board) - 1;
                board[move] = human;
            } else {
                System.out.println("Computer's turn (" + ai + ")...");
                int move = findBestMove(board, ai, human);
                board[move] = ai;
            }

            if (hasWon(board, current)) {
                printBoard(board);
                if (current == human) System.out.println("You win! 🎉");
                else System.out.println("Computer wins. 🤖");
                return;
            }
            if (isFull(board)) {
                printBoard(board);
                System.out.println("It's a draw!");
                return;
            }
            current = (current == 'X') ? 'O' : 'X';
        }
    }

    private static int readIntInRange(int min, int max) {
        while (true) {
            if (scanner.hasNextInt()) {
                int v = scanner.nextInt();
                if (v >= min && v <= max) return v;
            } else {
                scanner.next();
            }
            System.out.println("Please enter a number between " + min + " and " + max + ":");
        }
    }

    private static char readSymbol() {
        while (true) {
            String s = scanner.next();
            if (s.length() > 0) {
                char c = Character.toUpperCase(s.charAt(0));
                if (c == 'X' || c == 'O') return c;
            }
            System.out.println("Please enter X or O:");
        }
    }

    private static int readMove(char[] board) {
        while (true) {
            int m = readIntInRange(1, 9);
            if (board[m - 1] == EMPTY) return m;
            System.out.println("Cell already taken, choose another (1-9):");
        }
    }

    private static void printBoard(char[] b) {
        System.out.println();
        for (int i = 0; i < 9; i++) {
            char c = (b[i] == EMPTY) ? (char)('1' + i) : b[i];
            System.out.print(" " + c + " ");
            if (i % 3 != 2) System.out.print("|");
            if (i % 3 == 2 && i != 8) System.out.println("\n---+---+---");
        }
        System.out.println("\n");
    }

    private static boolean hasWon(char[] b, char player) {
        int[][] wins = {
            {0,1,2},{3,4,5},{6,7,8},
            {0,3,6},{1,4,7},{2,5,8},
            {0,4,8},{2,4,6}
        };
        for (int[] w : wins) {
            if (b[w[0]] == player && b[w[1]] == player && b[w[2]] == player) return true;
        }
        return false;
    }

    private static boolean isFull(char[] b) {
        for (char c : b) if (c == EMPTY) return false;
        return true;
    }

    // Minimax for perfect play
    private static int findBestMove(char[] board, char aiPlayer, char humanPlayer) {
        int bestVal = Integer.MIN_VALUE;
        int bestMove = -1;
        for (int i = 0; i < 9; i++) {
            if (board[i] == EMPTY) {
                board[i] = aiPlayer;
                int moveVal = minimax(board, 0, false, aiPlayer, humanPlayer);
                board[i] = EMPTY;
                if (moveVal > bestVal) {
                    bestVal = moveVal;
                    bestMove = i;
                }
            }
        }
        return bestMove;
    }

    private static int minimax(char[] board, int depth, boolean isMax, char aiPlayer, char humanPlayer) {
        if (hasWon(board, aiPlayer)) return 10 - depth;
        if (hasWon(board, humanPlayer)) return depth - 10;
        if (isFull(board)) return 0;

        if (isMax) {
            int best = Integer.MIN_VALUE;
            for (int i = 0; i < 9; i++) {
                if (board[i] == EMPTY) {
                    board[i] = aiPlayer;
                    best = Math.max(best, minimax(board, depth + 1, false, aiPlayer, humanPlayer));
                    board[i] = EMPTY;
                }
            }
            return best;
        } else {
            int best = Integer.MAX_VALUE;
            for (int i = 0; i < 9; i++) {
                if (board[i] == EMPTY) {
                    board[i] = humanPlayer;
                    best = Math.min(best, minimax(board, depth + 1, true, aiPlayer, humanPlayer));
                    board[i] = EMPTY;
                }
            }
            return best;
        }
    }
}
