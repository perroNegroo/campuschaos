package campuschaos.model.txtmanager.tests;

import java.util.Set;

/**
 * Tests for isolated fields in a matrix.
 * @author uktup
 */
public class TestNoIsolatedField implements Test {
    private static final int MAX_BOUND_ALL_POSSIBLE_NEIGHBORS = 8;
    private static final Set<String> PERMITTED_CHARACTERS = Set.of(
            "a", "b", "c", "d", "e", "g", "h", "i", "j", "k", "l", "m", "n", "q", "r", "s", "u", "v", "w", "x", "y"
    );
    private static final String OBSTACLE_SIGNATURE = "O";
    private static final String PATH_SIGNATURE = "P";
    private static final String TARGET_SIGNATURE = "T";
    private static final String SECURITY_SIGNATURE = "Z";
    private static final String EMPTY_SIGNATURE = " ";

    @Override
    public boolean test(String[][] matrix) {
        return checkNeighbors(matrix);
    }

    private static boolean checkNeighbors(String[][] matrix) {
        final int rows = matrix.length;
        final int cols = matrix[0].length;

        // Iterate over each cell in the matrix
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                String cell = matrix[i][j];
                int neighbors = countNeighbors(matrix, i, j);

                // Check conditions based on the cell's value
                if (cell.equalsIgnoreCase(OBSTACLE_SIGNATURE) || cell.equalsIgnoreCase(PATH_SIGNATURE)) {
                    if (neighbors < 2) {
                        return false;
                    }
                } else if (PERMITTED_CHARACTERS.contains(cell) || cell.equals(TARGET_SIGNATURE) || cell.equals(SECURITY_SIGNATURE)) {
                    if (neighbors < 1) {
                        return false;
                    }
                } else if (!cell.equals(EMPTY_SIGNATURE)) { // Check for isolated cells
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
        final int rows = matrix.length;
        final int cols = matrix[0].length;

        // Check the 8 possible neighbors
        final int[] rowOffsets = {-1, -1, -1, 0, 0, 1, 1, 1};
        final int[] colOffsets = {-1, 0, 1, -1, 1, -1, 0, 1};

        for (int k = 0; k < MAX_BOUND_ALL_POSSIBLE_NEIGHBORS; k++) {
            int newRow = row + rowOffsets[k];
            int newCol = col + colOffsets[k];

            // Ensure the neighbor is within bounds and not empty
            if (newRow >= 0 && newRow < rows && newCol >= 0 && newCol < cols) {
                if (!matrix[newRow][newCol].equals(EMPTY_SIGNATURE)) {
                    count++;
                }
            }
        }

        return count;
    }
}
