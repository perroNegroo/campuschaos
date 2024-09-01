package campuschaos.txtmanager.tests;

/**
 * Tests for the uniqueness of the "f" field in a matrix.
 * @author uktup
 */
public class TestUniqueForestField implements Test {

    private static final String FOREST_SIGNATURE = "f";
    @Override
    public boolean test(String[][] matrix) {
        return checkSingleForest(matrix);

    }

    private static boolean checkSingleForest(String[][] matrix) {
        int fCount = 0;

        // Iterate over each cell in the matrix
        for (String[] strings : matrix) {
            for (String string : strings) {
                if (string.equals(FOREST_SIGNATURE)) {
                    fCount++;
                    if (fCount > 1) {
                        return false;
                    }
                }
            }
        }
        return fCount == 1;
    }
}
