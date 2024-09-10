package campuschaos.commandhandler.orders.move.movetests;

import campuschaos.model.session.SessionManager;

import static campuschaos.commandhandler.orders.move.movetests.LegalPath.updatedPosition;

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
        for (int index = 0; index < directions.length; index += 2) {
            int numberOfSteps = parseInteger(directions[index]);
            int[] targetObstaclePosition = updatedPosition(directions[index + 1],
                    targetObstacleRowPosition, targetObstacleColPosition, numberOfSteps);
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
