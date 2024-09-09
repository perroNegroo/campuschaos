package campuschaos.model.gameboard.field;


/**
 * Represents a field on the game board that provides a special security function.
 * This field type may be used to denote areas with specific rules or protections
 * within the game, influencing player actions or interactions.
 * @author uktup
 */
public class SecurityField extends GameField {
    /**
     * Constructs a {@code SecurityField} instance with the specified visual signature.
     *
     * @param signature a {@code String} representing the visual signature of the security field
     */
    public SecurityField(String signature) {
        this.signature = signature;
    }

    @Override
    public boolean isItJumpable() {
        return true;
    }

    @Override
    public boolean isItAccessible() {
        return playerOnTheField == null;
    }

    @Override
    public boolean canObstacleorOrPlayerBePLaced() {
        return false;
    }

    @Override
    public boolean isPartOfTheTown() {
        return false;
    }
}
