package campuschaos.txtmanager;


import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.function.BiConsumer;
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
     * @param adresse Path to the file containing the matrix data
     * @return 2D {@code String} array representing the matrix, or {@code null} if an error occurs
     */
    public static String[][] matrixGenerator(String adresse) {
        
        try {

            Path path = Paths.get(adresse);

            List<String> lines = Files.readAllLines(path);

            int rows = lines.size();
            int columns = findMaxLength(lines, (s1, s2) -> s1.length() > s2.length() ? s1 : s2);  // Assuming space as the delimiter

            String[][] matrix = new String[rows][columns];

            BiConsumer<Integer, Integer> fillCell = (i, j) -> {
                String cadena = lines.get(i);
                matrix[i][j] = String.valueOf((j < cadena.length()) ? cadena.charAt(j) : ' ');
            };

            for (int i = 0; i < rows; i++) {
                for (int j = 0; j < columns; j++) {
                    fillCell.accept(i, j);
                }
            }
            /*

            for (int i = 0; i < rows; i++) {
                for (int j = 0; j < columns; j++) {
                    System.out.print(matrix[i][j]);
                }
                System.out.println();
            }

             */
            return matrix;

        } catch (IOException e) {
            System.err.println("Error, file is empty");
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


