package campuschaos.model.txtmanager.tests;

/**
 * Implements the {@code Test} interface to verify conditions related to forest and town fields in a matrix.
 * @author uktup
 */
public class TestForestAndTown implements Test {

    @Override
    public boolean test(String[][] matrix) {
        return testForestAndTown(matrix);
    }

    private boolean testForestAndTown(String[][] matrix) {
        TestIsItTown isItTown = new TestIsItTown();
        TestUniqueForestField uniqueForestField = new TestUniqueForestField();
        TestIsItTownConnected isItTownConnected = new TestIsItTownConnected();
        if (!isItTown.test(matrix) && !uniqueForestField.test(matrix)) {
            return true;
        } else {
            return isItTown.test(matrix) && isItTownConnected.test(matrix) && uniqueForestField.test(matrix);
        }
    }
}
