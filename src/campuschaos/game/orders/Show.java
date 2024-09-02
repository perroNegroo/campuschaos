package campuschaos.game.orders;

import campuschaos.gameboard.field.Field;
import campuschaos.program.session.Session;
import campuschaos.program.session.SessionManager;


/**
 * The {@code Show} class implements the {@code GameOrder} interface to handle the
 * action of displaying the current game board. This class is responsible for printing
 * the gameboard to the console, providing a visual representation of the game's state.
 * @author uktup
 */
public class Show implements GameOrder {

    @Override
    public void execute(String[] arguments) {
        Session currentSession = SessionManager.getActiveSession();
        Field[][] gameBoard = currentSession.getGame().getGameBoard();
        gameBoardPrinter(gameBoard);

    }

    @Override
    public boolean argumentsTester(String[] arguments) {
        return true;
    }

    @Override
    public boolean availability() {
        Session currentsession = SessionManager.getActiveSession();
        return currentsession != null;
    }

    private void gameBoardPrinter(Field[][] gameBoard) {
        String[] printableGameboard = new String[gameBoard.length];
        int rowIndex = 0;
        for (Field[] row: gameBoard) {
            StringBuilder printableRow = new StringBuilder();
            for (Field cell: row) {
                printableRow.append(cell.signatureDisplay());
            }
            printableGameboard[rowIndex] = String.valueOf(printableRow);
            rowIndex++;
        }

        for (String row : printableGameboard) {
            System.out.println(keepLeadingSpaces(row));
        }
    }

    private String keepLeadingSpaces(String input) {
        // Find the number of leading spaces
        int leadingSpaces = 0;
        while (leadingSpaces < input.length() && Character.isWhitespace(input.charAt(leadingSpaces))) {
            leadingSpaces++;
        }
        // Remove trailing spaces from the substring that starts after the leading spaces
        String trimmedString = input.substring(leadingSpaces).replaceAll("\\s+$", "");
        // Reconstruct the string with leading spaces
        return " ".repeat(leadingSpaces) + trimmedString;
    }
}
