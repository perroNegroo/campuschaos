package campuschaos.commandhandler.orders.move.newexucute;

import campuschaos.model.game.player.figure.Figure;
import campuschaos.model.gameboard.field.Field;
import campuschaos.model.gameboard.field.ForestField;
import campuschaos.model.gameboard.field.PathField;
import campuschaos.model.gameboard.field.PathTownField;
import campuschaos.model.session.SessionManager;

/**
 * Utility class for handling player respawn logic in the game.
 * @author uktup
 */
public final class RespawnPlayerExecution {
    private static int forestRowPosition;
    private static int forestColPosition;
    private static final String MESSAGE_FORMAT = "Player %s has hit Player %s.%n";
    private RespawnPlayerExecution() { }
    /**
     * Handles the player's respawn at the specified position on the game board.
     * If the position is occupied, appropriate actions are taken.
     *
     * @param newPosition the row and column position for respawning.
     */
    public static void playerRespawn(int[] newPosition) {
        int newRowValue = newPosition[0];
        int newColValue = newPosition[1];
        Field newCell = SessionManager.getActiveSession().getGame().getCell(newRowValue, newColValue);
        String currentPlayerId = SessionManager.getActiveSession().getGame().getCurrentPlayer().getPlayerId().toUpperCase();

        if (newCell.getClass().isInstance(PathField.class)) {
            pathFielHandler((PathField) newCell, currentPlayerId);
            return;

        }
        /*
        if (newCell instanceof PathField pathField && pathField.getPlayerOnTheField() != null)  {
            Figure figure = pathField.getFigureOnTheField();
            pathField.getPlayerOnTheField().removeFigureInFiguresOnAction(figure);
            //((PathField) newCell).getPlayerOnTheField().getFiguresOnAction().remove(figure);
            pathField.getPlayerOnTheField().addFigureInFigures(figure);

            String playerOnTheCell = pathField.getPlayerOnTheField().getPlayerId().toUpperCase();
            System.out.printf(MESSAGE_FORMAT, currentPlayerId, playerOnTheCell);
            return;
        }
         */


        if (newCell instanceof PathTownField && ((PathTownField) newCell).getFigureOnTheField() != null) {
            Figure figure = ((PathTownField) newCell).getFigureOnTheField();
            ForestField forestField = forestFieldGetter();

            forestField.addFigureInTheForest(figure);
            figure.assignRowAndColumnNumber(forestRowPosition, forestColPosition);

            String playerOnTheCell = ((PathTownField) newCell).getPlayerOnTheField().getPlayerId().toUpperCase();
            System.out.printf(MESSAGE_FORMAT, currentPlayerId, playerOnTheCell);
            //System.out.println("Player " + currentPlayerId + " has hit Player " + playerOnTheCell + ".");

        }

    }
    private static void pathFielHandler(PathField pathField, String currentPlayerId) {
        if (pathField.getPlayerOnTheField() == null) {
            return;
        }
        Figure figure = pathField.getFigureOnTheField();
        pathField.getPlayerOnTheField().removeFigureInFiguresOnAction(figure);
        pathField.getPlayerOnTheField().addFigureInFigures(figure);
        String playerOnTheCell = pathField.getPlayerOnTheField().getPlayerId().toUpperCase();
        System.out.printf(MESSAGE_FORMAT, currentPlayerId, playerOnTheCell);
    }
    private static void pathTownHandler(PathTownField pathTownField, String currentPlayerId) {
        if (pathTownField.getPlayerOnTheField() != null) {
            return;
        }
        Figure figure = pathTownField.getFigureOnTheField();
        ForestField forestField = forestFieldGetter();

        forestField.addFigureInTheForest(figure);
        figure.assignRowAndColumnNumber(forestRowPosition, forestColPosition);

        String playerOnTheCell = pathTownField.getPlayerOnTheField().getPlayerId().toUpperCase();
        System.out.printf(MESSAGE_FORMAT, currentPlayerId, playerOnTheCell);
    }

    private static ForestField forestFieldGetter() {
        Field[][] gameBoard = SessionManager.getActiveSession().getGame().getGameBoardCopy();
        int rowNumber = 0;
        for (Field[] row: gameBoard) {
            int colNumber = 0;
            for (Field cell: row) {
                if (cell.getClass().equals(ForestField.class)) {
                    forestRowPosition = rowNumber;
                    forestColPosition = colNumber;
                    return (ForestField) cell;
                }
                colNumber++;
            }
            rowNumber++;
        }
        return new ForestField();
    }
}
