package campuschaos.commandhandler.orders.move.newexucute;

/*
import campuschaos.model.gameboard.field.Field;
import campuschaos.model.gameboard.field.ObstacleField;
import campuschaos.model.gameboard.field.ObstacleTownField;
import campuschaos.model.gameboard.field.PathTownField;
import campuschaos.model.gameboard.field.PathField;

 */
import campuschaos.model.session.SessionManager;

/**
 * The {@code MoveObstacleExe} class provides utility methods for changing the type of cell
 * on the game board when an obstacle is moved.
 * @author uktup
 */
public final class MoveObstacleExe {
    private static final String PATH_FIELD_SIGNATURE = "P";
    private static final String PATH_TOWN_FIELD_SIGNATURE = "p";
    private MoveObstacleExe() { }

    /**
     * Changes the type of the cell at the specified position on the game board. If the cell
     * contains an obstacle, it is converted to a path field, and the obstacle's position is updated.
     *
     * @param newPosition the row and column position of the cell to change.
     */
    public static void cellTypeChanger(int[] newPosition) {
        int newRowPosition = newPosition[0];
        int newColPosition = newPosition[1];
        SessionManager.getActiveSession().getGame().removeObstacle(newRowPosition, newColPosition);
        SessionManager.getActiveSession().getGame().getTurn().setObstaclePosition(newRowPosition, newColPosition);
        SessionManager.getActiveSession().getGame().getTurn().setObstacleDoesNotNeedToBeMoved(false);
        /*
        Field[][] gameBoard = SessionManager.getActiveSession().getGame().getGameBoard();
        Field newCell = gameBoard[newRowPosition][newColPosition];
        if (newCell instanceof ObstacleField) {
            SessionManager.getActiveSession().getGame().getTurn().setObstaclePosition(newRowPosition, newColPosition);
            gameBoard[newRowPosition][newColPosition] = new PathField(PATH_FIELD_SIGNATURE);
        }
        if (newCell instanceof ObstacleTownField) {
            SessionManager.getActiveSession().getGame().getTurn().setObstaclePosition(newRowPosition, newColPosition);
            gameBoard[newRowPosition][newColPosition] = new PathTownField(PATH_TOWN_FIELD_SIGNATURE);
        }

         */
    }
}
