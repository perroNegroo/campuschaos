package campuschaos.game.orders;

/**
 * The {@code GameOrder} interface defines the structure for executing commands
 * within a campuschaos.commandhandler.game. Implementations of this interface should handle specific campuschaos.commandhandler.game
 * orders, including validating arguments and checking command availability.
 * @author uktup
 */
public interface GameOrder {

    /**
     * Executes the campuschaos.commandhandler.game order based on the provided arguments.
     *
     * @param arguments an array of {@code String} arguments required to execute the command
     */
    void execute(String[] arguments);

    /**
     * Tests the validity of the provided arguments for the command.
     *
     * @param arguments an array of {@code String} arguments to be validated
     * @return {@code true} if the arguments are valid, {@code false} otherwise
     */
    boolean argumentsTester(String[] arguments);

    /**
     * Checks whether the command is currently available for execution.
     *
     * @return {@code true} if the command is available, {@code false} otherwise
     */
    boolean availability();
}

