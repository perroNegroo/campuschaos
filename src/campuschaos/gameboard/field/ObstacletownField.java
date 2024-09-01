package campuschaos.gameboard.field;

/**
 * Represents a field on the campuschaos.commandhandler.game board that combines the characteristics of a town field
 * with an obstacle. This field type is used to denote special locations on the campuschaos.commandhandler.game board
 * that are both part of a town and act as obstacles.
 * @author uktup
 */
public class ObstacletownField extends TownField {
    /**
     * Constructs an {@code ObstacletownField} instance with the specified visual signature.
     *
     * @param signature a {@code String} representing the visual signature of the obstacle town field
     */
    public ObstacletownField(String signature) {
        this.signature = signature;
    }


    @Override
    public boolean isItJumpable() {
        return false;
    }

    @Override
    public boolean isItAccessible() {
        return true;
    }
}
