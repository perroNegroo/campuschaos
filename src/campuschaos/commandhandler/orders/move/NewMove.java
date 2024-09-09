package campuschaos.commandhandler.orders.move;

import campuschaos.commandhandler.orders.GameOrder;
import campuschaos.commandhandler.orders.move.movetests.LegalPath;
import campuschaos.commandhandler.orders.move.movetests.ValidDirections;
import campuschaos.model.game.player.Player;
import campuschaos.model.game.player.figure.Figure;
import campuschaos.model.gameboard.field.Field;
import campuschaos.model.session.Session;
import campuschaos.model.session.SessionManager;

import java.util.Arrays;
import java.util.List;
import java.util.Set;

//import static campuschaos.commandhandler.orders.move.newexucute.RespawnPlayerExecution.playerRespawn;
import static campuschaos.commandhandler.orders.move.newexucute.StartingCellExecution.startingCell;
import static campuschaos.commandhandler.orders.move.newexucute.ActinDefiner.actionDefiner;
//import static campuschaos.commandhandler.orders.move.newexucute.MoveObstacleExe.cellTypeChanger;
import static campuschaos.commandhandler.orders.move.newexucute.SetFigure.setFigureOnTheNewCell;

/**
 * The {@code NewMove} class implements the {@code GameOrder} interface and
 * handles the logic for moving a figure on the game board based on the provided directions.
 * @author uktup
 */
public class NewMove implements GameOrder {
    private static final String UP = "up";
    private static final String DOWN = "down";
    private static final String LEFT = "left";
    private static final String RIGHT = "right";
    private static final String OBSTACLE_IN_THE_CELL = "obstacle";
    private static final String PLAYER_IN_THE_CELL = "player";
    private static final int MIN_BOUND_ARGUMENTS = 3;
    @Override
    public void execute(String[] arguments) {
        Field[][] gameBoard = SessionManager.getActiveSession().getGame().getGameBoard();
        String figureId = arguments[0];
        final String[] directions = Arrays.copyOfRange(arguments, 1, arguments.length);

        Player currentPlayer = SessionManager.getActiveSession().getGame().getCurrentPlayer();
        Figure chosenFigure = currentPlayer.getSpecificFigureOnAction(figureId.toLowerCase());

        int oldRowPosition = chosenFigure.getRowNumberCurrentPosition();
        int oldColPosition = chosenFigure.getColumnNumberCurrentPosition();
        Field oldCell = gameBoard[oldRowPosition][oldColPosition];

        int [] newPosition = newPosition(chosenFigure, directions);

        String cellType = actionDefiner(newPosition);

        switch (cellType) {
            case OBSTACLE_IN_THE_CELL:
                //cellTypeChanger(newPosition);
            case PLAYER_IN_THE_CELL:
                //playerRespawn(newPosition);
            default:
                setFigureOnTheNewCell(newPosition, figureId);
                break;
        }

        startingCell(oldCell, figureId);
        SessionManager.getActiveSession().getGame().getTurn().setDidThePlayerMoved(true);
        SessionManager.getActiveSession().getGame().gameLoop();

    }


    @Override
    public boolean argumentsTester(String[] arguments) {
        //test the size of the arguments
        if (arguments.length < MIN_BOUND_ARGUMENTS) {
            return false;
        }
        //Checks if the id of the figure is on the current player figures on action
        String figureId = arguments[0];
        Player currentplayer = SessionManager.getActiveSession().getGame().getCurrentPlayer();
        if (currentplayer.getSpecificFigureOnAction(figureId) == null) {
            return false;
        }
        //check if the directions are Valid
        final String[] directions = Arrays.copyOfRange(arguments, 1, arguments.length);
        ValidDirections validDirections = new ValidDirections();
        if (!validDirections.valid(directions)) {
            return false;
        }
        // is the summ all commands same as the Die
        if (!isTheSumOfCommandsEqualToTheDieValue(directions)) {
            return false;
        }

        // No obstacles on the way
        LegalPath legalPath = new LegalPath();
        Figure chosenFigure = currentplayer.getSpecificFigureOnAction(figureId);
        if (!legalPath.test(chosenFigure, directions)) {
            return false;
        }

        // checking that the landing Cell is accessible
        int[] targetPosition = newPosition(chosenFigure, directions);
        Field[][] gameBoard = SessionManager.getActiveSession().getGame().getGameBoard();
        Field targetCell = gameBoard[targetPosition[0]][targetPosition[1]];
        if (!targetCell.isItAccessible()) {
            return false;
        }
        // checking that we do not repeat cell
        Set<List<Integer>> coordinatesMoves = legalPath.getCoordinatesMoves();
        coordinatesMoves.add(Arrays.asList(targetPosition[0], targetPosition[1]));
        final int dieValue = SessionManager.getActiveSession().getGame().getTurn().getDieValue();

        return coordinatesMoves.size() == dieValue;
    }


    @Override
    public boolean availability() {
        Session currentSession = SessionManager.getActiveSession();
        if (currentSession == null) {
            return false;
        }
        if (!currentSession.getGame().isThereWinner())  {
            return false;
        }
        if (!currentSession.getGame().getTurn().didTheDieRolled()) {
            return false;
        }
        if (currentSession.getGame().getTurn().didThePlayerMoved()) {
            return false;
        }
        Player currentPlayer = SessionManager.getActiveSession().getGame().getCurrentPlayer();
        return !currentPlayer.getFiguresOnAction().isEmpty();
    }

    private int[] newPosition(Figure chosenFigure, String[] directions) {
        int newRowPosition = chosenFigure.getRowNumberCurrentPosition();
        int newColPosition = chosenFigure.getColumnNumberCurrentPosition();
        for (int index = 0; index < directions.length; index += 2) {
            String direction = directions[index + 1];
            int numberOfSteps = parseInteger(directions[index]);
            switch (direction) {
                case UP:
                    newRowPosition -= numberOfSteps;
                    break;
                case DOWN:
                    newRowPosition += numberOfSteps;
                    break;
                case LEFT:
                    newColPosition -= numberOfSteps;
                    break;
                case RIGHT:
                    newColPosition += numberOfSteps;
                    break;
                default:
                    break;

            }
        }
        return new int[] {newRowPosition, newColPosition};
    }

    private boolean isTheSumOfCommandsEqualToTheDieValue(String[] directionsValues) {
        int possibleDirectionsValue = 0;
        for (int index = 0; index < directionsValues.length; index += 2) {
            if (tryParseInt(directionsValues[index])) {
                possibleDirectionsValue += Integer.parseInt(directionsValues[index]);
            } else {
                return false;
            }
        }
        final int currentDieValue = SessionManager.getActiveSession().getGame().getTurn().getDieValue();

        return possibleDirectionsValue == currentDieValue;
    }
    private int parseInteger(String input) {
        try {
            return Integer.parseInt(input);
        } catch (NumberFormatException e) {
            return Integer.MIN_VALUE;
        }
    }
    private boolean tryParseInt(String value) {
        try {
            Integer.parseInt(value);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }
}