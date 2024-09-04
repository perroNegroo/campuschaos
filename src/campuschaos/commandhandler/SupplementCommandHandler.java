package campuschaos.commandhandler;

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
import java.util.Objects;
import java.util.Scanner;
/**
 * Handles command input and executes corresponding actions.
 * @author uktup
 */

public class SupplementCommandHandler {
    private enum Command {
        HELP,
        SHOW,
        REMATCH,
        MOVE,
        START_SESSION,
        DELETE_SESSION,
        SHOW_SESSION,
        SWITCH_SESSION,
        ROLL_DICE,
        NEW_FIGURE,
        MOVE_OBSTACLE,
        CURRENT_PLAYER,
        SKIP_TURN,
        UNKNOWN;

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
            if (commandInput.equals("quit")) {
                break;
            }
            executeCommand(commandInput);
        }

        scanner.close();
    }

    private void executeCommand(String commandInput) {
        String[] parts = commandInput.split(" ");
        Command command = Command.UNKNOWN;
        String[] arguments = new String[0];
        if (parts.length == 1) {
            command = Command.fromString(parts[0]);
        } else if (parts.length > 1 && Objects.equals(parts[0], "move") && !Objects.equals(parts[1], "obstacle")) {
            command = Command.MOVE;
            arguments = Arrays.copyOfRange(parts, 1, parts.length);
        } else if (parts.length > 1) {
            String action = parts[0] + " " + parts[1];
            command = Command.fromString(action);
            arguments = Arrays.copyOfRange(parts, 2, parts.length);
        }
        switch (command) {
            case HELP:
                handleHelp();
                break;
            case SHOW:
                handleShow();
                break;
            case REMATCH:
                handleRematch();
                break;
            case MOVE:
                handleMove(arguments);
                break;
            case START_SESSION:
                handleStartSession(arguments);
                break;
            case DELETE_SESSION:
                handleDeleteSession(arguments);
                break;
            case SHOW_SESSION:
                handleShowSession(arguments);
                break;
            case SWITCH_SESSION:
                handleSwitchSession(arguments);
                break;
            case ROLL_DICE:
                handleRollDice(arguments);
                break;
            case NEW_FIGURE:
                handleNewFigure(arguments);
                break;
            case MOVE_OBSTACLE:
                handleMoveObstacle(arguments);
                break;
            case CURRENT_PLAYER:
                handleCurrentPlayer(arguments);
                break;
            case SKIP_TURN:
                handleSkipTurn(arguments);
                break;
            case UNKNOWN:
            default:
                System.out.println("Error, Unknown command: " + commandInput);
                break;
        }
    }

    private void handleHelp() {
        Help help = new Help();
        help.execute(null);
    }

    private void handleShow() {
        Show show = new Show();
        if (show.availability() && show.argumentsTester(null)) {
            show.execute(null);
        } else {
            System.out.println("Error, show is not avaliable or areguments are incorrect");
        }
    }

    private void handleRematch() {
        Rematch rematch = new Rematch();
        if (rematch.availability() && rematch.argumentsTester(null)) {
            rematch.execute(null);
        } else {
            System.out.println("Error, rematch is not avaliable or areguments are incorrect");
        }
    }

    private void handleMove(String[] arguments) {
        NewMove move = new NewMove();
        if (move.availability() && move.argumentsTester(arguments))  {
            move.execute(arguments);
        }  else {
            System.out.println("Error, move is not avaliable or areguments are incorrect");
        }
    }

    private void handleStartSession(String[] arguments) {
        StartSession newSession = new StartSession();
        newSession.execute(arguments);
        /*
        if (newSession.availability() && newSession.argumentsTester(arguments)) {
            newSession.execute(arguments);
        } else {
            System.out.println("Error, start session is not avaliable or areguments are incorrect");
        }
         */
    }

    private void handleDeleteSession(String[] arguments) {
        DeleteSession deleteSession = new DeleteSession();
        if (deleteSession.availability() && deleteSession.argumentsTester(arguments)) {
            deleteSession.execute(arguments);
        } else {
            System.out.println("Error, delete session is not avaliable or areguments are incorrect");
        }
    }

    private void handleShowSession(String[] arguments) {
        ShowSession showSession = new ShowSession();
        if (showSession.availability() && showSession.argumentsTester(arguments)) {
            showSession.execute(arguments);
        } else {
            System.out.println("Error, show session is not avaliable or areguments are incorrect");
        }
    }

    private void handleSwitchSession(String[] arguments) {
        SwitchSession switchSession = new SwitchSession();
        if (switchSession.availability() && switchSession.argumentsTester(arguments)) {
            switchSession.execute(arguments);
        } else {
            System.out.println("Error, switch session is not avaliable or areguments are incorrect");
        }
    }

    private void handleRollDice(String[] arguments) {
        RollDice rollDice = new RollDice();
        if (rollDice.availability() && rollDice.argumentsTester(arguments)) {
            rollDice.execute(arguments);
        } else {
            System.out.println("Error, roll dice is not avaliable or areguments are incorrect");
        }
    }

    private void handleNewFigure(String[] arguments) {
        NewFigure newFigure = new NewFigure();
        if (newFigure.availability() && newFigure.argumentsTester(arguments)) {
            newFigure.execute(arguments);
        } else {
            System.out.println("Error, new figure is not avaliable or areguments are incorrect");
        }
    }

    private void handleMoveObstacle(String[] arguments) {
        MoveObstacle moveObstacle = new MoveObstacle();
        if (moveObstacle.availability() && moveObstacle.argumentsTester(arguments)) {
            moveObstacle.execute(arguments);
        } else {
            System.out.println("Error, move obstacle is not available or arguments are incorrect");
        }

    }

    private void handleCurrentPlayer(String[] arguments) {
        CurrentPlayer currentPlayer = new CurrentPlayer();
        if (currentPlayer.availability() && currentPlayer.argumentsTester(arguments)) {
            currentPlayer.execute(null);
        } else {
            System.out.println("Error, current player is not available or arguments are incorrect");
        }
    }

    private void handleSkipTurn(String[] arguments) {
        SkipTurn skipTurn = new SkipTurn();
        if (skipTurn.availability() && skipTurn.argumentsTester(arguments)) {
            skipTurn.execute(null);
        } else {
            System.out.println("Error, skip turn is not available or arguments are incorrect");
        }

    }
}

