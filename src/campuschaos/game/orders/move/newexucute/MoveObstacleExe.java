package campuschaos.game.orders.move.newexucute;


import campuschaos.gameboard.field.Field;
import campuschaos.gameboard.field.ObstacleField;
import campuschaos.gameboard.field.ObstacleTownField;
import campuschaos.gameboard.field.PathTownField;
import campuschaos.gameboard.field.PathField;
import campuschaos.program.session.SessionManager;

/**
 * The {@code MoveObstacleExe} class provides utility methods for changing the type of cell
 * on the game board when an obstacle is moved.
 * @author uktup
 */
public final class MoveObstacleExe {
    private MoveObstacleExe() { }

    /**
     * Changes the type of the cell at the specified position on the game board. If the cell
     * contains an obstacle, it is converted to a path field, and the obstacle's position is updated.
     *
     * @param newRowPosition the row position of the cell to change.
     * @param newColPosition the column position of the cell to change.
     */
    public static void cellTypeChanger(int newRowPosition, int newColPosition) {
        Field[][] gameBoard = SessionManager.getActiveSession().getGame().getGameBoard();
        Field newCell = gameBoard[newRowPosition][newColPosition];
        SessionManager.getActiveSession().getGame().getTurn().setObstacleDoesNotNeedToBeMoved(false);
        if (newCell instanceof ObstacleField) {
            // aca ya se cambio el bool de Turn
            SessionManager.getActiveSession().getGame().getTurn().setObstaclePosition(newRowPosition, newColPosition);
            gameBoard[newRowPosition][newColPosition] = new PathField("P");
        }
        if (newCell instanceof ObstacleTownField) {
            // aca ya se cambio el bool de Turn
            SessionManager.getActiveSession().getGame().getTurn().setObstaclePosition(newRowPosition, newColPosition);
            gameBoard[newRowPosition][newColPosition] = new PathTownField("p");
        }
    }
}
