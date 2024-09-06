package campuschaos.commandhandler;

import campuschaos.game.orders.GameOrder;
import campuschaos.game.orders.Show;
import campuschaos.game.orders.Rematch;
import campuschaos.game.orders.RollDice;
import campuschaos.game.orders.move.MoveObstacle;
import campuschaos.game.orders.NewFigure;
import campuschaos.game.orders.skipturn.SkipTurn;
import campuschaos.game.orders.CurrentPlayer;
import campuschaos.game.orders.move.NewMove;

import campuschaos.program.orders.DeleteSession;
import campuschaos.program.orders.ShowSession;
import campuschaos.program.orders.StartSession;
import campuschaos.program.orders.SwitchSession;
import campuschaos.program.orders.Help;

import java.util.Arrays;
import java.util.Scanner;

/**
 * Handles command input and executes corresponding actions.
 * @author uktup
 */
public class SupplementCommandHandler {

    // Constants for messages
    private static final String COMMAND_HELP = "help";
    private static final String COMMAND_SHOW = "show";
    private static final String COMMAND_REMATCH = "rematch";
    private static final String COMMAND_MOVE = "move";
    private static final String COMMAND_START_SESSION = "start session";
    private static final String COMMAND_DELETE_SESSION = "delete session";
    private static final String COMMAND_SHOW_SESSION = "show session";
    private static final String COMMAND_SWITCH_SESSION = "switch session";
    private static final String COMMAND_ROLL_DICE = "roll dice";
    private static final String COMMAND_NEW_FIGURE = "new figure";
    private static final String COMMAND_MOVE_OBSTACLE = "move obstacle";
    private static final String COMMAND_CURRENT_PLAYER = "current player";
    private static final String COMMAND_SKIP_TURN = "skip turn";
    private static final String COMMAND_QUIT = "quit";
    private static final String ERROR_UNKNOWN_COMMAND = "Error, Unknown command: ";
    private static final String ERROR_COMMAND = "Error, %s is not available or arguments are incorrect.%n";

    /**
     * Starts the command handling process.
     * Continuously reads user input, processes commands, and executes corresponding actions.
     */
    public void start() {
        Scanner scanner = new Scanner(System.in);
        String commandInput;

        while (true) {
            commandInput = scanner.nextLine().trim();
            if (COMMAND_QUIT.equalsIgnoreCase(commandInput)) {
                break;
            }
            executeCommand(commandInput);
        }

        scanner.close();
    }

    private void executeCommand(String commandInput) {
        String[] parts = commandInput.split(" ");
        String cm = "";
        String[] arguments = {};

        if (parts.length == 1) {
            cm = parts[0];
        } else if (parts.length > 1 && "move".equals(parts[0]) && !"obstacle".equals(parts[1])) {
            cm = COMMAND_MOVE;
            arguments = Arrays.copyOfRange(parts, 1, parts.length);
        } else if (parts.length > 1) {
            cm = parts[0] + " " + parts[1];
            arguments = Arrays.copyOfRange(parts, 2, parts.length);
        }

        executeBasedOnCommand(cm, arguments);
    }

    // Handles the execution logic for each command
    private void executeBasedOnCommand(String command, String[] arguments) {
        switch (command) {
            case COMMAND_HELP -> executeCommandWithAvailability(new Help());
            case COMMAND_SHOW -> executeCommandWithAvailability(new Show());
            case COMMAND_REMATCH -> executeCommandWithAvailability(new Rematch());
            case COMMAND_MOVE -> executeCommandWithArguments(new NewMove(), arguments);
            case COMMAND_START_SESSION -> new StartSession().execute(arguments);
            case COMMAND_DELETE_SESSION -> executeCommandWithArguments(new DeleteSession(), arguments);
            case COMMAND_SHOW_SESSION -> executeCommandWithArguments(new ShowSession(), arguments);
            case COMMAND_SWITCH_SESSION -> executeCommandWithArguments(new SwitchSession(), arguments);
            case COMMAND_ROLL_DICE -> executeCommandWithArguments(new RollDice(), arguments);
            case COMMAND_NEW_FIGURE -> executeCommandWithArguments(new NewFigure(), arguments);
            case COMMAND_MOVE_OBSTACLE -> executeCommandWithArguments(new MoveObstacle(), arguments);
            case COMMAND_CURRENT_PLAYER -> executeCommandWithArguments(new CurrentPlayer(), arguments);
            case COMMAND_SKIP_TURN -> executeCommandWithArguments(new SkipTurn(), arguments);
            default -> System.out.println(ERROR_UNKNOWN_COMMAND + command);
        }
    }

    private void executeCommandWithAvailability(GameOrder commandExecutor) {
        if (commandExecutor.availability() && commandExecutor.argumentsTester(null)) {
            commandExecutor.execute(null);
        } else {
            System.out.printf(ERROR_COMMAND, commandExecutor.getClass().getSimpleName());
        }
    }

    private void executeCommandWithArguments(GameOrder commandExecutor, String[] arguments) {
        if (commandExecutor.availability() && commandExecutor.argumentsTester(arguments)) {
            commandExecutor.execute(arguments);
        } else {
            System.out.printf(ERROR_COMMAND, commandExecutor.getClass().getSimpleName());
        }
    }
}


