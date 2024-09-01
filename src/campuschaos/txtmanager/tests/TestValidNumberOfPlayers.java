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

    private static final Set<String> ALPHABET_SET = Set.of(
            "a", "b", "c", "d", "e", "g", "h", "i", "j", "k", "l", "m", "n", "q", "r", "s", "u", "v", "w", "x", "y"
    );

    @Override
    public boolean test(String[][] matrix) {
        return validateMatrixString(matrix);
    }

    private boolean validateMatrixString(String[][] matrix) {
        Set<String> uniqueLetters = new HashSet<>();

        for (String[] strings : matrix) {
            for (String cell : strings) {
                if (ALPHABET_SET.contains(cell) && cell != null && !cell.isEmpty()) {
                    if (uniqueLetters.contains(cell)) {
                        return false; // Letter appears more than once
                    }
                    uniqueLetters.add(cell);
                }
            }
        }
        int uniqueCount = uniqueLetters.size();
        return uniqueCount >= 2 && uniqueCount <= 21;
    }
}
