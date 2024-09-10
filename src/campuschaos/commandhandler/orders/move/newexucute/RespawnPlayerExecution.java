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

        Field[][] gameBoard = SessionManager.getActiveSession().getGame().getGameBoard();
        Field newCell = gameBoard[newRowValue][newColValue];
        String currentPlayerId = SessionManager.getActiveSession().getGame().getCurrentPlayer().getPlayerId().toUpperCase();

        if (!newCell.canObstacleorOrPlayerBePLaced() && !newCell.isPartOfTheTown()) {
            Figure figure = ((PathField) newCell).getFigureOnTheField();
            ((PathField) newCell).getPlayerOnTheField().removeFigureInFiguresOnAction(figure);
            //((PathField) newCell).getPlayerOnTheField().getFiguresOnAction().remove(figure);
            ((PathField) newCell).getPlayerOnTheField().addFigureInFigures(figure);

            String playerOnTheCell = ((PathField) newCell).getPlayerOnTheField().getPlayerId().toUpperCase();
            System.out.printf(MESSAGE_FORMAT, currentPlayerId, playerOnTheCell);
        }
        /*
        if (newCell instanceof PathField && ((PathField) newCell).getFigureOnTheField() != null)  {
            Figure figure = ((PathField) newCell).getFigureOnTheField();
            ((PathField) newCell).getPlayerOnTheField().removeFigureInFiguresOnAction(figure);
            //((PathField) newCell).getPlayerOnTheField().getFiguresOnAction().remove(figure);
            ((PathField) newCell).getPlayerOnTheField().addFigureInFigures(figure);

            String playerOnTheCell = ((PathField) newCell).getPlayerOnTheField().getPlayerId().toUpperCase();
            System.out.printf(MESSAGE_FORMAT, currentPlayerId, playerOnTheCell);

        }

         */
        if (newCell instanceof PathTownField && ((PathTownField) newCell).getFigureOnTheField() != null) {
            Figure figure = ((PathTownField) newCell).getFigureOnTheField();
            ForestField forestField = forestFieldGetter();
            assert forestField != null;
            forestField.addFigureInTheForest(figure);
            figure.assignRowAndColumnNumber(forestRowPosition, forestColPosition);

            String playerOnTheCell = ((PathTownField) newCell).getPlayerOnTheField().getPlayerId().toUpperCase();
            System.out.printf(MESSAGE_FORMAT, currentPlayerId, playerOnTheCell);
            //System.out.println("Player " + currentPlayerId + " has hit Player " + playerOnTheCell + ".");

        }

    }

    private static ForestField forestFieldGetter() {
        Field[][] gameBoard = SessionManager.getActiveSession().getGame().getGameBoard();
        int rowNumber = 0;
        for (Field[] row: gameBoard) {
            int colNumber = 0;
            for (Field cell: row) {
                if (cell instanceof ForestField) {
                    forestRowPosition = rowNumber;
                    forestColPosition = colNumber;
                    return (ForestField) cell;
                }
                colNumber++;
            }
            rowNumber++;
        }
        return null;
    }
}
