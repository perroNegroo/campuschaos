package campuschaos.commandhandler.orders;

import campuschaos.model.game.Game;
import campuschaos.model.game.player.Player;
import campuschaos.model.game.player.figure.Figure;
import campuschaos.model.gameboard.field.Field;
import campuschaos.model.gameboard.field.StartField;
import campuschaos.model.session.Session;
import campuschaos.model.session.SessionManager;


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
        Game currentGame = currentSession.getGame();
        Player currentPlayer = currentGame.getCurrentPlayer();
        Figure nextFigure = getNextFigure(currentPlayer);

        assert nextFigure != null; // it is already checked that nextFigure is not null
        placeFigureOnBoard(nextFigure, currentPlayer, currentGame.getGameBoard());
        currentPlayer.addFigureInFiguresOnAction(nextFigure);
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
    private Figure getNextFigure(Player player) {
        if (player.getFigures().isEmpty()) {
            return null;
        }
        return player.removeTheFirstFigureInFigures();
    }
    private void placeFigureOnBoard(Figure figure, Player player, Field[][] gameBoard) {
        int row = figure.getRowNumberStartPosition();
        int col = figure.getColumnNumberStartPosition();

        StartField startField = (StartField) SessionManager.getActiveSession().getGame().getCell(row, col);

        //StartField startField = (StartField) gameBoard[row][col];
        startField.setPlayerOnTheField(player);
        startField.setFigureOnTheField(figure);

        // Set the figure's current position on the board
        figure.assignRowAndColumnNumber(row, col);
    }
    private boolean isSessionInvalid(Session session) {
        return session == null || session.getGame().getTurn().didSomeoneWin();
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
