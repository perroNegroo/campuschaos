package campuschaos.model.txtmanager.tests;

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
        int forestCount = 0;

        for (String[] strings : matrix) {
            for (String string : strings) {
                if (string.equals(FOREST_SIGNATURE)) {
                    forestCount++;
                    if (forestCount > 1) {
                        return false;
                    }
                }
            }
        }
        return forestCount == 1;
    }
}
