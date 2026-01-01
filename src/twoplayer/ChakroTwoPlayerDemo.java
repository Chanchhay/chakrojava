package twoplayer;

import java.util.Scanner;

import static oneplayer.ChakroDemo.*;

public class ChakroTwoPlayerDemo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String[][] board = {
                {"_", "_", "_"},
                {"_", "_", "_"},
                {"_", "_", "_"}
        };

        String currentSymbol = "X"; // Player 1 = X, Player 2 = O

        while (true) {
            printBoard(board);

            String playerName = currentSymbol.equals("X") ? "Player 1 (X)" : "Player 2 (O)";
            userMove(scanner, board, currentSymbol, playerName);

            if (state(board)) break;

            // switch turn
            currentSymbol = currentSymbol.equals("X") ? "O" : "X";
        }
    }
}
