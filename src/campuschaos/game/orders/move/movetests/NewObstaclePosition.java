package campuschaos.game.orders.move.movetests;

import campuschaos.program.session.SessionManager;

/**
 * The {@code NewObstaclePosition} class implements the {@code MoveTest} interface,
 * providing a method to calculate the new position of an obstacle based on a series of directions.
 * @author uktup
 */
public class NewObstaclePosition implements MoveTest {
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
            switch (direction) {
                case "up":
                    targetObstacleRowPosition -= numberOfSteps;
                    break;
                case "down":
                    targetObstacleRowPosition += numberOfSteps;
                    break;
                case "left":
                    targetObstacleColPosition -= numberOfSteps;
                    break;
                case "right":
                    targetObstacleColPosition += numberOfSteps;
                    break;
                default:
                    break;
            }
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
