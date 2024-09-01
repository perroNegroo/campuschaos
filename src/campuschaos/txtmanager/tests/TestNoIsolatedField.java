package campuschaos.txtmanager.tests;

import java.util.Set;

/**
 * Tests for isolated fields in a matrix.
 * @author uktup
 */
public class TestNoIsolatedField implements Test {
    private static final Set<String> PERMITTED_CHARACTERS = Set.of(
            "a", "b", "c", "d", "e", "g", "h", "i", "j", "k", "l", "m", "n", "q", "r", "s", "u", "v", "w", "x", "y"
    );
    private static final Set<String> RESTRICTED_CHARACTERS = Set.of(
            "f", "o", "p", "t", "z"
    );

    @Override
    public boolean test(String[][] matrix) {
        return checkNeighbors(matrix);
    }

    private static boolean checkNeighbors(String[][] matrix) {
        int rows = matrix.length;
        int cols = matrix[0].length;

        // Iterate over each cell in the matrix
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                String cell = matrix[i][j];
                int neighbors = countNeighbors(matrix, i, j);

                // Check conditions based on the cell's value
                if (cell.equalsIgnoreCase("O") || cell.equalsIgnoreCase("P")) {
                    if (neighbors < 2) {
                        return false;
                    }
                } else if (PERMITTED_CHARACTERS.contains(cell) || cell.equals("T") || cell.equals("Z")) {
                    if (neighbors < 1) {
                        return false;
                    }
                } else if (!cell.equals(" ")) { // Check for isolated cells
                    if (neighbors == 0) {
                        return false;
                    }
                }
            }
        }

        return true; // All cells meet the required conditions
    }

    // Method to count the number of non-empty neighbors for a given cell
    private static int countNeighbors(String[][] matrix, int row, int col) {
        int count = 0;
        int rows = matrix.length;
        int cols = matrix[0].length;

        // Check the 8 possible neighbors
        int[] rowOffsets = {-1, -1, -1, 0, 0, 1, 1, 1};
        int[] colOffsets = {-1, 0, 1, -1, 1, -1, 0, 1};

        for (int k = 0; k < 8; k++) {
            int newRow = row + rowOffsets[k];
            int newCol = col + colOffsets[k];

            // Ensure the neighbor is within bounds and not empty
            if (newRow >= 0 && newRow < rows && newCol >= 0 && newCol < cols) {
                if (!matrix[newRow][newCol].equals(" ")) {
                    count++;
                }
            }
        }

        return count;
    }
}
