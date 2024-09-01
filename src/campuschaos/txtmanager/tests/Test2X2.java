package campuschaos.txtmanager.tests;

/**
 * Implements the {@code Test} interface to check if every 2x2 submatrix in the given matrix
 * contains at least one empty space.
 * @author uktup
 */
public class Test2X2 implements Test {

    @Override
    public boolean test(String[][] matrix) {
        return checkMatrix(matrix);
    }

    private static boolean checkMatrix(String[][] matrix) {
        int rows = matrix.length;
        int cols = matrix[0].length;

        // Iterate over each possible 2x2 submatrix
        for (int i = 0; i < rows - 1; i++) {
            for (int j = 0; j < cols - 1; j++) {
                // Check the current 2x2 submatrix
                if (!hasEmptySpace(matrix, i, j)) {
                    return false;  // If no empty space, return false
                }
            }
        }

        return true;
    }

    private static boolean hasEmptySpace(String[][] matrix, int row, int col) {
        return matrix[row][col].equals(" ")
                || matrix[row][col + 1].equals(" ")
                || matrix[row + 1][col].equals(" ")
                || matrix[row + 1][col + 1].equals(" ");
    }
}
