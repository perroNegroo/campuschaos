package campuschaos.commandhandler.programorders;

import campuschaos.commandhandler.orders.GameOrder;
import campuschaos.commandhandler.orders.CurrentPlayer;
import campuschaos.commandhandler.orders.Rematch;
import campuschaos.commandhandler.orders.RollDice;
import campuschaos.commandhandler.orders.NewFigure;
import campuschaos.commandhandler.orders.Show;
import campuschaos.commandhandler.orders.skipturn.SkipTurn;

import campuschaos.commandhandler.orders.move.MoveObstacle;
import campuschaos.commandhandler.orders.move.NewMove;

import java.util.Map;
import java.util.TreeMap;

/**
 * Command for displaying help information.
 * This class implements the {@code GameOrder} interface.
 * @author uktup
 */
public class Help implements GameOrder {
    private enum Command {
        CURRENT_PLAYER("Displays the current player's turn."),
        DELETE_SESSION("Deletes the current session."),
        HELP("Displays this help message."),
        MOVE("Moves the player in the specified direction."),
        MOVE_OBSTACLE("Moves the obstacle to a new position."),
        NEW_FIGURE("Creates a new figure for the player."),
        REMATCH("Starts a rematch of the current game."),
        ROLL_DICE("Rolls the dice to determine movement."),
        SHOW("Shows the current state of the game board."),
        SHOW_SESSION("Displays information about the current session."),
        SKIP_TURN("Skips the current player's turn."),
        START_SESSION("Starts a new game session."),
        SWITCH_SESSION("Switches to a different game session."),
        QUIT("Ends the execution of the game");

        private final String description;

        Command(String description) {
            this.description = description;
        }
        public String getDescription() {
            return description;
        }

    }
    private static final String TARGET_DELIMITER = "_";
    private static final String DELIMITER = " ";
    private static final String FORMAT = "%s: %s%n";
    private final TreeMap<String, Command> commands = new TreeMap<>();
    @Override
    public void execute(String[] arguments) {
        commandHelp();
        printHelp();
    }

    @Override
    public boolean argumentsTester(String[] arguments) {
        return arguments.length == 0;
    }

    @Override
    public boolean availability() {
        return true;
    }
    private void printHelp() {
        for (Map.Entry<String, Command> entry : commands.entrySet()) {
            Command command = entry.getValue();
            if (isCommandAvailable(command)) {
                System.out.printf(FORMAT, entry.getKey(), command.getDescription());
            }
        }
    }

    private void commandHelp() {
        for (Command command : Command.values()) {
            commands.put(formatCommandName(command.name()), command);
        }
    }
    // Convert command name to a user-friendly format
    private String formatCommandName(String commandName) {
        return commandName.toLowerCase().replace(TARGET_DELIMITER, DELIMITER);
    }

    // Check if a command is available
    private boolean isCommandAvailable(Command command) {
        return switch (command) {
            case CURRENT_PLAYER -> new CurrentPlayer().availability();
            case NEW_FIGURE -> new NewFigure().availability();
            case REMATCH ->  new Rematch().availability();
            case ROLL_DICE -> new RollDice().availability();
            case SHOW -> new Show().availability();
            case SKIP_TURN -> new SkipTurn().availability();
            case MOVE -> new NewMove().availability();
            case MOVE_OBSTACLE -> new MoveObstacle().availability();
            case DELETE_SESSION -> new DeleteSession().availability();
            case HELP -> new Help().availability();
            case QUIT -> new Quit().availability();
            case SHOW_SESSION -> new ShowSession().availability();
            case START_SESSION -> new StartSession().availability();
            case SWITCH_SESSION -> new SwitchSession().availability();
            default -> true;
        };
    }
}
