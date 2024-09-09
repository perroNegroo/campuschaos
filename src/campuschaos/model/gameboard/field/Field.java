package campuschaos.model.gameboard.field;

/**
 * The {@code Field} interface represents a cell or location on the game board.
 * It defines methods that each field must implement to provide information about its properties and
 * how it should be displayed or interacted with in the game.
 * @author uktup
 */
public interface Field {

    /**
     * Displays the signature or representation of the field.
     * This method is used to print the field's visual representation to the console
     * @return the signature to show to the user according to the state of the game.
     */
    String signatureDisplay();

    /**
     * A jumpable field allows game pieces or figures to jump over it based on the rules of the game.
     *
     * @return {@code true} if the field is jumpable; {@code false} otherwise
     */
    boolean isItJumpable();

    /**
     * Determines whether the field is accessible. An accessible field can be occupied or
     * entered by game pieces or figures based on the game's rules.
     *
     * @return {@code true} if the field is accessible; {@code false} otherwise
     */
    boolean isItAccessible();
    /**
     * Determines if an obstacle can be placed or not.
     * @return {@code true} if the field is accessible; {@code false} otherwise
     */
    boolean canObstacleorOrPlayerBePLaced();

    /**
     * Determines if a cell is part of the town.
     * @return {@code true} if the cell is in the town
     */
    boolean isPartOfTheTown();

}

