package campuschaos.commandhandler;

import campuschaos.commandhandler.orders.GameOrder;
import campuschaos.commandhandler.orders.Show;
import campuschaos.commandhandler.orders.Rematch;
import campuschaos.commandhandler.orders.RollDice;
import campuschaos.commandhandler.orders.move.MoveObstacle;
import campuschaos.commandhandler.orders.NewFigure;
import campuschaos.commandhandler.orders.skipturn.SkipTurn;
import campuschaos.commandhandler.orders.CurrentPlayer;
import campuschaos.commandhandler.orders.move.NewMove;

import campuschaos.commandhandler.orders.DeleteSession;
import campuschaos.commandhandler.orders.ShowSession;
import campuschaos.commandhandler.orders.StartSession;
import campuschaos.commandhandler.orders.SwitchSession;
import campuschaos.commandhandler.orders.Help;

import java.util.Arrays;
import java.util.Scanner;

/**
 * Handles command input and executes corresponding actions.
 * @author uktup
 */
public class CommandHandler {
    private static final String COMMAND_HELP = "help";
    private static final String COMMAND_SHOW = "show";
    private static final String COMMAND_REMATCH = "rematch";
    private static final String COMMAND_MOVE = "move";
    private static final String OBSTACLE = "obstacle";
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
    private static final String ERROR_COMMAND_AVAILABILITY = "Error, %s command is not available in the current state of the game.%n";
    private static final String ERROR_COMMAND_ARGUMENTS = "Error, %s command arguments are incorrect.%n";
    private static final String ERROR_COMMAND = "Error, %s is not available or arguments are incorrect.%n";
    private static final String SPACE = " ";

    /**
     * Starts the command handling process.
     * Continuously reads user input, processes commands, and executes corresponding actions.
     */
    public void start() {
        Scanner scanner = new Scanner(System.in);
        String commandInput;

        while (true) {
            commandInput = scanner.nextLine().trim();
            if (COMMAND_QUIT.equals(commandInput)) {
                break;
            }
            executeCommand(commandInput);
        }

        scanner.close();
    }

    private void executeCommand(String commandInput) {
        String[] parts = commandInput.split(SPACE);
        String command = "";
        String[] arguments = {};

        if (parts.length == 1) {
            command = parts[0];
        } else if (parts.length > 1 && COMMAND_MOVE.equals(parts[0]) && !OBSTACLE.equals(parts[1])) {
            command = COMMAND_MOVE;
            arguments = Arrays.copyOfRange(parts, 1, parts.length);
        } else if (parts.length > 1) {
            command = parts[0] + SPACE + parts[1];
            arguments = Arrays.copyOfRange(parts, 2, parts.length);
        }

        executeBasedOnCommand(command, arguments);
    }

    private void executeBasedOnCommand(String command, String[] arguments) {
        switch (command) {
            case COMMAND_HELP -> executeCommandWithArguments(new Help(), arguments);
            case COMMAND_SHOW -> executeCommandWithArguments(new Show(), arguments);
            case COMMAND_REMATCH -> executeCommandWithArguments(new Rematch(), arguments);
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

    private void executeCommandWithArguments(GameOrder commandExecutor, String[] arguments) {
        if (!errorHandler(commandExecutor, arguments)) {
            return;
        }
        commandExecutor.execute(arguments);
        /*
        if (commandExecutor.availability() && commandExecutor.argumentsTester(arguments)) {
            commandExecutor.execute(arguments);
        } else {
            System.out.printf(ERROR_COMMAND, commandExecutor.getClass().getSimpleName());
        }
         */
    }
    private boolean errorHandler(GameOrder commandExecutor, String[] arguments) {
        if (!commandExecutor.availability()) {
            System.out.printf(ERROR_COMMAND_AVAILABILITY, commandExecutor.getClass().getSimpleName());
            return false;
        }
        if (!commandExecutor.argumentsTester(arguments)) {
            System.out.printf(ERROR_COMMAND_ARGUMENTS, commandExecutor.getClass().getSimpleName());
            return false;
        }
        return true;
    }
}


