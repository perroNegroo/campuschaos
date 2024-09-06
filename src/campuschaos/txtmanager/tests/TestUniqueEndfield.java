package campuschaos.txtmanager.tests;

/**
 * Tests for the uniqueness of the "T" field in a matrix.
 * @author uktup
 */
public class TestUniqueEndfield implements Test {
    private static final String TARGET_SIGNATURE = "T";
    @Override
    public boolean test(String[][] matrix) {
        return checkSingleT(matrix);
    }
    private static boolean checkSingleT(String[][] matrix) {
        int tCount = 0;
        for (String[] strings : matrix) {
            for (String string : strings) {
                if (string.equals(TARGET_SIGNATURE)) {
                    tCount++;
                    if (tCount > 1) {
                        return false;
                    }
                }
            }
        }
        return tCount == 1;
    }
}
