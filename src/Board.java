public class Board {
    private Square[][] grid;

    public Board() {
        grid = new Square[3][3];
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                grid[i][j] = new Square();
            }
        }
    }

    public boolean makeMove(int row, int col, char symbol) {
        if (grid[row][col].isEmpty()) {
            grid[row][col].setValue(symbol);
            return true;
        }
        return false;
    }

    public boolean checkWin() {
        // Checks the rows to see if a win happened
        for (int i = 0; i < 3; i++) {
            if (grid[i][0].getValue() != ' ' &&
                    grid[i][0].getValue() == grid[i][1].getValue() &&
                    grid[i][1].getValue() == grid[i][2].getValue()) {
                return true;
            }
        }

        // Check the columns to see if it's right
        for (int j = 0; j < 3; j++) {
            if (grid[0][j].getValue() != ' ' &&
                    grid[0][j].getValue() == grid[1][j].getValue() &&
                    grid[1][j].getValue() == grid[2][j].getValue()) {
                return true;
            }
        }

        // Check diagonals of the board either left or right or etc
        if (grid[0][0].getValue() != ' ' &&
                grid[0][0].getValue() == grid[1][1].getValue() &&
                grid[1][1].getValue() == grid[2][2].getValue()) {
            return true;
        }

        if (grid[0][2].getValue() != ' ' &&
                grid[0][2].getValue() == grid[1][1].getValue() &&
                grid[1][1].getValue() == grid[2][0].getValue()) {
            return true;
        }

        return false;
    }

    public boolean isFull() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (grid[i][j].isEmpty()) {
                    return false;
                }
            }
        }
        return true;
    }

    public void resetBoard() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                grid[i][j].setValue(' ');
            }
        }
    }
}
