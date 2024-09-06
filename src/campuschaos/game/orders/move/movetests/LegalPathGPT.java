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
    private static final String ERR_INVALID_DIRECTIONS = "Invalid direction: ";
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

            Direction direction = Direction.fromString(directions[i + 1]);
            int numberOfSteps = parseInteger(directions[i]);

            if (stepsTaken + numberOfSteps == maxSteps) {
                numberOfSteps--;
            }

            if (!validateMovement(direction, numberOfSteps, gameBoard,
                    currentRowPosition, currentColumnPosition)) {
                return false;
            }

            // Update the position after moving
            int[] newPosition = calculateNewPosition(direction, numberOfSteps,
                    currentRowPosition, currentColumnPosition);
            currentRowPosition = newPosition[0];
            currentColumnPosition = newPosition[1];

            stepsTaken += numberOfSteps;
        }
        //posible de borrar
        /*
        if (stepsTaken == maxSteps) {
            if (!isCellInbound(gameBoard, currentRowPosition, currentColumnPosition)
                    || !gameBoard[currentRowPosition][currentColumnPosition].isItAccessible()) {
                return false;
            }
        }
         */

        return true;
    }

    private boolean validateMovement(Direction direction, int numberOfSteps, Field[][] gameBoard,
                                     int startRow, int startColumn) {

        for (int step = 1; step <= numberOfSteps; step++) {

            int newRow = startRow;
            int newColumn = startColumn;
            switch (direction) {
                case UP:
                    newRow -= step;
                    break;
                case DOWN:
                    newRow += step;
                    break;
                case LEFT:
                    newColumn -= step;
                    break;
                case RIGHT:
                    newColumn += step;
                    break;
                default:
                    break;
            }
            if (!isCellInbound(gameBoard, newRow, newColumn)
                    || !gameBoard[newRow][newColumn].isItJumpable()) {
                return false;
            }

            coordinatesMoves.add(Arrays.asList(newRow, newColumn));
        }
        return true;
    }

    private int[] calculateNewPosition(Direction direction, int numberOfSteps, int row, int column) {
        int newRow = row;
        int newColumn = column;

        switch (direction) {
            case UP:
                newRow -= numberOfSteps;
                break;
            case DOWN:
                newRow += numberOfSteps;
                break;
            case LEFT:
                newColumn -= numberOfSteps;
                break;
            case RIGHT:
                newColumn += numberOfSteps;
                break;
            default:
                break;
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
     *  returns the set of the coordinates of the moves.
     *  @return coordinates moves set
     */
    public Set<List<Integer>> getCoordinatesMoves() {
        return coordinatesMoves;
    }
    // Enum for directions
    private enum Direction {
        UP, DOWN, LEFT, RIGHT;

        public static Direction fromString(String direction) {
            return switch (direction.toLowerCase()) {
                case LegalPathGPT.UP -> UP;
                case LegalPathGPT.DOWN -> DOWN;
                case LegalPathGPT.LEFT -> LEFT;
                case LegalPathGPT.RIGHT -> RIGHT;
                default -> throw new IllegalArgumentException(ERR_INVALID_DIRECTIONS + direction);
            };
        }
    }

}



