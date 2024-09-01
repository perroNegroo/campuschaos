package campuschaos.game.orders.move.newexucute;

import campuschaos.game.pleyer.figure.Figure;
import campuschaos.gameboard.field.Field;
import campuschaos.gameboard.field.ForestField;
import campuschaos.gameboard.field.PathField;
import campuschaos.gameboard.field.PathTownField;
import campuschaos.program.session.SessionManager;

/**
 * Utility class for handling player respawn logic in the game.
 * @author uktup
 */
public final class RespawnPlayerExecution {
    private RespawnPlayerExecution() { }
    /**
     * Handles the player's respawn at the specified position on the game board.
     * If the position is occupied, appropriate actions are taken.
     *
     * @param newRowValue the row position for respawning.
     * @param newColValue the column position for respawning.
     */
    public static void playerRespawn(int newRowValue, int newColValue) {
        Field[][] gameBoard = SessionManager.getActiveSession().getGame().getGameBoard();
        Field newCell = gameBoard[newRowValue][newColValue];
        String currentPlayerId = SessionManager.getActiveSession().getGame().getCurrentPlayer().getPlayerId().toUpperCase();

        if (newCell instanceof PathField && ((PathField) newCell).getFigureOnTheField() != null)  {
            Figure figure = ((PathField) newCell).getFigureOnTheField();
            ((PathField) newCell).getPlayerOnTheField().getFiguresOnAction().remove(figure);
            ((PathField) newCell).getPlayerOnTheField().getFigures().add(figure);


            String playerOnTheCell = ((PathField) newCell).getPlayerOnTheField().getPlayerId().toUpperCase();
            System.out.println("Player " + currentPlayerId + " has hit Player " + playerOnTheCell + ".");

            System.out.println("player on the cell: " + ((PathField) newCell).getPlayerOnTheField().getPlayerId());
            System.out.println("figures: " + ((PathField) newCell).getPlayerOnTheField().getFigures().toString());
        }
        if (newCell instanceof PathTownField && ((PathTownField) newCell).getFigureOnTheField() != null) {
            Figure figure = ((PathTownField) newCell).getFigureOnTheField();
            ForestField forestField = forestFieldGetter();
            assert forestField != null;
            forestField.getFiguresInTheForest().add(figure);

            String playerOnTheCell = ((PathTownField) newCell).getPlayerOnTheField().getPlayerId().toUpperCase();
            System.out.println("Player " + currentPlayerId + " has hit Player " + playerOnTheCell + ".");

            System.out.println("player on the cell: " + ((PathTownField) newCell).getPlayerOnTheField().getPlayerId());
            System.out.println("figures: " + ((PathTownField) newCell).getPlayerOnTheField().getFigures().toString());
        }

    }

    private static ForestField forestFieldGetter() {
        Field[][] gameBoard = SessionManager.getActiveSession().getGame().getGameBoard();
        for (Field[] row: gameBoard) {
            for (Field cell: row) {
                if (cell instanceof ForestField) {
                    return (ForestField) cell;
                }
            }
        }
        return null;
    }
}
