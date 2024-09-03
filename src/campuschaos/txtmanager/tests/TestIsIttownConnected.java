package campuschaos.txtmanager.tests;

/**
 * Implements the {@code Test} interface to check if all town fields are connected in the matrix.
 * @author uktup
 */

public class TestIsIttownConnected implements Test {
    private static final String PATH_TOWN_SIGNATURE = "p";
    private static final String OBSTACLE_TOWN_SIGNATURE = "o";

    @Override
    public boolean test(String[][] matrix) {
        return isTownConnected(matrix);
    }
    private static boolean isTownConnected(String[][] matrix) {

        int rows = matrix.length;
        int cols = matrix[0].length;

        // Create a visited matrix to track visited nodes
        boolean[][] visited = new boolean[rows][cols];

        // Find the first 'p' or 'o' in the matrix and start DFS from there
        boolean found = false;
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (matrix[i][j].equals(PATH_TOWN_SIGNATURE) || matrix[i][j].equals(OBSTACLE_TOWN_SIGNATURE)) {
                    dfs(matrix, visited, i, j, rows, cols);
                    found = true;
                    break;
                }
            }
            if (found)  {
                break;
            }
        }

        // After DFS, check if there are any 'p' or 'o' that are not visited
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if ((matrix[i][j].equals(PATH_TOWN_SIGNATURE)
                        || matrix[i][j].equals(OBSTACLE_TOWN_SIGNATURE))
                        && !visited[i][j]) {
                    return false;
                }
            }
        }

        return true;
    }
    private static void dfs(String[][] matrix, boolean[][] visited, int i, int j, int rows, int cols) {
        // Boundary and visited check
        if (i < 0 || i >= rows || j < 0 || j >= cols) {
            return;
        }
        if (visited[i][j] || (!matrix[i][j].equals(PATH_TOWN_SIGNATURE)
                && !matrix[i][j].equals(OBSTACLE_TOWN_SIGNATURE))) {
            return;
        }
        // Mark this cell as visited
        visited[i][j] = true;

        // Recursively visit neighbors (up, down, left, right)
        dfs(matrix, visited, i - 1, j, rows, cols); // up
        dfs(matrix, visited, i + 1, j, rows, cols); // down
        dfs(matrix, visited, i, j - 1, rows, cols); // left
        dfs(matrix, visited, i, j + 1, rows, cols); // right
    }
}
