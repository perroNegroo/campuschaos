package campuschaos.gameboard.field;

/**
 * The {@code Field} interface represents a cell or location on the campuschaos.commandhandler.game board. It defines
 * methods that each field must implement to provide information about its properties and
 * how it should be displayed or interacted with in the campuschaos.commandhandler.game.
 * @author uktup
 */
public interface Field {

    /**
     * Displays the signature or representation of the field. This method is used to print
     * the field's visual representation to the console or graphical interface, indicating
     * its type or status.
     * @return the signature to show to the user acoording to the state of the game.
     */
    String signatureDisplay();

    /**
     * Determines whether the field is jumpable. A jumpable field allows campuschaos.commandhandler.game pieces or figures
     * to jump over it based on the rules of the campuschaos.commandhandler.game.
     *
     * @return {@code true} if the field is jumpable; {@code false} otherwise
     */
    boolean isItJumpable();

    /**
     * Determines whether the field is accessible. An accessible field can be occupied or
     * entered by campuschaos.commandhandler.game pieces or figures based on the campuschaos.commandhandler.game's rules.
     *
     * @return {@code true} if the field is accessible; {@code false} otherwise
     */
    boolean isItAccessible();
}

