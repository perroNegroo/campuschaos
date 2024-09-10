package campuschaos.commandhandler.orders;

import campuschaos.model.gameboard.field.Field;
import campuschaos.model.session.Session;
import campuschaos.model.session.SessionManager;


/**
 * The {@code Show} class implements the {@code GameOrder} interface to handle the
 * action of displaying the current game board. This class is responsible for printing
 * the game-board to the console, providing a visual representation of the game's state.
 * @author uktup
 */
public class Show implements GameOrder {
    private static final String EMPTY_CELL_SIGNATURE = " ";

    @Override
    public void execute(String[] arguments) {
        gameBoardPrinter();
    }

    @Override
    public boolean argumentsTester(String[] arguments) {
        return arguments.length == 0;
    }

    @Override
    public boolean availability() {
        Session currentsession = SessionManager.getActiveSession();
        return currentsession != null;
    }

    private void gameBoardPrinter() {
        Field[][] gameBoard = SessionManager.getActiveSession().getGame().getGameBoardCopy();

        for (Field[] row : gameBoard) {
            String rowOutput = buildRowOutput(row);
            System.out.println(rowOutput);
        }
    }

    private String buildRowOutput(Field[] row) {
        StringBuilder rowBuilder = new StringBuilder();
        for (Field cell : row) {
            rowBuilder.append(cell.signatureDisplay());
        }
        return keepLeadingSpaces(rowBuilder.toString());
    }

    private String keepLeadingSpaces(String input) {
        int leadingSpaces = countLeadingSpaces(input);
        String trimmedString = input.trim();
        return EMPTY_CELL_SIGNATURE.repeat(leadingSpaces) + trimmedString;
    }

    private int countLeadingSpaces(String input) {
        int count = 0;
        while (count < input.length() && Character.isWhitespace(input.charAt(count))) {
            count++;
        }
        return count;
    }

}
