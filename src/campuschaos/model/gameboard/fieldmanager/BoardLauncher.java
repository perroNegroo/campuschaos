package campuschaos.model.gameboard.fieldmanager;


import campuschaos.model.gameboard.field.EndField;
import campuschaos.model.gameboard.field.Field;
import campuschaos.model.gameboard.field.ObstacleTownField;
import campuschaos.model.gameboard.field.PathField;
import campuschaos.model.gameboard.field.ObstacleField;
import campuschaos.model.gameboard.field.PathTownField;
import campuschaos.model.gameboard.field.SecurityField;
import campuschaos.model.gameboard.field.EmptyField;
import campuschaos.model.gameboard.field.ForestField;
import campuschaos.model.gameboard.field.StartField;

import java.util.Set;

/**
 * Utility class for initializing and launching game boards.
 * Converts a 2D matrix of strings into a 2D array of {@code Field} objects.
 * @author uktup
 */
public final class BoardLauncher {
    private static final String END_FIELD_TYPE = "T";
    private static final String PATH_FIELD_TYPE = "P";
    private static final String OBSTACLE_FIELD_TYPE = "O";
    private static final String PATH_TOWN_FIELD_TYPE = "p";
    private static final String OBSTACLE_TOWN_FIELD_TYPE = "o";
    private static final String SECURITY_FIELD_TYPE = "Z";
    private static final String FOREST_FIELD_TYPE = "f";
    private static final String EMPTY_FIELD_TYPE = " ";
    private static final Set<String> ALPHABET_SET = Set.of(
            "a", "b", "c", "d", "e", "g", "h", "i", "j", "k", "l", "m", "n", "q", "r", "s", "u", "v", "w", "x", "y"
    );
    private static final String ERROR_MESSAGE = "Error, Matrix cannot be null or empty";


    private BoardLauncher() { }

    /**
     * Converts a 2D string matrix to a 2D array of {@code Field} objects.
     *
     * @param matrix a 2D {@code String} array defining the board layout
     * @return a 2D {@code Field} array representing the game board
     * @throws IllegalArgumentException if {@code matrix} is null or empty
     */
    public static Field[][] lauchBoard(String[][] matrix) {
        if (matrix == null || matrix.length == 0 || matrix[0].length == 0) {
            return null;
            //throw new IllegalArgumentException(ERROR_MESSAGE);
        }

        Field[][] gameBoard = new Field[matrix.length][matrix[0].length];
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[0].length; j++) {
                gameBoard[i][j] = fieldRecognizer(matrix[i][j]);
            }
        }

        return gameBoard;
    }

    /**
     * Recognizes the type of field based on its signature and creates the corresponding {@code Field} instance.
     *
     * @param cell a {@code String} representing the signature of the field
     * @return a {@code Field} object corresponding to the signature, or {@code null} if the signature is invalid
     */

    private static Field fieldRecognizer(String cell) {
        return switch (cell) {
            case END_FIELD_TYPE -> new EndField();
            case PATH_FIELD_TYPE -> new PathField(PATH_FIELD_TYPE);
            case OBSTACLE_FIELD_TYPE -> new ObstacleField(OBSTACLE_FIELD_TYPE);
            case PATH_TOWN_FIELD_TYPE -> new PathTownField(PATH_TOWN_FIELD_TYPE);
            case OBSTACLE_TOWN_FIELD_TYPE -> new ObstacleTownField(OBSTACLE_TOWN_FIELD_TYPE);
            case SECURITY_FIELD_TYPE -> new SecurityField(SECURITY_FIELD_TYPE);
            case EMPTY_FIELD_TYPE -> new EmptyField();
            case FOREST_FIELD_TYPE -> new ForestField();
            default -> handleAlphabetFields(cell);
        };
    }
    private static Field handleAlphabetFields(String cell) {
        if (ALPHABET_SET.contains(cell)) {
            return new StartField(cell);
        }
        return null;
    }

}


