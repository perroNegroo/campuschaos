package campuschaos.commandhandler.orders.move.newexucute;

import campuschaos.model.gameboard.field.Field;
//import campuschaos.model.gameboard.field.ObstacleField;
//import campuschaos.model.gameboard.field.ObstacleTownField;
import campuschaos.model.session.SessionManager;

import static campuschaos.commandhandler.orders.move.newexucute.MoveObstacleExe.cellTypeChanger;
import static campuschaos.commandhandler.orders.move.newexucute.RespawnPlayerExecution.playerRespawn;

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
     */
    public static void actionDefiner(int [] newPosition) {
        int newRowPosition = newPosition[0];
        int newColPosition = newPosition[1];
        Field newCell = SessionManager.getActiveSession().getGame().getCell(newRowPosition, newColPosition);

        /*
        if (newCell instanceof ObstacleField || newCell instanceof ObstacleTownField) {
            cellTypeChanger(newPosition);
        }
         */
        if (newCell.isItAccessible() && !newCell.isItJumpable()) {
            cellTypeChanger(newPosition);
        }
        if (!newCell.canObstacleorOrPlayerBePLaced()) {
            playerRespawn(newPosition);
        }

    }
}