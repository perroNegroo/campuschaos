package campuschaos.gameboard.field;

import campuschaos.game.pleyer.Player;
import campuschaos.game.pleyer.figure.Figure;
import campuschaos.program.session.SessionManager;

/**
 * Abstract class representing a field in a town within the campuschaos.commandhandler.game.
 * Provides common functionality for fields that are associated with a town.
 * Implements the {@code Field} interface.
 * @author uktup
 */
public abstract class TownField implements Field {

    protected String signature;
    protected Player playerOnTheField = null;
    protected Figure figureOnTheField = null;

    @Override
    public String signatureDisplay() {
        Player currentplayer = SessionManager.getActiveSession().getGame().getCurrentPlayer();
        if (playerOnTheField == null) {
            //System.out.print(signature);
            return signature;
        }
        if (playerOnTheField == currentplayer) {
            // imprimir el numero de figura en la celda
            //System.out.print(figureOnTheField.getFigureId().charAt(1));
            return String.valueOf(figureOnTheField.getFigureId().charAt(1));
        }
        if (playerOnTheField != null && playerOnTheField != currentplayer) {
            //System.out.print(playerOnTheField.getPlayerId().toUpperCase());

        }
        return playerOnTheField.getPlayerId().toUpperCase();
    }

    @Override
    public abstract boolean isItJumpable();

    @Override
    public abstract boolean isItAccessible();

    /**
     * Retrieves the player currently occupying the field.
     *
     * @return the {@code Player} object representing the player on the field, or {@code null}
     *         if no player is currently on the field
     */
    public Player getPlayerOnTheField() {
        return playerOnTheField;
    }

    /**
     * Sets the player currently occupying the field.
     *
     * @param playerOnTheField the {@code Player} object representing the player to be set
     *                         on the field, or {@code null} to remove any player from the field
     */
    public void setPlayerOnTheField(Player playerOnTheField) {
        this.playerOnTheField = playerOnTheField;
    }

    /**
     * Retrieves the figure currently occupying the field.
     *
     * @return the {@code Figure} object representing the figure on the field, or {@code null}
     *         if no figure is currently on the field
     */
    public Figure getFigureOnTheField() {
        return figureOnTheField;
    }

    /**
     * Sets the figure currently occupying the field.
     *
     * @param figureOnTheField the {@code Figure} object representing the figure to be set
     *                         on the field, or {@code null} to remove any figure from the field
     */
    public void setFigureOnTheField(Figure figureOnTheField) {
        this.figureOnTheField = figureOnTheField;
    }

}