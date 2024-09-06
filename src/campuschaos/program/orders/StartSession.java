package campuschaos.program.orders;

import campuschaos.game.orders.GameOrder;
import campuschaos.game.orders.Show;
import campuschaos.program.session.Session;
import campuschaos.program.session.SessionManager;
import campuschaos.txtmanager.GameBoardTestManager;
import campuschaos.txtmanager.MatrixFromFile;

import java.io.File;
import java.util.Set;
import java.util.regex.Pattern;

/**
 * Command for starting a new game session.
 * This class implements the {@code GameOrder} interface and provides functionality
 * to initialize and start a new session with specified parameters.
 * @author uktup
 */
public class StartSession implements GameOrder {
    private static final Set<String> VALID_PLAYERS_IDS = Set.of(
            "a", "b", "c", "d", "e", "g", "h", "i", "j", "k", "l", "m", "n", "q", "r", "s", "u", "v", "w", "x", "y"
    );
    private static final int MIN_ARGUMENTS_BOUND = 3;
    private static final int MAX_ARGUMENTS_BOUND = 4;
    private static final int MIN_PLAYERS_BOUND = 2;
    private static final int MAX_PLAYERS_BOUND = 21;
    private static final String ERR_FORMAT = "Error, %s%n";
    private static final String INVALID_SESSION_MESSAGE = "arguments to start a session are invalid";
    private static final String INVALID_BOARD_MESSAGE = "given board doesn't follow the requirements for the program";
    private static final String FORMAT_CURRENT_PLAYER = "It's player %s's turn.%n";
    private static final String FORMAT_BOARD_PRINTER = "\\s+$";
    private static final String FORMAT_VALID_ID = "[a-zA-Z0-9]*";
    private static final String DELIMITER = "";



    @Override
    public void execute(String[] arguments) {

        if (arguments(arguments)) {
            String id = arguments[0];
            String filePath = arguments[1];
            int numberOfPLayers = parseInteger(arguments[2]);
            Session session = new Session(id, filePath, numberOfPLayers);
            if (arguments.length == 4) {
                session.setSeed(parseLong(arguments[3]));
            }
            String[][] matrix = MatrixFromFile.matrixGenerator(filePath);

            if (GameBoardTestManager.gameBoardTester(matrix)) {
                SessionManager.setSession(id, session);
                SessionManager.setActiveSession(session);
                setterSessionNumber(session);

                Show show = new Show();
                show.execute(null);

                System.out.println(id);

                session.getGame().gameLoop();
                String currentPlayerId = SessionManager.getActiveSession().getGame().getCurrentPlayer().getPlayerId().toUpperCase();
                System.out.println("It's player " + currentPlayerId + "'s turn.");

            } else {
                for (String[] row: matrix) {
                    String formattedRow = String.join("", row);
                    formattedRow = formattedRow.replaceAll("\\s+$", "");
                    System.out.println(formattedRow);
                }

                System.out.println("Error, the board is not valid inside");
            }
        } else {
            if (arguments.length >= 3 && arguments.length <= 4) {

                String filePath = arguments[1];
                String[][] matrix = MatrixFromFile.matrixGenerator(filePath);
                for (String[] row: matrix) {
                    String formattedRow = String.join("", row);
                    formattedRow = formattedRow.replaceAll("\\s+$", "");
                    System.out.println(formattedRow);
                }
            }
            System.out.println("Error, the board is not valid outside");
        }

    }

    @Override
    public boolean argumentsTester(String[] arguments) {
        return arguments(arguments);
    }

    @Override
    public boolean availability() {
        return true;
    }

    private boolean arguments(String[] commandParts) {
        if (commandParts.length > 4 || commandParts.length < 3) {
            return false;
        }
        boolean validID = validID(commandParts[0]);
        boolean validPath = validPath(commandParts[1]);
        boolean validMaxPlayers = validMaxNumberOfPlayers(commandParts[1], commandParts[2]);

        if (commandParts.length == 4) {
            Long seed = validSeed(commandParts[3]);
            boolean validSeed = seed != null;
            return validID && validPath && validMaxPlayers && validSeed;
        }

        return validID && validPath && validMaxPlayers;
    }
    private Session createSession(String[] arguments, String id, String filePath, int numberOfPlayers) {
        Session session = new Session(id, filePath, numberOfPlayers);
        if (arguments.length == MAX_ARGUMENTS_BOUND) {
            session.setSeed(parseLong(arguments[MIN_ARGUMENTS_BOUND]));
        }
        return session;
    }

    private void setupSession(String id, Session session) {
        SessionManager.setSession(id, session);
        SessionManager.setActiveSession(session);
        setterSessionNumber(session);

        Show show = new Show();
        show.execute(null);
        System.out.println(id);
    }

    private void printSessionAndStartGame(Session session) {
        session.getGame().gameLoop();
        String currentPlayerId = SessionManager.getActiveSession().getGame().getCurrentPlayer().getPlayerId().toUpperCase();
        System.out.printf(FORMAT_CURRENT_PLAYER, currentPlayerId);
    }

    private void handleInvalidArguments(String[] arguments) {
        if (arguments.length >= MIN_ARGUMENTS_BOUND && arguments.length <= MAX_ARGUMENTS_BOUND) {
            String filePath = arguments[1];
            boardPrinter(filePath);
        }
        System.err.printf(ERR_FORMAT, INVALID_SESSION_MESSAGE);
    }

    private boolean validateArguments(String[] arguments) {
        return arguments != null && arguments.length >= MIN_ARGUMENTS_BOUND && arguments.length <= MAX_ARGUMENTS_BOUND;
    }

    private void boardPrinter(String filePath) {
        String[][] matrix = MatrixFromFile.matrixGenerator(filePath);
        for (String[] row: matrix) {
            String formattedRow = String.join(DELIMITER, row);
            formattedRow = formattedRow.replaceAll(FORMAT_BOARD_PRINTER, DELIMITER);
            System.out.println(formattedRow);
        }
    }

    private boolean validID(String id) {
        Pattern pattern = Pattern.compile(FORMAT_VALID_ID);
        boolean validPattern = pattern.matcher(id).matches();
        boolean uniqueID = !SessionManager.getSessions().containsKey(id);
        return validPattern && uniqueID;
    }

    private boolean validPath(String filePath) {
        File file = new File(filePath);
        return file.exists() && file.isFile();
    }
    private boolean validMaxNumberOfPlayers(String path, String givenNumberOfPlayers) {
        int numberOfPlayers = parseInteger(givenNumberOfPlayers);
        if (numberOfPlayers < MIN_PLAYERS_BOUND || numberOfPlayers > MAX_PLAYERS_BOUND) {
            return false;
        }
        int maxNumberOfPlayers = maxNumberOfPlayersCalculator(path);
        return numberOfPlayers <= maxNumberOfPlayers;
    }
    private int maxNumberOfPlayersCalculator(String path) {
        int maxNumberOfPlayers = 0;
        String[][] matrix = MatrixFromFile.matrixGenerator(path);
        for (String[] row: matrix) {
            for (String cell: row) {
                if (VALID_PLAYERS_IDS.contains(cell)) {
                    maxNumberOfPlayers++;
                }
            }
        }
        return maxNumberOfPlayers;
    }

    private Long validSeed(String possibleSeed) {
        return parseLong(possibleSeed);
    }

    private void setterSessionNumber(Session session) {
        SessionManager.increaseByOneNumberOfCreatedSessions();
        session.setSessionNumber(SessionManager.getNumberOfCreatedSessions());

    }

    private Long parseLong(String number) {
        try {
            return Long.parseLong(number);
        } catch (NumberFormatException e) {
            return Long.MIN_VALUE;
        }
    }
    private int parseInteger(String input) {
        try {
            return Integer.parseInt(input);
        } catch (NumberFormatException e) {
            return Integer.MIN_VALUE;
        }
    }
}
