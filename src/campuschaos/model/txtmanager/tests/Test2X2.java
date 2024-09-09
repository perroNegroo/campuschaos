package campuschaos.model.txtmanager.tests;

/**
 * Implements the {@code Test} interface to check if every 2x2 submatrix in the given matrix
 * contains at least one empty space.
 * @author uktup
 */
public class Test2X2 implements Test {
    private static final String EMPTY_CELL_SIGNATURE = " ";
    @Override
    public boolean test(String[][] matrix) {
        return checkMatrix(matrix);
    }

    private static boolean checkMatrix(String[][] matrix) {
        int rows = matrix.length;
        int cols = matrix[0].length;

        for (int i = 0; i < rows - 1; i++) {
            for (int j = 0; j < cols - 1; j++) {
                if (!hasEmptySpace(matrix, i, j)) {
                    return false;
                }
            }
        }

        return true;
    }
    private static boolean hasEmptySpace(String[][] matrix, int row, int col) {
        return matrix[row][col].equals(EMPTY_CELL_SIGNATURE)
                || matrix[row][col + 1].equals(EMPTY_CELL_SIGNATURE)
                || matrix[row + 1][col].equals(EMPTY_CELL_SIGNATURE)
                || matrix[row + 1][col + 1].equals(EMPTY_CELL_SIGNATURE);
    }
}
