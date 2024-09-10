package campuschaos.model.txtmanager;


import campuschaos.model.txtmanager.tests.Test2X2;
import campuschaos.model.txtmanager.tests.TestNoIsolatedField;
import campuschaos.model.txtmanager.tests.TestUniqueEndField;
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
        if (!new Test2X2().test(matrix)) {
            return false;
        }
        if (!new TestNoIsolatedField().test(matrix)) {
            return false;
        }
        if (!new TestUniqueEndField().test(matrix)) {
            return false;
        }
        if (!new TestValidNumberOfPlayers().test(matrix)) {
            return false;
        }
        return  new TestForestAndTown().test(matrix);
    }
}
