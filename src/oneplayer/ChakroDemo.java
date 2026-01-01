package oneplayer;

import java.util.*;

public class ChakroDemo {

    // Returns "X" or "O" if someone won,
    // "Draw" if board is full and no winner,
    // "None" if game should continue.
    public static String checkGameState(String[][] b) {
        String winner = checkWinner(b);
        if (winner != null) return winner;

        for (int r = 0; r < 3; r++) {
            for (int c = 0; c < 3; c++) {
                if (b[r][c] == null || b[r][c].equals("_")) {
                    return "None";
                }
            }
        }
        return "Draw";
    }

    // Returns "X" or "O" if someone won, otherwise null
    public static String checkWinner(String[][] b) {
        // rows
        for (int r = 0; r < 3; r++) {
            String w = lineWinner(b[r][0], b[r][1], b[r][2]);
            if (w != null) return w;
        }

        // cols
        for (int c = 0; c < 3; c++) {
            String w = lineWinner(b[0][c], b[1][c], b[2][c]);
            if (w != null) return w;
        }

        // diagonals
        String w1 = lineWinner(b[0][0], b[1][1], b[2][2]);
        if (w1 != null) return w1;

        return lineWinner(b[0][2], b[1][1], b[2][0]);
    }

    // Returns the symbol if all 3 match and are not empty; otherwise null
    private static String lineWinner(String a, String b, String c) {
        if (a == null || b == null || c == null) return null;
        if (a.equals("_") || b.equals("_") || c.equals("_")) return null;
        return (a.equals(b) && b.equals(c)) ? a : null;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random rng = new Random();

        String[][] board = {
                {"_", "_", "_"},
                {"_", "_", "_"},
                {"_", "_", "_"}
        };

        System.out.println("[+]--------------Welcome to Chakro--------------[+]");
        String userSymbol = askUserSymbol(scanner);     // "X" or "O"
        String aiSymbol = userSymbol.equals("X") ? "O" : "X";

        // X always goes first (standard rule)
        boolean userTurn = userSymbol.equals("X");

        while (true) {
            printBoard(board);

            if (userTurn) {
                String playerName = "";
                userMove(scanner, board, userSymbol, playerName);
            } else {
                aiMoveRandom(rng, board, aiSymbol);
                System.out.println("AI played: " + aiSymbol);
            }

            if (state(board)) break;

            userTurn = !userTurn;
        }
    }

    public static boolean state(String[][] board) {
        String state = checkGameState(board);
        if (!state.equals("None")) {
            printBoard(board);
            if (state.equals("Draw")) {
                System.out.println("Draw!");
            } else {
                System.out.println(state + " is the winner!");
            }
            return true;
        }
        return false;
    }

    private static String askUserSymbol(Scanner scanner) {
        while (true) {
            System.out.print("[+]Choose which one u want to play as ('X' / 'O'): ");
            String opt = scanner.nextLine().trim().toUpperCase();
            if (opt.equals("X") || opt.equals("O")) return opt;
            System.out.println("Invalid choice. Please type X or O.");
        }
    }

    public static void userMove(Scanner scanner, String[][] board, String userSymbol, String playerName) {
        while (true) {
            System.out.print("Enter row and col (example: 01 or 0 1): ");
            String input = scanner.nextLine();

            // Keep only digits so "0 1" becomes "01"
            String digits = input.replaceAll("\\D", "");
            if (digits.length() != 2) {
                System.out.println("Invalid input. Use two digits like 01.");
                continue;
            }

            int r = Character.getNumericValue(digits.charAt(0));
            int c = Character.getNumericValue(digits.charAt(1));

            if (r < 0 || r > 2 || c < 0 || c > 2) {
                System.out.println("Out of range. Row/Col must be 0..2.");
                continue;
            }

            if (!board[r][c].equals("_")) {
                System.out.println("That cell is already taken. Pick another.");
                continue;
            }

            board[r][c] = userSymbol;
            return;
        }
    }

    private static void aiMoveRandom(Random rng, String[][] board, String aiSymbol) {
        List<int[]> empty = new ArrayList<>();
        for (int r = 0; r < 3; r++) {
            for (int c = 0; c < 3; c++) {
                if (board[r][c].equals("_")) empty.add(new int[]{r, c});
            }
        }

        // Should never be empty if game state is checked, but safe anyway
        if (empty.isEmpty()) return;

        int[] pick = empty.get(rng.nextInt(empty.size()));
        board[pick[0]][pick[1]] = aiSymbol;
    }

    public static void printBoard(String[][] board) {
        System.out.println();
        for (int r = 0; r < 3; r++) {
            for (int c = 0; c < 3; c++) {
                System.out.print(board[r][c] + " ");
            }
            System.out.println();
        }
        System.out.println();
    }
}
