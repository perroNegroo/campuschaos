package campuschaos.model.txtmanager;


import campuschaos.model.txtmanager.tests.Test2X2;
import campuschaos.model.txtmanager.tests.TestNoIsolatedField;
import campuschaos.model.txtmanager.tests.TestUniqueEndfield;
import campuschaos.model.txtmanager.tests.TestValidNumberOfPlayers;
import campuschaos.model.txtmanager.tests.TestForestAndTown;

/**
 * Manages and executes various tests on a game board matrix.
 * Provides a method to validate a matrix against multiple criteria, including
 * submatrix patterns, isolated fields, unique end fields, valid number of players,
 * and forest/town connectivity.
 * @author uktup
 */
public final class GameBoardTestManager {
    private GameBoardTestManager() { }

    /**
     * test the given matrix in the order that the tests should be executed.
     * @param matrix is the give matrix of the map.
     * @return true if the matrix is valid.
     */
    public static boolean gameBoardTester(String[][] matrix)  {
        Test2X2 test2X2 = new Test2X2();
        TestNoIsolatedField noIsolatedField = new TestNoIsolatedField();
        TestUniqueEndfield uniqueEndField = new TestUniqueEndfield();
        TestValidNumberOfPlayers validNumberOfPlayers = new TestValidNumberOfPlayers();
        TestForestAndTown testForestAndTown = new TestForestAndTown();
        if (!test2X2.test(matrix)) {
            return false;
        }
        if (!noIsolatedField.test(matrix)) {
            return false;
        }
        if (!uniqueEndField.test(matrix)) {
            return false;
        }
        if (!validNumberOfPlayers.test(matrix)) {
            return false;
        }
        return testForestAndTown.test(matrix);
    }
}
