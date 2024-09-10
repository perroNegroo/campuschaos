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
        for (int rowIndex = 0; rowIndex < matrix.length; rowIndex++) {
            for (int columnIndex = 0; columnIndex < matrix[rowIndex].length; columnIndex++) {
                if (matrix[rowIndex][columnIndex].equals(TARGET_SIGNATURE)) {
                    targetCount++;
                    if (targetCount > 1) {
                        return false;  // Early exit if more than one TARGET_SIGNATURE found
                    }
                }
            }
        }

        return targetCount == 1;  // Return true only if exactly one TARGET_SIGNATURE is found
    }

}
