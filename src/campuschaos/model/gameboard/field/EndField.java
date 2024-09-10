package campuschaos.model.gameboard.field;

import campuschaos.model.game.player.Player;
import campuschaos.model.game.player.figure.Figure;

/**
 * The {@code EndField} class implements the {@code Field} interface to represent a special
 * type of cell on the game board that signifies an end or goal.
 * @author uktup
 */
public class EndField implements Field {
    private static final String SIGNATURE = "T";
    private boolean isItAWinner = false;
    private Figure figureOnTheField = null;

    /**
     * Constructs an {@code EndField} with the specified signature.
     */
    public EndField() { }

    @Override
    public String signatureDisplay() {
        if (figureOnTheField == null) {
            return SIGNATURE;
        } else {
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

    @Override
    public boolean canObstacleorOrPlayerBePLaced() {
        return false;
    }

    @Override
    public boolean isPartOfTheTown() {
        return false;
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
     * Sets the {@code Player} to occupy the end field.
     *
     * @param playerOnTheField the {@code Player} to set on the field
     */
    public void setPlayerOnTheField(Player playerOnTheField) {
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
