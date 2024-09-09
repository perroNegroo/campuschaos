package campuschaos.commandhandler.orders.move;


import campuschaos.commandhandler.orders.GameOrder;
import campuschaos.commandhandler.orders.move.movetests.NewObstaclePosition;
import campuschaos.commandhandler.orders.move.movetests.ValidDirections;

import campuschaos.model.gameboard.field.Field;
import campuschaos.model.gameboard.field.ObstacleField;
import campuschaos.model.gameboard.field.ObstacleTownField;
import campuschaos.model.gameboard.field.PathField;
import campuschaos.model.gameboard.field.PathTownField;
import campuschaos.model.session.Session;
import campuschaos.model.session.SessionManager;


/**
 * The {@code MoveObstacle} class implements the {@code GameOrder} interface to handle the
 * movement of obstacles on the game board. This class is responsible for executing the
 * command to move an obstacle, validating arguments, and determining the availability of
 * the command.
 * @author uktup
 */
public class MoveObstacle implements GameOrder {
    private static final String OBSTACLE_SIGNATURE = "O";
    private static final int MAX_VALID_ARGUMENTS_LENGTH = 4;
    @Override
    public void execute(String[] directions) {
        obstacleSetter(new NewObstaclePosition().valid(directions));
        SessionManager.getActiveSession().getGame().getTurn().setObstacleDoesNotNeedToBeMoved(true);
        SessionManager.getActiveSession().getGame().gameLoop();
    }

    @Override
    public boolean argumentsTester(String[] arguments) {

        if (arguments.length != 2 && arguments.length != MAX_VALID_ARGUMENTS_LENGTH) {
            return false;
        }

        if (!new ValidDirections().valid(arguments)) {
            return false;
        }

        int[] targetPosition = new NewObstaclePosition().valid(arguments);
        Field targetCell = SessionManager.getActiveSession().getGame().getCell(targetPosition[0], targetPosition[1]);

        return targetCell.canObstacleBePLaced();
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
        boolean doObstacleNeedToMove = currentSession.getGame().getTurn().isObstacleDoesNotNeedToBeMoved();
        return !doObstacleNeedToMove;
    }
    private void obstacleSetter(int [] newPosition) {
        int rowPosition = newPosition[0];
        int colPosition = newPosition[1];
        //Field[][] gameBoard = SessionManager.getActiveSession().getGame().getGameBoard();
        Field gameBoard = SessionManager.getActiveSession().getGame().getCell(rowPosition, colPosition);
        if (gameBoard instanceof PathField) {
            gameBoard = new ObstacleField(OBSTACLE_SIGNATURE);
        }
        if (gameBoard instanceof PathTownField) {
            gameBoard = new ObstacleTownField(OBSTACLE_SIGNATURE.toLowerCase());
        }
    }

}
