import java.util.Scanner;
import java.util.Random;

public class Main {

    //Checking for a draw
    public static boolean gameDraw(String[][] grid){
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (grid[i][j].equals("-")) {
                    return false; //Still empty spaces, not a draw
                }
            }
        }
        return true; //All spaces filled
    }

    public static void gameFull() {
        System.out.println("The board is full - therefore its a draw! Good game!");
    }

    //Printing the grid
    public static void printGrid(String[][] grid) {
        for (String[] row : grid) {
            for (String cell : row) {
                System.out.print(cell + " ");
            }
            System.out.println();
        }
    }

    String[][] grid = new String[3][3];

    public static boolean checkWin(String[][] grid, String playerCharacter) {
        //Checking for 3 in a row
        for (int i = 0; i < 3; i++){
            if (grid[i][0] .equals(playerCharacter) && grid[i][1].equals(playerCharacter)
                    && grid[i][2].equals(playerCharacter)) {
                return true;
            }
        }

        //Checking for 3 in a column
        for (int j = 0; j < 3; j++) {
            if (grid[0][j].equals(playerCharacter) && grid[1][j].equals(playerCharacter)
                    && grid[2][j].equals(playerCharacter)) {
                return true;
            }
        }

        //Checking for diagonals
        if (grid[0][0].equals(playerCharacter) && grid[1][1].equals(playerCharacter)
                && grid[2][2].equals(playerCharacter)) {
            return true;
        }

        if (grid[0][2].equals(playerCharacter) && grid[1][1].equals(playerCharacter)
                && grid[2][0].equals(playerCharacter)) {
            return true;
        }

        return false; //There is no 3 in a row therefore no win
    }


    public static void main(String[] args) {
        //Printing grid
        String[][] grid = {{"-", "-", "-"}, {"-", "-", "-"}, {"-", "-", "-"}};

        //Player character input
        Scanner scanner = new Scanner(System.in);
        System.out.println("Welcome to Tic Tac Toe!");
        System.out.println("Please choose a character - X or O :");
        String playerCharacter = scanner.nextLine();

        String computerCharacter = "";
        if (playerCharacter.equals("X")) {
            computerCharacter = "O";
        } else {
            computerCharacter = "X";
        }

        System.out.println();
        System.out.println("Here is the grid:");

        //Printing grid
        printGrid(grid);

        //Gameplay
        boolean hasWon = false;
        int userInputRow = 0;
        int userInputColumn = 0;

        while (!hasWon) {
            //Player's turn
            do {
                System.out.println("Which row do you want to enter your move? (1-3): ");
                userInputRow = scanner.nextInt() -1; //subtracting 1 because computer counts from 0
                System.out.println("Which column do you want to enter your move? (1-3): ");
                userInputColumn = scanner.nextInt() -1;

                if(!grid[userInputRow][userInputColumn] .equals("-")) { //if it does NOT equal '-', that means space is taken
                    System.out.println("Unfortunately, that space has been taken! Enter a new place!");
                }
            }
            while (!grid[userInputRow][userInputColumn] .equals("-")); //to check again if the cell is empty
            //if it's not empty, loop repeats
            //if it is empty, loop ends and player character inputted

            grid[userInputRow][userInputColumn] = playerCharacter;
            printGrid(grid);

            if (checkWin(grid, playerCharacter)) {
                System.out.println("Congratulations! You won!!");
                break;
            }

            if (gameDraw(grid)) {
                gameFull();
                break;
            }

            Random rand = new Random();
            int computerRow;
            int computerColumn;

            //Computer's turn
            System.out.println("Time for the computer's turn!");
            do {
                computerRow = rand.nextInt(3); // 0, 1, or 2
                computerColumn = rand.nextInt(3);
            } while (!grid[computerRow][computerColumn].equals("-")); //Repeats until empty space found

            grid[computerRow][computerColumn] = computerCharacter;
            System.out.println("The computer placed " + computerCharacter + " at row " + (computerRow+1) + " column " + (computerColumn+1));
            printGrid(grid);

            if (checkWin(grid, computerCharacter)) {
                System.out.println("Oh no! The computer won! Better luck next time!");
                break;
            }

            if (gameDraw(grid)) {
                gameFull();
                break;
            }

        }
    }
}
