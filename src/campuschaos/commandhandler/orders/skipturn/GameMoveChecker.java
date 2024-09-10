package campuschaos.commandhandler.orders.skipturn;

import campuschaos.model.game.player.Player;
import campuschaos.model.game.player.figure.Figure;
import campuschaos.model.gameboard.field.Field;
import campuschaos.model.gameboard.field.PathField;
import campuschaos.model.gameboard.field.PathTownField;
import campuschaos.model.session.SessionManager;

import java.util.LinkedList;
import java.util.Queue;

/**
 * Utility class to check if a figure can move on the game board based on a BFS search.
 * This class follows the Singleton design pattern to ensure no instantiation.
 * @author uktup
 */
public final class GameMoveChecker {
    private static final int ALL_DIRECTIONS_NUMBER = 4;
    private GameMoveChecker() { }

    /**
     * Inner class representing a position on the game board.
     * This class holds the row, column, and the number of steps taken.
     */
    static class Position {
        int row;
        int col;
        int steps;
        Position(int row, int col, int steps) {
            this.row = row;
            this.col = col;
            this.steps = steps; // Steps taken from the start position
        }
    }
    /**
     * Checks if the figure can move based on the current dice value using a BFS algorithm.
     * The figure must move exactly the number of steps dictated by the dice value.
     * The first (diceValue - 1) steps must be on jumpable fields, and the final step must be on an accessible field.
     *
     * @param figure the figure to check for possible moves
     * @param startRow row position of the figure
     * @param startCol column position of the figure
     * @return true if the figure can move based on the dice value, false otherwise
     */
    public static boolean canMoveWithBFS(Figure figure, int startRow, int startCol) {
        Field[][] board = SessionManager.getActiveSession().getGame().getGameBoardCopy();
        int diceValue = SessionManager.getActiveSession().getGame().getTurn().getDieValue();
        int numRows = board.length;
        int numCols = board[0].length;
        // Start position of the figure
        //int startRow = figure.getRowNumberCurrentPosition();
        //int startCol = figure.getColumnNumberCurrentPosition();
        // Directions for moving (up, down, left, right)
        int[] rowDir = {-1, 1, 0, 0};
        int[] colDir = {0, 0, -1, 1};
        // BFS Queue to explore each position
        Queue<Position> queue = new LinkedList<>();
        boolean[][] visited = new boolean[numRows][numCols];
        // Enqueue the start position
        queue.add(new Position(startRow, startCol, 0));
        visited[startRow][startCol] = true;

        while (!queue.isEmpty()) {
            Position current = queue.poll();
            // If we've moved exactly the number of dice steps, check if it's an accessible field
            if (current.steps == diceValue) {
                Field landingCell = board[current.row][current.col];
                Player player = SessionManager.getActiveSession().getGame().getCurrentPlayer();
                if (landingCell.isItAccessible()) {
                    if (landingCell instanceof PathField && ((PathField) landingCell).getPlayerOnTheField() == player
                        || landingCell instanceof PathTownField && ((PathTownField) landingCell).getPlayerOnTheField() == player) {
                        continue;
                    }
                    return true; // A valid move is found
                }
                continue; // If not accessible, continue checking other positions
            }
            // Explore all 4 possible directions (up, down, left, right)
            for (int i = 0; i < ALL_DIRECTIONS_NUMBER; i++) {
                int newRow = current.row + rowDir[i];
                int newCol = current.col + colDir[i];
                int newSteps = current.steps + 1;

                // Check if the new position is within the bounds of the board
                if (newRow >= 0 && newRow < numRows && newCol >= 0 && newCol < numCols) {
                    // If this position has not been visited and it's valid for movement
                    if (!visited[newRow][newCol]) {
                        Field nextField = board[newRow][newCol];

                        // For the first diceValue-1 steps, the field must be jumpable
                        if (newSteps < diceValue && nextField.isItJumpable()) {
                            visited[newRow][newCol] = true;
                            queue.add(new Position(newRow, newCol, newSteps));
                        } else if (newSteps == diceValue && nextField.isItAccessible()) {
                            visited[newRow][newCol] = true;
                            queue.add(new Position(newRow, newCol, newSteps));
                        }
                    }
                }
            }
        }
        // No valid move found after exploring all possibilities
        return false;
    }
}
