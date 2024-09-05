package campuschaos.game.orders;

import campuschaos.game.Game;
import campuschaos.game.pleyer.Player;
import campuschaos.game.pleyer.figure.Figure;
import campuschaos.gameboard.field.Field;
import campuschaos.gameboard.field.StartField;
import campuschaos.program.session.Session;
import campuschaos.program.session.SessionManager;


/**
 * The {@code NewFigure} class implements the {@code GameOrder} interface to handle the action of
 * introducing a new figure onto the game board. This class is responsible for executing the command
 * to place a new figure for the current player, managing the player's figures, and updating the game board.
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
        return arguments.length == 0;
    }

    @Override
    public boolean availability() {
        Session currentSession = SessionManager.getActiveSession();

        if (isSessionInvalid(currentSession)) {
            return false;
        }

        Player activePlayer = currentSession.getGame().getCurrentPlayer();

        if (isPlayerInactive(activePlayer)) {
            return false;
        }

        Field startField = getStartFieldForPlayer(activePlayer, currentSession.getGame());

        return isStartFieldAvailable(startField);
    }
    private boolean isSessionInvalid(Session session) {
        return session == null || session.getGame().getTurn().isDidSomeoneWin();
    }
    private boolean isPlayerInactive(Player player) {
        return player.getFigures().isEmpty();
    }
    private Field getStartFieldForPlayer(Player player, Game game) {
        int startRow = player.getStartRowNumber();
        int startCol = player.getStartColNumber();
        return game.getGameBoard()[startRow][startCol];
    }
    private boolean isStartFieldAvailable(Field startField) {
        return startField instanceof StartField && ((StartField) startField).getPlayerOnTheField() == null;
    }

}
