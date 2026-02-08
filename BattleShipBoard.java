package battleShipGame;

import java.util.Scanner; 
public class BattleShipBoard {

	    static char[][] board = new char[20][20];

	    public static void createBoard() {
	        for (int r = 0; r < 20; r++) {
	            for (int c = 0; c < 20; c++) {
	                board[r][c] = '0';
	            }
	        }
	    }

	    public static boolean placeShip(int row, int col, int len, char dir) {
	        if (dir == 'H') {
	            if (col + len > 20) return false;
	            for (int c = col; c < col + len; c++) {
	                if (board[row][c] == '-') return false;
	            }
	            for (int c = col; c < col + len; c++) {
	                board[row][c] = '-';
	            }
	        } else if (dir == 'V') {
	            if (row + len > 20) return false;
	            for (int r = row; r < row + len; r++) {
	                if (board[r][col] == '-') return false;
	            }
	            for (int r = row; r < row + len; r++) {
	                board[r][col] = '-';
	            }
	        } else {
	            return false;
	        }
	        return true;
	    }

	    public static void printBoard() {
	        for (int r = 0; r < 20; r++) {
	            for (int c = 0; c < 20; c++) {
	                System.out.print(board[r][c]);
	            }
	            System.out.println();
	        }
	    }

	    public static void fire(int row, int col) {
	        if (row < 0 || row >= 20 || col < 0 || col >= 20) return;
	        if (board[row][col] == '-') board[row][col] = 'X';
	        else if (board[row][col] == '0') board[row][col] = '?';
	    }

	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);

	        createBoard();
	        placeShip(0, 0, 5, 'H');
	        placeShip(2, 5, 4, 'V');
	        placeShip(10, 10, 3, 'H');
	        placeShip(5, 15, 2, 'V');
	        placeShip(15, 0, 3, 'H');

	        printBoard();

	        System.out.print("Enter row (0-19): ");
	        int r = sc.nextInt();
	        System.out.print("Enter col (0-19): ");
	        int c = sc.nextInt();

	        fire(r, c);
	        System.out.println();
	        printBoard();

	        sc.close();
	    }
	}