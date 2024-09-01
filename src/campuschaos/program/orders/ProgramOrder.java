package campuschaos.program.orders;

/**
 * Interface for defining commands or actions within a campuschaos.commandhandler.program.
 * Each command must implement methods to execute the command, validate arguments,
 * and check availability.
 * @author uktup
 */
public interface ProgramOrder {
    /**
     * Executes the command with the provided arguments.
     *
     * @param arguments an array of {@code String} arguments for the command
     */
    void execute(String[] arguments);
    /**
     * Tests if the provided arguments are valid for the command.
     *
     * @param arguments an array of {@code String} arguments to be tested
     * @return {@code true} if the arguments are valid, {@code false} otherwise
     */
    boolean argumentsTester(String[] arguments);
    /**
     * Checks if the command is available for execution.
     *
     * @return {@code true} if the command can be executed, {@code false} otherwise
     */
    boolean availability();
}
