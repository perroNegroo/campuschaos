package campuschaos.model.txtmanager.tests;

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
        int targetCount = 0;
        for (String[] strings : matrix) {
            for (String string : strings) {
                if (string.equals(TARGET_SIGNATURE)) {
                    targetCount++;
                    if (targetCount > 1) {
                        return false;
                    }
                }
            }
        }
        return targetCount == 1;
    }
}
