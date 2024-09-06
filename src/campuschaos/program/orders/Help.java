package campuschaos.program.orders;

import campuschaos.game.orders.GameOrder;
import campuschaos.game.orders.CurrentPlayer;
import campuschaos.game.orders.Rematch;
import campuschaos.game.orders.RollDice;
import campuschaos.game.orders.NewFigure;
import campuschaos.game.orders.Show;
import campuschaos.game.orders.skipturn.SkipTurn;

import campuschaos.game.orders.move.MoveObstacle;
import campuschaos.game.orders.move.NewMove;

import java.util.Map;
import java.util.TreeMap;

/**
 * Command for displaying help information.
 * This class implements the {@code GameOrder} interface.
 * @author uktup
 */
public class Help implements GameOrder {
    private enum Command {
        CURRENT_PLAYER("Displays the current player's turn.", "CurrentPlayer"),
        DELETE_SESSION("Deletes the current session.", "DeleteSession"),
        HELP("Displays this help message.", "Help"),
        MOVE("Moves the player in the specified direction.", "Move"),
        MOVE_OBSTACLE("Moves the obstacle to a new position.", "MoveObstacle"),
        NEW_FIGURE("Creates a new figure for the player.", "NewFigure"),
        REMATCH("Starts a rematch of the current game.", "Rematch"),
        ROLL_DICE("Rolls the dice to determine movement.", "RollDice"),
        SHOW("Shows the current state of the game.", "Show"),
        SHOW_SESSION("Displays information about the current session.", "ShowSession"),
        SKIP_TURN("Skips the current player's turn.", "SkipTurn"),
        START_SESSION("Starts a new game session.", "StartSession"),
        SWITCH_SESSION("Switches to a different game session.", "SwitchSession"),
        QUIT("Ends the execution of the game", "Quit");

        private final String description;
        private final String className;

        Command(String description, String className) {
            this.description = description;
            this.className = className;
        }

        public String getDescription() {
            return description;
        }

        public String getClassName() {
            return className;
        }
    }
    private static final String TARGET_DELIMITER = "_";
    private static final String DELIMITER = " ";
    private static final String FORMAT = "%s: %s%n";
    private final TreeMap<String, Command> commands = new TreeMap<>();
    private void printHelp() {
        for (Map.Entry<String, Command> entry : commands.entrySet()) {
            Command command = entry.getValue();
            if (isCommandAvailable(command)) {
                System.out.printf(FORMAT, entry.getKey(), command.getDescription());
            }
        }
    }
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
        CurrentPlayer currentPlayer = new CurrentPlayer();
        NewFigure newFigure = new NewFigure();
        Rematch rematch = new Rematch();
        RollDice rollDice = new RollDice();
        Show show = new Show();
        SkipTurn skipTurn = new SkipTurn();
        NewMove move = new NewMove();
        MoveObstacle moveObstacle = new MoveObstacle();
        DeleteSession deleteSession = new DeleteSession();
        ShowSession showSession = new ShowSession();
        Quit quit = new Quit();
        Help help = new Help();
        StartSession startSession = new StartSession();
        SwitchSession switchSession = new SwitchSession();
        return switch (command) {
            case CURRENT_PLAYER -> currentPlayer.availability();
            case NEW_FIGURE -> newFigure.availability();
            case REMATCH ->  rematch.availability();
            case ROLL_DICE -> rollDice.availability();
            case SHOW -> show.availability();
            case SKIP_TURN -> skipTurn.availability();
            case MOVE -> move.availability();
            case MOVE_OBSTACLE -> moveObstacle.availability();
            case DELETE_SESSION -> deleteSession.availability();
            case HELP -> help.availability();
            case  QUIT -> quit.availability();
            case  SHOW_SESSION -> showSession.availability();
            case START_SESSION -> startSession.availability();
            case SWITCH_SESSION -> switchSession.availability();
            default -> true;
        };
    }
}
