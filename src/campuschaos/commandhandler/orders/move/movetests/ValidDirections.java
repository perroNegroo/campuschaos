package campuschaos.commandhandler.orders.move.movetests;

import java.util.HashSet;
import java.util.Set;

/**
 * The {@code ValidDirections} class implements the {@code MoveTest} interface,
 * providing a method to validate if a set of directions is valid.
 * @author uktup
 */
public class ValidDirections implements MoveTest {
    private static final String UP = "up";
    private static final String DOWN = "down";
    private static final String LEFT = "left";
    private static final String RIGHT = "right";
    @Override
    public Boolean valid(String[] arguments) {
        return allDirectionsAreValid(arguments);
    }
    private boolean allDirectionsAreValid(String[] directions) {
        final HashSet<String> validDirections = new HashSet<>(Set.of(UP, DOWN, LEFT, RIGHT));
        String lastDirection = "";
        for (int index = 1; index < directions.length; index += 2) {
            if (!validDirections.contains(directions[index])) {
                return false;
            }
            if (lastDirection.equals(directions[index])) {
                return false;
            }
            lastDirection = directions[index];
        }
        return true;
    }
}
