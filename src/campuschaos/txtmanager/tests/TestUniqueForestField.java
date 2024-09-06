package campuschaos.txtmanager.tests;

/**
 * Tests for the uniqueness of the "f" field in a matrix.
 * @author uktup
 */
public class TestUniqueForestField implements Test {

    @Override
    public boolean test(String[][] matrix) {
        return checkSingleForest(matrix);

    }

    private static boolean checkSingleForest(String[][] matrix) {
        int forestCount = 0;

        for (String[] strings : matrix) {
            for (String string : strings) {
                final String forestSignature = "f";
                if (string.equals(forestSignature)) {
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
