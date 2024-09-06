package campuschaos.game.orders.move;

import campuschaos.game.orders.GameOrder;
import campuschaos.game.orders.move.movetests.LegalPath;
import campuschaos.game.orders.move.movetests.ValidDirections;
import campuschaos.game.player.Player;
import campuschaos.game.player.figure.Figure;
import campuschaos.gameboard.field.Field;
import campuschaos.program.session.Session;
import campuschaos.program.session.SessionManager;

import java.util.Arrays;
import java.util.List;
import java.util.Set;

import static campuschaos.game.orders.move.newexucute.RespawnPlayerExecution.playerRespawn;
import static campuschaos.game.orders.move.newexucute.StartingCellExecution.startingCell;
import static campuschaos.game.orders.move.newexucute.ActinDefiner.actionDefiner;
import static campuschaos.game.orders.move.newexucute.MoveObstacleExe.cellTypeChanger;
import static campuschaos.game.orders.move.newexucute.SetFigure.setFigureOnTheNewCell;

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
        int newRowPosition = newPosition[0];
        int newColPosition = newPosition[1];

        String cellType = actionDefiner(newPosition);

        switch (cellType) {
            case "free":
                setFigureOnTheNewCell(newRowPosition, newColPosition, figureId);
                break;
            case "obstacle":
                cellTypeChanger(newRowPosition, newColPosition);
                setFigureOnTheNewCell(newRowPosition, newColPosition, figureId);
                break;
            case "player":
                playerRespawn(newRowPosition, newColPosition);
                setFigureOnTheNewCell(newRowPosition, newColPosition, figureId);
                break;
            default:
                System.out.println("void");
                return;
        }
        // este metodo fue llamado desde executeMethoiden del antiguo move
        startingCell(oldCell, figureId);

        //
        SessionManager.getActiveSession().getGame().getTurn().setDidThePlayerMoved(true);
        SessionManager.getActiveSession().getGame().gameLoop();

    }

    private int[] newPosition(Figure chosenFigure, String[] directions) {
        int newRowPosition = chosenFigure.getRowNumberCurrentPosition();
        int newColPosition = chosenFigure.getColumnNumberCurrentPosition();
        for (int index = 0; index < directions.length; index += 2) {
            String direction = directions[index + 1];
            int numberOfSteps = parseInteger(directions[index]);
            switch (direction) {
                case "up":
                    newRowPosition -= numberOfSteps;
                    break;
                case "down":
                    newRowPosition += numberOfSteps;
                    break;
                case "left":
                    newColPosition -= numberOfSteps;
                    break;
                case "right":
                    newColPosition += numberOfSteps;
                    break;
                default:
                    break;

            }
        }
        return new int[] {newRowPosition, newColPosition};
    }
    private int parseInteger(String input) {
        try {
            return Integer.parseInt(input);
        } catch (NumberFormatException e) {
            return Integer.MIN_VALUE;
        }
    }

    @Override
    public boolean argumentsTester(String[] arguments) {
        //test the size of the arguments
        if (arguments.length < 3) {
            return false;
        }
        //Checks if the Id of the figure is on the current player fugures on action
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

        // legalPathOntheway
        LegalPath legalPath = new LegalPath();
        Figure chosenFigure = currentplayer.getSpecificFigureOnAction(figureId);
        if (!legalPath.test(chosenFigure, directions)) {
            return false;
        }

        // celda de caida
        int[] targetPosition = newPosition(chosenFigure, directions);
        Field[][] gameBoard = SessionManager.getActiveSession().getGame().getGameBoard();
        Field targetCell = gameBoard[targetPosition[0]][targetPosition[1]];
        if (!targetCell.isItAccessible()) {
            return false;
        }
        // ver como probar que no se repita celda
        Set<List<Integer>> coordinatesMoves = legalPath.getCoordinatesMoves();
        coordinatesMoves.add(Arrays.asList(targetPosition[0], targetPosition[1]));
        final int dieValue = SessionManager.getActiveSession().getGame().getTurn().getDieValue();

        if (coordinatesMoves.size() != dieValue) {
            return false;
        }

        return true;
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
    private boolean tryParseInt(String value) {
        try {
            Integer.parseInt(value);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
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
        if (currentPlayer.getFiguresOnAction().isEmpty()) {
            return false;
        }

        return true;
    }
}
