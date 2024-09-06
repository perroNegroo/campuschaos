package campuschaos.game.orders.move.movetests;

import campuschaos.game.player.figure.Figure;
import campuschaos.gameboard.field.Field;
import campuschaos.program.session.SessionManager;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * The {@code LegalPathGPT} class provides functionality to determine if a movement path for a figure is legal
 * based on the given directions and game rules.
 * Simplified version without using enum for directions.
 * @author uktup
 */
public class LegalPathGPT {
    private static final String UP = "up";
    private static final String DOWN = "down";
    private static final String LEFT = "left";
    private static final String RIGHT = "right";

    private Set<List<Integer>> coordinatesMoves = new HashSet<>();

    // Constants for direction strings


    /**
     * Tests if the movement path for the specified figure is legal, according to the game rules.
     *
     * @param chosenFigure the figure to be moved.
     * @param directions   an array of strings where each pair represents the direction and the number of steps.
     * @return {@code true} if the path is legal; {@code false} otherwise.
     */
    public boolean test(Figure chosenFigure, String[] directions) {
        int currentRowPosition = chosenFigure.getRowNumberCurrentPosition();
        int currentColumnPosition = chosenFigure.getColumnNumberCurrentPosition();
        final Field[][] gameBoard = SessionManager.getActiveSession().getGame().getGameBoard();
        final int maxSteps = SessionManager.getActiveSession().getGame().getTurn().getDieValue();

        int stepsTaken = 0;

        for (int i = 0; i < directions.length; i += 2) {
            if (stepsTaken >= maxSteps) {
                break;
            }

            String direction = directions[i + 1].toLowerCase();
            int numberOfSteps = parseInteger(directions[i]);

            if (stepsTaken + numberOfSteps > maxSteps) {
                numberOfSteps = maxSteps - stepsTaken; // Limit to max steps
            }

            if (!validateMovement(direction, numberOfSteps, gameBoard, currentRowPosition, currentColumnPosition)) {
                return false;
            }

            // Update the figure's position after moving
            int[] newPosition = calculateNewPosition(direction, numberOfSteps, currentRowPosition, currentColumnPosition);
            currentRowPosition = newPosition[0];
            currentColumnPosition = newPosition[1];

            stepsTaken += numberOfSteps;
        }

        return isFinalPositionValid(gameBoard, currentRowPosition, currentColumnPosition, stepsTaken, maxSteps);
    }

    /**
     * Validates the movement in the given direction and number of steps.
     * @param direction the direction to move.
     * @param numberOfSteps number of steps to take.
     * @param gameBoard the game board.
     * @param startRow the starting row position.
     * @param startColumn the starting column position.
     * @return {@code true} if movement is valid; {@code false} otherwise.
     */
    private boolean validateMovement(String direction, int numberOfSteps, Field[][] gameBoard, int startRow, int startColumn) {
        for (int step = 1; step <= numberOfSteps; step++) {
            int[] newPosition = calculateNewPosition(direction, step, startRow, startColumn);

            if (!isCellInbound(gameBoard, newPosition[0], newPosition[1]) || !gameBoard[newPosition[0]][newPosition[1]].isItJumpable()) {
                return false;
            }

            coordinatesMoves.add(Arrays.asList(newPosition[0], newPosition[1]));
        }
        return true;
    }

    /**
     * Determines if the final position is valid at the end of the movement.
     * @param gameBoard the game board.
     * @param row the final row position.
     * @param column the final column position.
     * @param stepsTaken number of steps taken.
     * @param maxSteps maximum steps allowed.
     * @return {@code true} if the final position is valid; {@code false} otherwise.
     */
    private boolean isFinalPositionValid(Field[][] gameBoard, int row, int column, int stepsTaken, int maxSteps) {
        return stepsTaken == maxSteps
                && isCellInbound(gameBoard, row, column)
                && gameBoard[row][column].isItAccessible();
    }

    /**
     * Calculates the new position after movement in the specified direction.
     * @param direction the direction to move.
     * @param numberOfSteps number of steps to take.
     * @param row the starting row.
     * @param column the starting column.
     * @return an array representing the new position [row, column].
     */
    private int[] calculateNewPosition(String direction, int numberOfSteps, int row, int column) {
        int newRow = row;
        int newColumn = column;

        switch (direction) {
            case UP -> newRow -= numberOfSteps;
            case DOWN -> newRow += numberOfSteps;
            case LEFT -> newColumn -= numberOfSteps;
            case RIGHT -> newColumn += numberOfSteps;
            default -> newRow++;
        }

        return new int[]{newRow, newColumn};
    }

    /**
     * Checks if the given cell is within the bounds of the game board.
     * @param gameBoard the game board.
     * @param rowNumber the row to check.
     * @param colNumber the column to check.
     * @return {@code true} if the cell is within bounds; {@code false} otherwise.
     */
    private boolean isCellInbound(Field[][] gameBoard, int rowNumber, int colNumber) {
        return gameBoard != null
                && rowNumber >= 0 && rowNumber < gameBoard.length
                && colNumber >= 0 && colNumber < gameBoard[0].length;
    }

    /**
     * Parses the string input into an integer.
     * @param input the string input.
     * @return the parsed integer or {@code Integer.MIN_VALUE} if invalid.
     */
    private int parseInteger(String input) {
        try {
            return Integer.parseInt(input);
        } catch (NumberFormatException e) {
            return Integer.MIN_VALUE;
        }
    }

    /**
     * Returns the set of coordinates of the moves made.
     * @return a set of lists representing the coordinates of moves.
     */
    public Set<List<Integer>> getCoordinatesMoves() {
        return coordinatesMoves;
    }
}


