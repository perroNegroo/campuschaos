package campuschaos.model.gameboard.field;

/**
 * The {@code EmptyField} class implements the {@code Field} interface to represent an
 * empty or unoccupied cell on the campuschaos.commandhandler.game board. This field is characterized by its signature
 * and provides information on whether it is jumpable or accessible.
 * @author uktup
 */
public class EmptyField implements Field {
    private final String signature = " ";
    /**
     * Constructs an {@code EmptyField} with the specified signature.
     */
    public EmptyField() { }
    @Override
    public String signatureDisplay() {
        return signature;
    }

    @Override
    public boolean isItJumpable() {
        return false;
    }

    @Override
    public boolean isItAccessible() {
        return false;
    }
}
