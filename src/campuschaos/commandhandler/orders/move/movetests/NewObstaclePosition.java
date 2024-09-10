package campuschaos.commandhandler.orders.move.movetests;

import campuschaos.model.session.SessionManager;

import static campuschaos.commandhandler.orders.move.movetests.LegalPath.updatedPosition;

/**
 * The {@code NewObstaclePosition} class implements the {@code MoveTest} interface,
 * providing a method to calculate the new position of an obstacle based on a series of directions.
 * @author uktup
 */
public class NewObstaclePosition implements MoveTest {
    private static final String UP = "up";
    private static final String DOWN = "down";
    private static final String LEFT = "left";
    private static final String RIGHT = "right";
    @Override
    public int[] valid(String[] arguments) {
        return newPosition(arguments);
    }
    private int[] newPosition(String[] directions) {
        int targetObstacleRowPosition = SessionManager.getActiveSession().getGame().getTurn().getObstaclePosition()[0];
        int targetObstacleColPosition = SessionManager.getActiveSession().getGame().getTurn().getObstaclePosition()[1];
        // poner este method qu es igual al de move en una calse y llamarlo respectivamente
        for (int index = 0; index < directions.length; index += 2) {
            String direction = directions[index + 1];
            int numberOfSteps = parseInteger(directions[index]);
            /*
            switch (direction) {
                case UP:
                    targetObstacleRowPosition -= numberOfSteps;
                    break;
                case DOWN:
                    targetObstacleRowPosition += numberOfSteps;
                    break;
                case LEFT:
                    targetObstacleColPosition -= numberOfSteps;
                    break;
                case RIGHT:
                    targetObstacleColPosition += numberOfSteps;
                    break;
                default:
                    break;
            }
             */

            int[] targetObstaclePosition = updatedPosition(direction, targetObstacleRowPosition, targetObstacleColPosition, numberOfSteps);
            targetObstacleRowPosition = targetObstaclePosition[0];
            targetObstacleColPosition = targetObstaclePosition[1];

        }
        return new int[] {targetObstacleRowPosition, targetObstacleColPosition};
    }
    private int parseInteger(String input) {
        try {
            return Integer.parseInt(input);
        } catch (NumberFormatException e) {
            return Integer.MIN_VALUE;
        }
    }

}
