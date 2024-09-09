package campuschaos.model.gameboard.field;

import campuschaos.model.game.player.Player;
import campuschaos.model.game.player.figure.Figure;
import campuschaos.model.session.SessionManager;

/**
 * Abstract base class for fields on the game board. Implements the {@code Field} interface
 * and provides common functionality for all types of game fields. This class manages the
 * visual signature of the field, and tracks the player and figure currently occupying the field.
 *
 * @author uktup
 */
public abstract class GameField implements Field {
    protected String signature;
    protected Player playerOnTheField = null;
    protected Figure figureOnTheField = null;
    protected boolean isObstacleOnTheField = false;

    @Override
    public String signatureDisplay() {
        Player currentplayer = SessionManager.getActiveSession().getGame().getCurrentPlayer();
        if (playerOnTheField == null) {
            return signature;
        }
        if (playerOnTheField == currentplayer) {
            return String.valueOf(figureOnTheField.getFigureId().charAt(1));
        }
        return playerOnTheField.getPlayerId().toUpperCase();


    }
    @Override
    public abstract boolean isItJumpable();

    @Override
    public abstract boolean isItAccessible();

    @Override
    public abstract boolean canObstacleorOrPlayerBePLaced();
    @Override
    public abstract boolean isPartOfTheTown();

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

    /**
     *  checks if there is a player on the cell.
     * @return {@code true} if playerOnTheField is not null
     */
    public boolean isPlayerOnTheField() {
        return playerOnTheField != null;
    }

    /**
     * Retrieves if three is an Obstacle on the Field.
     * @return {@code true} if there is an obstacle
     */
    public boolean isObstacleOnTheField() {
        return isObstacleOnTheField;
    }

    /**
     * Sets true or false if there is an Obstacle on the Field.
     * @param obstacleOnTheField represents if there is an Obstacle on the field.
     */
    public void setObstacleOnTheField(boolean obstacleOnTheField) {
        isObstacleOnTheField = obstacleOnTheField;
    }

}
