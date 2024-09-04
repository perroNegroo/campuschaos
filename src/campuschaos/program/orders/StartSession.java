package campuschaos.program.orders;

import campuschaos.game.orders.Show;
import campuschaos.program.session.Session;
import campuschaos.program.session.SessionManager;
import campuschaos.txtmanager.GameBoardTestManager;
import campuschaos.txtmanager.MatrixFromFile;

import java.io.File;
import java.util.Set;
import java.util.regex.Pattern;

/**
 * Command for starting a new campuschaos.commandhandler.game session.
 * This class implements the {@code ProgramOrder} interface and provides functionality
 * to initialize and start a new session with specified parameters.
 * @author uktup
 */
public class StartSession implements ProgramOrder {

    @Override
    public void execute(String[] arguments) {
        String id = arguments[0];
        String filePath = arguments[1];
        int numberOfPLayers = parseInteger(arguments[2]);
        if (arguments(arguments)) {
            Session session = new Session(id, filePath, numberOfPLayers);
            if (arguments.length == 4) {
                session.setSeed(parseLong(arguments[3]));
            }
            String[][] matrix = MatrixFromFile.matrixGenerator(filePath);

            if (GameBoardTestManager.gameboardTester(matrix)) {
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

                System.out.println("Error, the board is not valid");
            }
        } else {
            String[][] matrix = MatrixFromFile.matrixGenerator(filePath);
            for (String[] row: matrix) {
                String formattedRow = String.join("", row);
                formattedRow = formattedRow.replaceAll("\\s+$", "");
                System.out.println(formattedRow);
            }

            System.out.println("Error, the board is not valid");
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

    private boolean validID(String id) {
        final String regex = "[a-zA-Z0-9]*";
        Pattern pattern = Pattern.compile(regex);
        boolean validpattern = pattern.matcher(id).matches();

        boolean uniqueID = !SessionManager.getSessions().containsKey(id);
        return validpattern && uniqueID;
    }

    private boolean validPath(String filePath) {
        File file = new File(filePath);
        boolean nonEmptyFile = file.exists() && file.isFile();
        return nonEmptyFile;
    }
    private boolean validMaxNumberOfPlayers(String path, String givenNumberOfPlayers) {
        final Set<String> validPLayersIds = Set.of(
                "a", "b", "c", "d", "e", "g", "h", "i", "j", "k", "l", "m", "n", "q", "r", "s", "u", "v", "w", "x", "y"
        );
        int numberOfPlayers = parseInteger(givenNumberOfPlayers);
        if (numberOfPlayers == 0) {
            return false;
        }

        int maxNumberOfPlayers = 0;
        String[][] matrix = MatrixFromFile.matrixGenerator(path);
        for (String[] row: matrix) {
            for (String cell: row) {
                if (validPLayersIds.contains(cell)) {
                    maxNumberOfPlayers++;
                }
            }
        }

        return numberOfPlayers <= maxNumberOfPlayers && numberOfPlayers >= 2 && maxNumberOfPlayers <= 21;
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
            // Attempt to parse the input string to an integer
            return Integer.parseInt(input);
        } catch (NumberFormatException e) {
            // Handle the case where the string is not a valid integer
            System.out.println("Invalid input: '" + input + "' is not a valid integer.");
            return Integer.MIN_VALUE; // Return null or handle the error as needed
        }
    }
}
