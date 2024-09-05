package campuschaos.gameboard.field;

import campuschaos.game.player.Player;
import campuschaos.game.player.figure.Figure;

/**
 * The {@code EndField} class implements the {@code Field} interface to represent a special
 * type of cell on the campuschaos.commandhandler.game board that signifies an end or goal. It is characterized by its
 * signature, the ability to hold a player or figure, and whether it is considered a winning
 * field.
 * @author uktup
 */
public class EndField implements Field {
    private String signature;
    private Player playerOnTheField = null;
    private boolean isItAWinner = false;
    private Figure figureOnTheField = null;
    /**
     * Constructs an {@code EndField} with the specified signature.
     *
     * @param signature a {@code String} representing the visual signature of the field
     */
    public EndField(String signature) {
        this.signature = signature;
    }

    @Override
    public String signatureDisplay() {
        if (figureOnTheField == null) {
            return signature;
            //System.out.print(signature);
        } else {
            //System.out.print(figureOnTheField.getFigureId().charAt(1));
            return String.valueOf(figureOnTheField.getFigureId().charAt(1));
        }

    }

    @Override
    public boolean isItJumpable() {
        return true;
    }

    @Override
    public boolean isItAccessible() {
        return true;
    }


    /**
     * Checks whether this end field represents a winning position.
     *
     * @return {@code true} if the field is a winning position; {@code false} otherwise
     */
    public boolean isItAWinner() {
        return isItAWinner;
    }

    /**
     * Sets whether this end field represents a winning position.
     *
     * @param itAWinner {@code true} if the field should be marked as a winning position;
     *                  {@code false} otherwise
     */
    public void setItAWinner(boolean itAWinner) {
        isItAWinner = itAWinner;
    }

    /**
     * Gets the {@code Player} currently occupying the end field.
     *
     * @return the {@code Player} on the field, or {@code null} if no player is on the field
     */
    public Player getPlayerOnTheField() {
        return playerOnTheField;
    }

    /**
     * Sets the {@code Player} to occupy the end field.
     *
     * @param playerOnTheField the {@code Player} to set on the field
     */
    public void setPlayerOnTheField(Player playerOnTheField) {
        this.playerOnTheField = playerOnTheField;
    }

    /**
     * Gets the {@code Figure} currently occupying the end field.
     *
     * @return the {@code Figure} on the field, or {@code null} if no figure is on the field
     */
    public Figure getFigureOnTheField() {
        return figureOnTheField;
    }

    /**
     * Sets the {@code Figure} to occupy the end field.
     *
     * @param figureOnTheField the {@code Figure} to set on the field
     */
    public void setFigureOnTheField(Figure figureOnTheField) {
        this.figureOnTheField = figureOnTheField;
    }
}
