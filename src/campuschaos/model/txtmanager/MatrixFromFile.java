package campuschaos.model.txtmanager;


import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;


/**
 * Provides methods to generate a matrix from a file.
 * This class includes functionality to read a file's contents and convert it into a 2D matrix of {@code String} values.
 * @author uktup
 */
public final class MatrixFromFile {
    private static final String EMPTY_SIGNATURE = " ";
    private MatrixFromFile() { }

    /**
     * Generates a 2D matrix from the specified file.
     * Reads lines from the file and constructs a matrix where each cell represents a character from the file's content.
     * Rows are determined by the number of lines, and columns are determined by the longest line in the file.
     * @param address Path to the file containing the matrix data
     * @return 2D {@code String} array representing the matrix, or {@code null} if an error occurs
     */
    public static String[][] matrixGenerator(String address) {
        try {
            Path path = Paths.get(address);
            List<String> lines = Files.readAllLines(path);
            return matrixGenerator(lines);

        } catch (IOException e) {
            return new String[][] {};
        }
    }
    private static String[][] matrixGenerator(List<String> lines) {
        int rows = lines.size();
        int columns = findMaxLength(lines);

        String[][] matrix = new String[rows][columns];
        // Populate the matrix
        for (int rowIndex = 0; rowIndex < rows; rowIndex++) {
            String line = lines.get(rowIndex);
            for (int colIndex = 0; colIndex < columns; colIndex++) {
                matrix[rowIndex][colIndex] = (colIndex < line.length()) ? String.valueOf(line.charAt(colIndex)) : EMPTY_SIGNATURE;
            }
        }
        return matrix;
    }

    private static int findMaxLength(List<String> list) {
        if (list == null || list.isEmpty()) {
            return 0;
        }
        int maxLength = 0;
        for (String str : list) {
            if (str != null && str.length() > maxLength) {
                maxLength = str.length();
            }
        }
        return maxLength;
    }

}


