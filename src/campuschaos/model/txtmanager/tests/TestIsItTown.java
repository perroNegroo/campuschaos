package campuschaos.model.txtmanager.tests;

/**
 * Implements the {@code Test} interface to check if a matrix contains town fields.
 * @author uktup
 */
public class TestIsItTown implements Test {
    private static final String PATH_TOWN_SIGNATURE = "p";
    private static final String OBSTACLE_TOWN_SIGNATURE = "o";

    @Override
    public boolean test(String[][] matrix) {
        return containsPOrO(matrix);
    }
    private static boolean containsPOrO(String[][] matrix) {
        for (String[] row : matrix) {
            for (String element : row) {
                if (element.equals(PATH_TOWN_SIGNATURE) || element.equals(OBSTACLE_TOWN_SIGNATURE)) {
                    return true;
                }
            }
        }
        return false;
    }
}
