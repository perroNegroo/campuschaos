package campuschaos.commandhandler.orders.move.newexucute;

import campuschaos.model.gameboard.field.Field;
import campuschaos.model.gameboard.field.PathField;
import campuschaos.model.gameboard.field.PathTownField;

import campuschaos.model.gameboard.field.ObstacleField;
import campuschaos.model.gameboard.field.ObstacleTownField;
import campuschaos.model.session.SessionManager;

/**
 * The {@code ActinDefiner} class provides a utility method to determine the type of action
 * required based on the cell type at a specific position on the game board.
 * @author uktup
 */
public final class ActinDefiner {
    private static final String OBSTACLE = "obstacle";
    private static final String PLAYER = "player";

    private ActinDefiner() { }

    /**
     * Determines the type of action to be performed based on the cell at the specified
     * position on the game board.
     *
     * @param newPosition the row position of the cell.
     * @return a {@code String} indicating the action type: "free", "obstacle", "player", or "unknown".
     */
    public static String actionDefiner(int [] newPosition) {
        int newRowPosition = newPosition[0];
        int newColPosition = newPosition[1];
        Field newCell = SessionManager.getActiveSession().getGame().getCell(newRowPosition, newColPosition);

        if (newCell instanceof ObstacleField || newCell instanceof ObstacleTownField) {
            return OBSTACLE;
        }
        if (!newCell.canObstacleorOrPlayerBePLaced()) {
            return PLAYER;
        }
        /*
        if (newCell instanceof PathField pathField && pathField.getPlayerOnTheField() != null) {
            return PLAYER;
        }
        if (newCell instanceof PathTownField pathTownField && pathTownField.getPlayerOnTheField() != null) {
            return PLAYER;
        }
         */
        return "";
    }
}