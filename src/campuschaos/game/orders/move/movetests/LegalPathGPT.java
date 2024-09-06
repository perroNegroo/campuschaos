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
 * @author uktup
 */
public class LegalPathGPT {

    private static final String UP = "up";
    private static final String DOWN = "down";
    private static final String LEFT = "left";
    private static final String RIGHT = "right";
    private Set<List<Integer>> coordinatesMoves = new HashSet<>();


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

            boolean isValidMovement = validateMovement(direction, numberOfSteps, gameBoard, currentRowPosition, currentColumnPosition);
            if (!isValidMovement) {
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

    private boolean validateMovement(String direction, int numberOfSteps, Field[][] gameBoard, int startRow, int startColumn) {
        for (int step = 1; step <= numberOfSteps; step++) {
            int[] newPosition = calculateNewPosition(direction, step, startRow, startColumn);

            boolean isInBounds = isCellInbound(gameBoard, newPosition[0], newPosition[1]);
            boolean isJumpable = gameBoard[newPosition[0]][newPosition[1]].isItJumpable();

            if (!isInBounds || !isJumpable) {
                return false;
            }

            coordinatesMoves.add(Arrays.asList(newPosition[0], newPosition[1]));
        }
        return true;
    }

    private boolean isFinalPositionValid(Field[][] gameBoard, int row, int column, int stepsTaken, int maxSteps) {
        if (stepsTaken != maxSteps) {
            return false;
        }

        boolean isInBounds = isCellInbound(gameBoard, row, column);
        boolean isAccessible = gameBoard[row][column].isItAccessible();

        return isInBounds && isAccessible;
    }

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

    private boolean isCellInbound(Field[][] gameBoard, int rowNumber, int colNumber) {
        return gameBoard != null
                && rowNumber >= 0 && rowNumber < gameBoard.length
                && colNumber >= 0 && colNumber < gameBoard[0].length;
    }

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



