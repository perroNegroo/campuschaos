package campuschaos.commandhandler.orders.move.newexucute;


import campuschaos.model.gameboard.field.Field;
import campuschaos.model.gameboard.field.GameField;
import campuschaos.model.gameboard.field.StartField;
import campuschaos.model.gameboard.field.ForestField;

/**
 * The {@code StartingCellExecution} class provides a utility method for clearing the player and figure
 * from a starting cell on the game board. This class cannot be instantiated.
 * @author uktup
 */
public final class StartingCellExecution {

    private StartingCellExecution() { }
    /**
     * Clears the player and figure from the specified cell on the game board. This is used to
     * reset the state of the cell after a player or figure has moved.
     *
     * @param oldCell the cell to be cleared.
     * @param figureId gives the id of the current figure.
     */
    public static void startingCell(Field oldCell, String figureId) {
        if (oldCell.getClass().isInstance(GameField.class)) {
            ((GameField) oldCell).setPlayerOnTheField(null);
            ((GameField) oldCell).setFigureOnTheField(null);
        }
        /*
        if (oldCell instanceof GameField) {
            ((GameField) oldCell).setPlayerOnTheField(null);
            ((GameField) oldCell).setFigureOnTheField(null);
        }
         */
        if (oldCell instanceof StartField) {
            ((StartField) oldCell).setPlayerOnTheField(null);
            ((StartField) oldCell).setFigureOnTheField(null);
        }
        if (oldCell instanceof ForestField) {
            ((ForestField) oldCell).removeFigureInTheForest(figureId.toLowerCase());
        }
    }
}
