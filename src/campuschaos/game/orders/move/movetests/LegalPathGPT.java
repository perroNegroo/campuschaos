package campuschaos.game.orders.move.movetests;

import campuschaos.game.pleyer.figure.Figure;
import campuschaos.gameboard.field.Field;
import campuschaos.program.session.SessionManager;

/**
 * The {@code LegalPathGPT} class provides functionality to determine if a movement path for a figure is legal
 * based on the given directions and game rules.
 * @author uktup
 */
public class LegalPathGPT {
    /**
     * Tests if the movement path for the specified figure is legal according to the game rules.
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

        int stepsTaken = 1;

        for (int i = 0; i < directions.length; i += 2) {
            if (stepsTaken >= maxSteps) {
                break;
            }

            Direction direction = Direction.fromString(directions[i]);
            int numberOfSteps = parseInteger(directions[i + 1]);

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

        return true;
    }

    private boolean validateMovement(Direction direction, int numberOfSteps, Field[][] gameBoard,
                                     int startRow, int startColumn) {

        for (int step = 1; step <= numberOfSteps; step++) {


            int newRow = startRow;
            int newColumn = startColumn;

            switch (direction) {
                case UP:
                    newColumn -= step;
                    break;
                case DOWN:
                    newColumn += step;
                    break;
                case LEFT:
                    newRow -= step;
                    break;
                case RIGHT:
                    newRow += step;
                    break;
                default:
                    break;
            }

            if (!isCellInbound(gameBoard, newRow, newColumn)
                    || !gameBoard[newRow][newColumn].isItJumpable()) {
                return false;
            }
        }
        return true;
    }

    private int[] calculateNewPosition(Direction direction, int numberOfSteps, int row, int column) {
        int newRow = row;
        int newColumn = column;

        switch (direction) {
            case UP:
                newColumn -= numberOfSteps;
                break;
            case DOWN:
                newColumn += numberOfSteps;
                break;
            case LEFT:
                newRow -= numberOfSteps;
                break;
            case RIGHT:
                newRow += numberOfSteps;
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

    // Enum for directions
    private enum Direction {
        UP, DOWN, LEFT, RIGHT;

        public static Direction fromString(String direction) {
            switch (direction.toLowerCase()) {
                case "up": return UP;
                case "down": return DOWN;
                case "left": return LEFT;
                case "right": return RIGHT;
                default: throw new IllegalArgumentException("Invalid direction: " + direction);
            }
        }
    }

}
