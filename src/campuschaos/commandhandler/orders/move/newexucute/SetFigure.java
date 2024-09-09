package campuschaos.commandhandler.orders.move.newexucute;

import campuschaos.model.game.player.Player;
import campuschaos.model.game.player.figure.Figure;

import campuschaos.model.gameboard.field.EndField;
import campuschaos.model.gameboard.field.Field;
import campuschaos.model.gameboard.field.GameField;
import campuschaos.model.session.SessionManager;

/**
 * Utility class for setting a game figure on a new cell on the game board.
 * Handles any field-specific actions, such as triggering the win condition
 * if the figure reaches an EndField.
 * @author uktup
 */
public final class SetFigure {
    private static final String WINNING_MESSAGE = "Player %s has won!%n";

    private SetFigure() { }

    /**
     * Moves a figure to the specified position on the game board and handles
     * any field-specific actions, such as winning the game if the figure reaches an EndField.
     *
     * @param newPosition the new row and column position of the figure.
     * @param figureId the ID of the figure to move.
     */
    public static void setFigureOnTheNewCell(int[] newPosition, String figureId) {
        int newRowPosition = newPosition[0];
        int newColPosition = newPosition[1];
        //Field[][] gameBoard = SessionManager.getActiveSession().getGame().getGameBoard();
        //Field newCell = gameBoard[newRowPosition][newColPosition];
        Field newCell = SessionManager.getActiveSession().getGame().getCell(newRowPosition, newColPosition);
        Player currentPlayer = SessionManager.getActiveSession().getGame().getCurrentPlayer();
        Figure chosenFigure = currentPlayer.getSpecificFigureOnAction(figureId.toLowerCase());
        chosenFigure.assignRowAndColumnNumber(newRowPosition, newColPosition);
        if (newCell instanceof GameField gameField) {
            setPlayerAndFigureOnField(gameField, currentPlayer, chosenFigure);
        }

        if (newCell instanceof EndField endField) {
            handleWinningCondition(endField, currentPlayer, chosenFigure);
        }
    }

    private static void setPlayerAndFigureOnField(GameField field, Player player, Figure figure) {
        field.setPlayerOnTheField(player);
        field.setFigureOnTheField(figure);
    }

    private static void handleWinningCondition(EndField endField, Player player, Figure figure) {
        endField.setPlayerOnTheField(player);
        endField.setFigureOnTheField(figure);
        endField.setItAWinner(true);
        SessionManager.getActiveSession().getGame().getTurn().setDidSomeoneWin(true);

        String currentPlayerId = player.getPlayerId().toUpperCase();
        System.out.printf(WINNING_MESSAGE, currentPlayerId);
    }
}
