package campuschaos.txtmanager.tests;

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
        TestIsIttownConnected isIttownConnected = new TestIsIttownConnected();
        if (!isItTown.test(matrix) && !uniqueForestField.test(matrix)) {
            return true;
        } else if (isItTown.test(matrix) && isIttownConnected.test(matrix) && uniqueForestField.test(matrix)) {
            return true;
        }
        return false;
    }
}
