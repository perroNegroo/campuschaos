package campuschaos.game.orders.move;

import campuschaos.game.orders.GameOrder;
import campuschaos.game.pleyer.Player;
import campuschaos.game.pleyer.figure.Figure;
import campuschaos.gameboard.field.Field;
import campuschaos.program.session.Session;
import campuschaos.program.session.SessionManager;

import java.util.Arrays;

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

        String cellType = actionDefiner(newRowPosition, newColPosition);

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
                //System.out.println(cellType);
                break;
        }
        // este metodo fue llamado desde executeMethoiden del antiguo move
        startingCell(oldCell);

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
        return true;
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
        if (!currentSession.getGame().getTurn().isDidTheDieRolled()) {
            return false;
        }
        if (currentSession.getGame().getTurn().isDidThePlayerMoved()) {
            return false;
        }
        Player currentPlayer = SessionManager.getActiveSession().getGame().getCurrentPlayer();
        if (currentPlayer.getFiguresOnAction().isEmpty()) {
            return false;
        }


        return true;
    }
}
