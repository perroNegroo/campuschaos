package campuschaos.game.orders.move.movetests;

import campuschaos.game.player.figure.Figure;
import campuschaos.gameboard.field.Field;
import campuschaos.program.session.SessionManager;

/**
 * The {@code LegalPath} class provides functionality to determine the legality of a movement path
 * for a given figure based on the provided directions and game rules.
 * @author uktup
 */
public class LegalPath {

    /**
     * Tests if the chosen figure's movement, based on the given directions, is legal according to the game rules.
     *
     * @param chosenFigure the figure to be moved.
     * @param directions   the directions to move in, represented as an array of strings.
     * @return true if the path is legal, false otherwise.
     */
    public boolean test(Figure chosenFigure, String[] directions) {
        int currentRowPosition = chosenFigure.getRowNumberCurrentPosition();
        int currentColumnPosition = chosenFigure.getColumnNumberCurrentPosition();
        final Field[][] gameBoard = SessionManager.getActiveSession().getGame().getGameBoard();
        final int currentDieValue = SessionManager.getActiveSession().getGame().getTurn().getDieValue();

        int currentStep = 1;

        for (int index = 0; index < directions.length; index += 2) {
            String direction = directions[index + 1];
            int numberOfSteps = parseInteger(directions[index]);

            for (int step = 1; step <= numberOfSteps; step++) {
                currentStep++;
                int[] newPosition = calculateNewPosition(currentRowPosition, currentColumnPosition, direction, step);

                if (!isValidMove(gameBoard, newPosition[0], newPosition[1], currentStep, currentDieValue)) {
                    return false;
                }
            }

            // Update current position after processing a direction
            int[] updatedPosition = calculateNewPosition(currentRowPosition, currentColumnPosition, direction, numberOfSteps);
            currentRowPosition = updatedPosition[0];
            currentColumnPosition = updatedPosition[1];
        }

        return true;
    }

    private int[] calculateNewPosition(int currentRowPosition, int currentColumnPosition, String direction, int step) {
        int newRowPosition = currentRowPosition;
        int newColumnPosition = currentColumnPosition;

        switch (direction) {
            case "up":
                newColumnPosition -= step;
                break;
            case "down":
                newColumnPosition += step;
                break;
            case "left":
                newRowPosition -= step;
                break;
            case "right":
                newRowPosition += step;
                break;
            default:
                break;
        }

        return new int[]{newRowPosition, newColumnPosition};
    }

    private boolean isValidMove(Field[][] gameBoard, int newRowPosition, int newColumnPosition, int currentStep, int currentDieValue) {
        if (currentStep >= currentDieValue) {
            return isCellInbound(gameBoard, newRowPosition, newColumnPosition)
                    && gameBoard[newRowPosition][newColumnPosition].isItAccessible();
        } else {
            return isCellInbound(gameBoard, newRowPosition, newColumnPosition)
                    && gameBoard[newRowPosition][newColumnPosition].isItJumpable();
        }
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
}

