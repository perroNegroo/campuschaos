package campuschaos.gameboard.field;

import campuschaos.game.pleyer.Player;
import campuschaos.game.pleyer.figure.Figure;
import campuschaos.program.session.SessionManager;

/**
 * Abstract base class for fields on the campuschaos.commandhandler.game board. Implements the {@code Field} interface
 * and provides common functionality for all types of campuschaos.commandhandler.game fields. This class manages the
 * visual signature of the field, and tracks the player and figure currently occupying the field.
 *
 * <p>Subclasses must provide concrete implementations for the methods
 * {@code isItJumpable()} and {@code isItAccessible()} to define the specific behavior
 * of different types of campuschaos.commandhandler.game fields.</p>
 * @author uktup
 */
public abstract class GameField implements Field {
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
     * Sets the visual signature of the field.
     *
     * @param signature a {@code String} representing the new visual signature to be set
     *                  for the field
     */
    public void setSignature(String signature) {
        this.signature = signature;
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
