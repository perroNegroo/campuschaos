package campuschaos.txtmanager;


import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.function.BinaryOperator;

/**
 * Provides methods to generate a matrix from a file.
 * This class includes functionality to read a file's contents and convert it into a 2D matrix of {@code String} values.
 * @author uktup
 */
public final class MatrixFromFile {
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

            // Read all lines from the file
            List<String> lines = Files.readAllLines(path);

            int rows = lines.size();
            int columns = findMaxLength(lines, (s1, s2) -> s1.length() > s2.length() ? s1 : s2);

            String[][] matrix = new String[rows][columns];

            // Populate the matrix
            for (int i = 0; i < rows; i++) {
                String line = lines.get(i);
                for (int j = 0; j < columns; j++) {
                    matrix[i][j] = (j < line.length()) ? String.valueOf(line.charAt(j)) : " ";
                }
            }

            return matrix;

        } catch (IOException e) {
            System.err.println("Error, file is empty or could not be read.");
            return null;
        }
    }
    private  static int findMaxLength(List<String> list, BinaryOperator<String> comparator) {
        if (list == null || list.isEmpty()) {
            return 0;
        }
        String longestString = list.get(0);
        for (String str : list) {
            longestString = comparator.apply(longestString, str);
        }
        return longestString.length();
    }


}


