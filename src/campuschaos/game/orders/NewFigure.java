package campuschaos.game.orders;

import campuschaos.game.pleyer.Player;
import campuschaos.game.pleyer.figure.Figure;
import campuschaos.gameboard.field.Field;
import campuschaos.gameboard.field.StartField;
import campuschaos.program.session.Session;
import campuschaos.program.session.SessionManager;


/**
 * The {@code NewFigure} class implements the {@code GameOrder} interface to handle the action of
 * introducing a new figure onto the campuschaos.commandhandler.game board. This class is responsible for executing the command
 * to place a new figure for the current player, managing the player's figures, and updating the campuschaos.commandhandler.game board.
 * @author uktup
 */
public class NewFigure implements GameOrder {

    @Override
    public void execute(String[] arguments) {
        Session currentSession = SessionManager.getActiveSession();
        Field[][] gameboard = currentSession.getGame().getGameBoard();
        Player currentPlayer = currentSession.getGame().getCurrentPlayer();
        Figure nextFigure = currentPlayer.getFigures().get(0);
        currentPlayer.getFigures().remove(0);

        // añadirla al mapa y

        int rowNumber = nextFigure.getRowNumberStartPosition();
        int colNumber = nextFigure.getColumnNumberStartPosition();
        StartField startPlayerField = (StartField) gameboard[rowNumber][colNumber];
        startPlayerField.setPlayerOnTheField(currentPlayer);
        startPlayerField.setFigureOnTheField(nextFigure);

        //  a als figuras en axion

        currentPlayer.getFiguresOnAction().add(nextFigure);


        // settear la posicion actual en la figura

        nextFigure.assignRowAndColumnNumber(rowNumber, colNumber);

        System.out.println(nextFigure.getFigureId().toUpperCase());
    }


    @Override
    public boolean argumentsTester(String[] arguments) {
        if (arguments.length != 0) {
            return false;
        }
        Player activePlayer = SessionManager.getActiveSession().getGame().getCurrentPlayer();
        int startRowPosition = activePlayer.getStartRowNumber();
        int startColPosition = activePlayer.getStartColNumber();
        Field startField = SessionManager.getActiveSession().getGame().getGameBoard()[startRowPosition][startColPosition];

        if (activePlayer.getFigures().isEmpty()) {
            return false;
        }
        if (startField instanceof StartField) {
            if (((StartField) startField).getPlayerOnTheField() != null) {
                return false;
            }
        }
        return true;
    }

    @Override
    public boolean availability() {
        Session currentsession = SessionManager.getActiveSession();
        if (currentsession == null || SessionManager.getActiveSession().getGame().getTurn().isDidSomeoneWin()) {
            return false;
        }
        return true;

    }
}
