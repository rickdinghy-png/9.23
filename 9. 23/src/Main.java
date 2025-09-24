import java.util.Scanner;
public class Main {
    private char[][] board;
    private char currentPlayer;
    private boolean gameEnded;
    public Main() {
        board = new char[3][3];
        currentPlayer = 'X';
        gameEnded = false;
        initializeBoard();
    }
    public void initializeBoard() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                board[i][j] = '-';
            }}}
    public void displayBoard() {
        System.out.println("\n  0 1 2");
        for (int i = 0; i < 3; i++) {
            System.out.print(i + " ");
            for (int j = 0; j < 3; j++) {
                System.out.print(board[i][j] + " ");
            }
            System.out.println();
        }
        System.out.println();
    }
    public void switchPlayer() {
        currentPlayer = (currentPlayer == 'X') ? 'O' : 'X';
    }
    public boolean makeMove(int row, int col) {
        // Check if the move is valid
        if (row < 0 || row >= 3 || col < 0 || col >= 3) {
            System.out.println("0-2");
            return false;
        }
        if (board[row][col] != '-') {
            System.out.println("not this one");
            return false;
        }
        board[row][col] = currentPlayer;
        return true;
    }
    public boolean checkWin() {
        for (int i = 0; i < 3; i++) {
            if (board[i][0] == currentPlayer && board[i][1] == currentPlayer && board[i][2] == currentPlayer) {
                return true;
            }}
        // Check columns
        for (int j = 0; j < 3; j++) {
            if (board[0][j] == currentPlayer && board[1][j] == currentPlayer && board[2][j] == currentPlayer) {
                return true;
            }}
        if (board[0][0] == currentPlayer && board[1][1] == currentPlayer && board[2][2] == currentPlayer) {
            return true;
        }
        if (board[0][2] == currentPlayer && board[1][1] == currentPlayer && board[2][0] == currentPlayer) {
            return true;
        }
        return false;
    }
    public boolean checkDraw() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (board[i][j] == '-') {
                    return false;
                }}}
        return true;
    }
    public void playGame() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("GAME");
        System.out.println("player 1: X");
        System.out.println("player 2: o");
        System.out.println("move");
        while (!gameEnded) {
            displayBoard();
            System.out.println("player " + currentPlayer + "'s turn.");
            System.out.print("input your move (row column): ");
            try {
                int row = scanner.nextInt();
                int col = scanner.nextInt();
                if (makeMove(row, col)) {
                    if (checkWin()) {
                        displayBoard();
                        System.out.println("player " + currentPlayer + " win");
                        gameEnded = true;
                    } else if (checkDraw()) {
                        displayBoard();
                        System.out.println("no winner");
                        gameEnded = true;
                    } else {
                        switchPlayer();
                    }}
            } catch (Exception e) {
                System.out.println("not like that");
                scanner.nextLine();
            }}
        scanner.close();
    }
    public static void main(String[] args) {
        Main game = new Main();
        game.playGame();
    }}