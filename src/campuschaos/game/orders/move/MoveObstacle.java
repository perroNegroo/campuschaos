package campuschaos.game.orders.move;


import campuschaos.game.orders.GameOrder;
import campuschaos.game.orders.move.movetests.NewObstaclePosition;
import campuschaos.game.orders.move.movetests.ValidDirections;

import campuschaos.gameboard.field.Field;
import campuschaos.gameboard.field.ObstacleField;
import campuschaos.gameboard.field.ObstacleTownField;
import campuschaos.gameboard.field.PathField;
import campuschaos.gameboard.field.PathTownField;
import campuschaos.program.session.Session;
import campuschaos.program.session.SessionManager;


/**
 * The {@code MoveObstacle} class implements the {@code GameOrder} interface to handle the
 * movement of obstacles on the campuschaos.commandhandler.game board. This class is responsible for executing the
 * command to move an obstacle, validating arguments, and determining the availability of
 * the command.
 * @author uktup
 */
public class MoveObstacle implements GameOrder {

    @Override
    public void execute(String[] directions) {
        // probar cualque tipo de celda es la de caida y cambierle el tipo
        NewObstaclePosition newObstaclePosition = new NewObstaclePosition();
        obstacleSetter(newObstaclePosition.valid(directions));

        // poner en turn la varable en true

        SessionManager.getActiveSession().getGame().getTurn().setObstacleDoesNotNeedToBeMoved(true);

        // correr el gameLoop

        SessionManager.getActiveSession().getGame().gameLoop();

    }
    @Override
    public boolean argumentsTester(String[] arguments) {
        //test that lenght af the directions is bettween 2 and 4
        if (arguments.length != 2 && arguments.length != 4) {
            return false;
        }
        //test that up, down right and left are correct
        ValidDirections validDirections = new ValidDirections();
        if (!validDirections.valid(arguments)) {
            return false;
        }
        //probar que la position de target sea  accesible del gamepath or twonpath
        NewObstaclePosition newObstaclePosition = new NewObstaclePosition();
        int[] targetPosition = newObstaclePosition.valid(arguments);

        Field[][] gameBoard = SessionManager.getActiveSession().getGame().getGameBoard();
        Field targetCell = gameBoard[targetPosition[0]][targetPosition[1]];
        if (!targetCell.isItAccessible()) {
            return false;
        }
        //probar que no haya algun jugador en la celda de caida y no sea ni forest, ni zafe zone ni posisiones de salida y de entrada
        if (!(targetCell instanceof PathField) && !(targetCell instanceof PathTownField)) {
            return false;
        }
        if (targetCell instanceof PathField && ((PathField) targetCell).getPlayerOnTheField() != null) {
            return false;
        }
        if (targetCell instanceof PathTownField && ((PathTownField) targetCell).getPlayerOnTheField() != null) {
            return false;
        }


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
        boolean doObstacleNeedToMove = currentSession.getGame().getTurn().isObstacleDoesNotNeedToBeMoved();
        if (doObstacleNeedToMove) {
            return false;
        }

        return true;
    }

    private void obstacleSetter(int [] newPosition) {
        int rowPosition = newPosition[0];
        int colPosition = newPosition[1];
        Field[][] gameBoard = SessionManager.getActiveSession().getGame().getGameBoard();
        if (gameBoard[rowPosition][colPosition] instanceof PathField) {
            gameBoard[rowPosition][colPosition] = new ObstacleField("O");
        }
        if (gameBoard[rowPosition][colPosition] instanceof PathTownField) {
            gameBoard[rowPosition][colPosition] = new ObstacleTownField("o");
        }
    }






}
