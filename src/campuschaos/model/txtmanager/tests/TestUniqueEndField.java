package campuschaos.model.txtmanager.tests;

import static campuschaos.model.txtmanager.tests.TestUniqueForestField.isItUnique;

/**
 * Tests for the uniqueness of the "T" field in a matrix.
 * @author uktup
 */
public class TestUniqueEndField implements Test {
    private static final String TARGET_SIGNATURE = "T";
    @Override
    public boolean test(String[][] matrix) {
        return isItUnique(matrix, TARGET_SIGNATURE);
    }


}
