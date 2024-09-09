package campuschaos.model.gameboard.field;

import campuschaos.model.game.player.Player;
import campuschaos.model.game.player.figure.Figure;
import campuschaos.model.session.SessionManager;

/**
 * Represents a starting field in the campuschaos.commandhandler.game board.
 * This field may contain a player or a figure and has specific attributes related to its role in the campuschaos.commandhandler.game.
 * It implements the {@link Field} interface, providing functionality to display its signature and check its properties.
 * @author uktup
 */
public class StartField implements Field {
    private final String signature;
    private Player playerOnTheField = null;
    private Figure figureOnTheField = null;

    /**
     * Constructs a {@code StartField} instance with the specified visual signature.
     *
     * @param signature a {@code String} representing the visual signature of the start field
     */
    public StartField(String signature) {
        this.signature = signature;
    }


    @Override
    public String signatureDisplay() {
        Player currentplayer = SessionManager.getActiveSession().getGame().getCurrentPlayer();
        if (playerOnTheField == null) {
            //System.out.print(signature);
            return signature;
        }
        if (playerOnTheField == currentplayer) {
            //System.out.print(figureOnTheField.getFigureId().charAt(1));
            return String.valueOf(figureOnTheField.getFigureId().charAt(1));
        }
        if (playerOnTheField != null && playerOnTheField != currentplayer) {
            //System.out.print(playerOnTheField.getPlayerId().toUpperCase());
        }
        return playerOnTheField.getPlayerId().toUpperCase();

    }


    @Override
    public boolean isItJumpable() {
        return true;
    }


    @Override
    public boolean isItAccessible() {
        return false;
    }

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
