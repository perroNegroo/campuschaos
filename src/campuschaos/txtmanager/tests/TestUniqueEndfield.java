package campuschaos.txtmanager.tests;

/**
 * Tests for the uniqueness of the "T" field in a matrix.
 * @author uktup
 */
public class TestUniqueEndfield implements Test {

    @Override
    public boolean test(String[][] matrix) {
        return checkSingleT(matrix);
    }
    private static boolean checkSingleT(String[][] matrix) {
        int tCount = 0;

        for (String[] strings : matrix) {
            for (String string : strings) {
                if (string.equals("T")) {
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
