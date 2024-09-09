package campuschaos.model.txtmanager.tests;

/**
 * Defines a method for testing a matrix.
 * @author uktup
 */
public interface Test {
    /**
     * Tests the provided matrix based on specific criteria.
     *
     * @param matrix a 2D array of {@code String} representing the matrix to be tested
     * @return {@code true} if the matrix meets the criteria, {@code false} otherwise
     */
    boolean test(String[][] matrix);
}
