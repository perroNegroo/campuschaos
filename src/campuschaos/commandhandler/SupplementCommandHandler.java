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
    private static final String ERROR_UNKNOWN_COMMAND = "Error, Unknown command: ";
    private static final String ERROR_COMMAND = "Error, %s is not available or arguments are incorrect.%n";

    private enum Command {
        HELP, SHOW, REMATCH, MOVE, START_SESSION, DELETE_SESSION, SHOW_SESSION, SWITCH_SESSION,
        ROLL_DICE, NEW_FIGURE, MOVE_OBSTACLE, CURRENT_PLAYER, SKIP_TURN, UNKNOWN;

        private static Command fromString(String commandStr) {
            return switch (commandStr.toLowerCase()) {
                case "help" -> HELP;
                case "show" -> SHOW;
                case "rematch" -> REMATCH;
                case "move" -> MOVE;
                case "start session" -> START_SESSION;
                case "delete session" -> DELETE_SESSION;
                case "show session" -> SHOW_SESSION;
                case "switch session" -> SWITCH_SESSION;
                case "roll dice" -> ROLL_DICE;
                case "new figure" -> NEW_FIGURE;
                case "move obstacle" -> MOVE_OBSTACLE;
                case "current player" -> CURRENT_PLAYER;
                case "skip turn" -> SKIP_TURN;
                default -> UNKNOWN;
            };
        }
    }

    /**
     * Starts the command handling process.
     * Continuously reads user input, processes commands, and executes corresponding actions.
     */
    public void start() {
        Scanner scanner = new Scanner(System.in);
        String commandInput;

        while (true) {
            commandInput = scanner.nextLine().trim();
            if ("quit".equalsIgnoreCase(commandInput)) {
                break;
            }
            executeCommand(commandInput);
        }

        scanner.close();
    }

    private void executeCommand(String commandInput) {
        String[] parts = commandInput.split(" ");
        Command command = Command.UNKNOWN;
        String[] arguments = {};

        if (parts.length == 1) {
            command = Command.fromString(parts[0]);
        } else if (parts.length > 1 && "move".equals(parts[0]) && !"obstacle".equals(parts[1])) {
            command = Command.MOVE;
            arguments = Arrays.copyOfRange(parts, 1, parts.length);
        } else if (parts.length > 1) {
            String action = parts[0] + " " + parts[1];
            command = Command.fromString(action);
            arguments = Arrays.copyOfRange(parts, 2, parts.length);
        }

        executeBasedOnCommand(command, arguments);
    }

    // Handles the execution logic for each command
    private void executeBasedOnCommand(Command command, String[] arguments) {
        switch (command) {
            case HELP -> executeCommandWithoutArguments(new Help());
            case SHOW -> executeCommandWithoutArguments(new Show());
            case REMATCH -> executeCommandWithoutArguments(new Rematch());
            case MOVE -> executeCommandWithArguments(new NewMove(), arguments);
            case START_SESSION -> new StartSession().execute(arguments);
            case DELETE_SESSION -> executeCommandWithArguments(new DeleteSession(), arguments);
            case SHOW_SESSION -> executeCommandWithArguments(new ShowSession(), arguments);
            case SWITCH_SESSION -> executeCommandWithArguments(new SwitchSession(), arguments);
            case ROLL_DICE -> executeCommandWithArguments(new RollDice(), arguments);
            case NEW_FIGURE -> executeCommandWithArguments(new NewFigure(), arguments);
            case MOVE_OBSTACLE -> executeCommandWithArguments(new MoveObstacle(), arguments);
            case CURRENT_PLAYER -> executeCommandWithArguments(new CurrentPlayer(), arguments);
            case SKIP_TURN -> executeCommandWithArguments(new SkipTurn(), arguments);
            default -> System.out.println(ERROR_UNKNOWN_COMMAND + command);
        }
    }

    private void executeCommandWithoutArguments(GameOrder commandExecutor) {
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


