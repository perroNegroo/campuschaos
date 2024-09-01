package campuschaos.gameboard.fieldmanager;

import campuschaos.gameboard.field.EndField;
import campuschaos.gameboard.field.Field;
import campuschaos.gameboard.field.ObstacleField;
import campuschaos.gameboard.field.PathField;
import campuschaos.gameboard.field.PathTownField;
import campuschaos.gameboard.field.ObstacletownField;
import campuschaos.gameboard.field.SecurityField;
import campuschaos.gameboard.field.EmptyField;
import campuschaos.gameboard.field.ForestField;
import campuschaos.gameboard.field.StartField;

import java.util.Set;

/**
 * Utility class for initializing and launching campuschaos.commandhandler.game boards.
 * Converts a 2D matrix of strings into a 2D array of {@code Field} objects.
 * @author uktup
 */
public final class BoardLauncher {
    private static final Set<String> ALPHABET_SET = Set.of(
            "a", "b", "c", "d", "e", "g", "h", "i", "j", "k", "l", "m", "n", "q", "r", "s", "u", "v", "w", "x", "y"
    );


    private BoardLauncher() { }

    /**
     * Converts a 2D string matrix to a 2D array of {@code Field} objects.
     *
     * @param matrix a 2D {@code String} array defining the board layout
     * @return a 2D {@code Field} array representing the campuschaos.commandhandler.game board
     * @throws IllegalArgumentException if {@code matrix} is null or empty
     */
    public static Field[][] lauchBoard(String[][] matrix) {
        if (matrix == null || matrix.length == 0 || matrix[0].length == 0) {
            throw new IllegalArgumentException("Error, Matrix cannot be null or empty");
        }

        Field[][] gameBoard = new Field[matrix.length][matrix[0].length];
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[0].length; j++) {
                gameBoard[i][j] = fieldRecognizer(matrix[i][j]);
            }
        }

        /*
        for (Field[] rows: gameBoard) {
            for (Field cell: rows) {
                System.out.print(cell.getClass().getName() +  "  ");
            }
            System.out.println();
        }
         */
        return gameBoard;
    }

    /**
     * Recognizes the type of field based on its signature and creates the corresponding {@code Field} instance.
     *
     * @param cell a {@code String} representing the signature of the field
     * @return a {@code Field} object corresponding to the signature, or {@code null} if the signature is invalid
     */
    private static Field fieldRecognizer(String cell)  {
        switch (cell) {
            case "T":
                return new EndField("T");
            case "P":
                return new PathField("P");
            case "O":
                return new ObstacleField("O");
            case "p":
                return new PathTownField("p");
            case "o":
                return new ObstacletownField("o");
            case "Z":
                return new SecurityField("Z");
            case " ":
                return new EmptyField(" ");
            case "f":
                return new ForestField("f");
            default:
                if (ALPHABET_SET.contains(cell)) {
                    return new StartField(cell);
                } else {
                    return null;
                }
        }
    }

}


