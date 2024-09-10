package campuschaos.model.txtmanager.tests;

/**
 * Tests for the uniqueness of the "f" field in a matrix.
 * @author uktup
 */
public class TestUniqueForestField implements Test {
    private static final String FOREST_SIGNATURE = "f";
    @Override
    public boolean test(String[][] matrix) {
        return isItUnique(matrix, FOREST_SIGNATURE);

    }

    /**
     * Determines if the given symbol is unique on the game-board.
     * @param matrix game-board
     * @param signature game symbol to be searched in the game-board
     * @return {@code true} if the symbol is unique
     */
    public static boolean isItUnique(String[][] matrix, String signature) {
        int forestCount = 0;

        for (String[] strings : matrix) {
            for (String string : strings) {
                if (string.equals(signature)) {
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
