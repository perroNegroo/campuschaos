package campuschaos.commandhandler.orders.move.movetests;

/**
 * The {@code MoveTest} interface defines a contract for validating a move or action.
 * Implementing classes will provide the logic to determine whether a move is valid.
 * @author uktup
 */
public interface MoveTest {

    /**
     * Determines if the move or action is valid.
     *
     * @param arguments is the specific arguments that are going to be tested.
     * @return {@code true} if the move is valid, {@code false} otherwise.
     */
    Object valid(String[] arguments);
}