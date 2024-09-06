package campuschaos.game.orders.move.newexucute;

import campuschaos.game.player.Player;
import campuschaos.game.player.figure.Figure;

import campuschaos.gameboard.field.Field;
import campuschaos.gameboard.field.GameField;
import campuschaos.gameboard.field.PathField;
import campuschaos.gameboard.field.PathTownField;
import campuschaos.gameboard.field.EndField;
import campuschaos.gameboard.field.SecurityField;
import campuschaos.program.session.SessionManager;

/**
 * Utility class for setting a game figure on a new cell on the game board.
 * @author uktup
 */
public final class SetFigure {
    private static final String WINNING_MESSAGE = "Player %s has won!%n";
    private SetFigure() { }
    /**
     * Moves a figure to the specified position on the game board and handles
     * any field-specific actions, such as winning the game if the figure reaches an EndField.
     *
     * @param newRowPosition the new row position of the figure.
     * @param newColPosition the new column position of the figure.
     * @param figureId the ID of the figure to move.
     */
    public static void setFigureOnTheNewCell(int newRowPosition, int newColPosition, String figureId) {
        Field[][] gameBoard = SessionManager.getActiveSession().getGame().getGameBoard();
        Field newCell = gameBoard[newRowPosition][newColPosition];
        Player currentPlayer = SessionManager.getActiveSession().getGame().getCurrentPlayer();
        Figure chosenFigure = currentPlayer.getSpecificFigureOnAction(figureId.toLowerCase());

        chosenFigure.assignRowAndColumnNumber(newRowPosition, newColPosition);

        if (newCell instanceof PathField) {
            ((GameField) newCell).setPlayerOnTheField(currentPlayer);
            ((GameField) newCell).setFigureOnTheField(chosenFigure);
        }
        if (newCell instanceof PathTownField) {
            ((GameField) newCell).setPlayerOnTheField(currentPlayer);
            ((GameField) newCell).setFigureOnTheField(chosenFigure);
        }
        if (newCell instanceof EndField) {
            ((EndField) newCell).setPlayerOnTheField(currentPlayer);
            ((EndField) newCell).setFigureOnTheField(chosenFigure);
            ((EndField) newCell).setItAWinner(true);
            SessionManager.getActiveSession().getGame().getTurn().setDidSomeoneWin(true);

            String currentPlayerId  = SessionManager.getActiveSession().getGame().getCurrentPlayer().getPlayerId().toUpperCase();
            System.out.printf(WINNING_MESSAGE, currentPlayerId);
        }
        if (newCell instanceof SecurityField) {
            ((SecurityField) newCell).setPlayerOnTheField(currentPlayer);
            ((SecurityField) newCell).setFigureOnTheField(chosenFigure);
        }
    }

}
