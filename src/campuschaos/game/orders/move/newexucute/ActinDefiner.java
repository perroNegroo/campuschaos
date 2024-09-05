package campuschaos.game.orders.move.newexucute;

import campuschaos.gameboard.field.Field;
import campuschaos.gameboard.field.PathField;
import campuschaos.gameboard.field.PathTownField;
import campuschaos.gameboard.field.EndField;
import campuschaos.gameboard.field.SecurityField;
import campuschaos.gameboard.field.ObstacleField;
import campuschaos.gameboard.field.ObstacleTownField;
import campuschaos.program.session.SessionManager;

/**
 * The {@code ActinDefiner} class provides a utility method to determine the type of action
 * required based on the cell type at a specific position on the game board.
 * @author uktup
 */
public final class ActinDefiner {
    private ActinDefiner() { }

    /**
     * Determines the type of action to be performed based on the cell at the specified
     * position on the game board.
     *
     * @param newRowPosition the row position of the cell.
     * @param newColPosition the column position of the cell.
     * @return a {@code String} indicating the action type: "free", "obstacle", "player", or "unknown".
     */
    public static String actionDefiner(int newRowPosition, int newColPosition) {
        Field[][] gameBoard = SessionManager.getActiveSession().getGame().getGameBoard();
        Field newCell = gameBoard[newRowPosition][newColPosition];

        if (newCell instanceof EndField && ((EndField) newCell).getPlayerOnTheField() == null) {
            //cambiar a gamewinner
            return "free";
        }
        if (newCell instanceof PathField && ((PathField) newCell).getPlayerOnTheField() == null) {
            return "free";
        }
        if (newCell instanceof PathTownField && ((PathTownField) newCell).getPlayerOnTheField() == null) {
            return "free";
        }
        if (newCell instanceof ObstacleField || newCell instanceof ObstacleTownField) {
            return "obstacle";
        }
        if (newCell instanceof PathField && ((PathField) newCell).getPlayerOnTheField() != null) {
            return "player";
        }
        if (newCell instanceof PathTownField && ((PathTownField) newCell).getPlayerOnTheField() != null) {
            return "player";
        }
        if (newCell instanceof SecurityField && ((SecurityField) newCell).getPlayerOnTheField() == null) {
            return "free";
        }
        return "unknown";
    }
}
