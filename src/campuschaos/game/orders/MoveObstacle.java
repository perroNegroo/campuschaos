package campuschaos.game.orders;


import campuschaos.gameboard.field.Field;
import campuschaos.gameboard.field.ObstacleField;
import campuschaos.gameboard.field.PathField;
import campuschaos.gameboard.field.PathTownField;
import campuschaos.gameboard.field.ObstacletownField;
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
        obstacleSetter(newPosition(directions));

        // poner en turn la varable en true

        SessionManager.getActiveSession().getGame().getTurn().setObstacleDoesNotNeedToBeMoved(true);

        // correr el gameLoop

        SessionManager.getActiveSession().getGame().gameLoop();

    }
    @Override
    public boolean argumentsTester(String[] arguments) {
        return false;
    }

    @Override
    public boolean availability() {
        return false;
    }

    private void obstacleSetter(int [] newPosition) {
        int rowPosition = newPosition[0];
        int colPosition = newPosition[1];
        Field[][] gameBoard = SessionManager.getActiveSession().getGame().getGameBoard();
        if (gameBoard[rowPosition][colPosition] instanceof PathField) {
            gameBoard[rowPosition][colPosition] = new ObstacleField("O");
        }
        if (gameBoard[rowPosition][colPosition] instanceof PathTownField) {
            gameBoard[rowPosition][colPosition] = new ObstacletownField("o");
        }
    }

    private int[] newPosition(String[] directions) {
        int newRowPosition = SessionManager.getActiveSession().getGame().getTurn().getObstaclePosition()[0];
        int newColPosition = SessionManager.getActiveSession().getGame().getTurn().getObstaclePosition()[1];


        // poner este method qu es igual al de move en una calse y llamarlo respectivamente
        for (int index = 0; index < directions.length; index += 2) {
            String direction = directions[index + 1];
            int numberOfSteps = parseInteger(directions[index]);
            switch (direction) {
                case "up":
                    newRowPosition -= numberOfSteps;
                    break;
                case "down":
                    newRowPosition += numberOfSteps;
                    break;
                case "left":
                    newColPosition -= numberOfSteps;
                    break;
                case "right":
                    newColPosition += numberOfSteps;
                    break;
                default:
                    break;

            }
        }
        /*
        System.out.println("New Obstacle row Position: " + newRowPosition);
        System.out.println("New Obstacle row Position: " + newColPosition);

         */
        return new int[] {newRowPosition, newColPosition};
    }

    private int parseInteger(String input) {
        try {
            return Integer.parseInt(input);
        } catch (NumberFormatException e) {
            return Integer.MIN_VALUE;
        }
    }


}
