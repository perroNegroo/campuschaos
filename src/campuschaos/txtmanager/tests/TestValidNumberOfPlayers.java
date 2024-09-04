package campuschaos.txtmanager.tests;

import java.util.HashSet;
import java.util.Set;

/**
 * Validates the number of unique player identifiers in a matrix.
 * Ensures that there are between 2 and 21 unique player identifiers in the matrix,
 * and that no identifier is duplicated.
 * @author uktup
 */
public class TestValidNumberOfPlayers implements Test {

    private static final Set<String> VALID_PLAYER_ID = Set.of(
            "a", "b", "c", "d", "e", "g", "h", "i", "j", "k", "l", "m", "n", "q", "r", "s", "u", "v", "w", "x", "y"
    );
    private static final Set<String> NOT_VALID_PLAYER_ID = Set.of("p", "o", "z", "t");

    @Override
    public boolean test(String[][] matrix) {
        return validateMatrixString(matrix);
    }

    private boolean validateMatrixString(String[][] matrix) {
        Set<String> uniqueLetters = new HashSet<>();
        int avalibleCells = 0;
        for (String[] strings : matrix) {
            for (String cell : strings) {
                if (VALID_PLAYER_ID.contains(cell) && cell != null && !cell.isEmpty()) {
                    if (uniqueLetters.contains(cell)) {
                        return false; // Letter appears more than once
                    }
                    uniqueLetters.add(cell);
                }
                assert cell != null;
                if (NOT_VALID_PLAYER_ID.contains(cell.toLowerCase())) {
                    avalibleCells++;
                }
            }
        }

        int uniqueCount = uniqueLetters.size();
        if (uniqueCount * 5 > avalibleCells) {
            return false;
        }
        return uniqueCount >= 2 && uniqueCount <= 21;
    }
}
