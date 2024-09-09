package campuschaos.model.gameboard.field;

/**
 * Represents a field on the game board that is designated as a path.
 * This type of field allows for player movement and can be used to navigate
 * between different parts of the game board.
 * @author uktup
 */
public class PathField extends GameField {

    /**
     * Constructs a {@code PathField} instance with the specified visual signature.
     *
     * @param signature a {@code String} representing the visual signature of the path field
     */
    public PathField(String signature) {
        this.signature = signature;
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
        return playerOnTheField == null;
    }

    @Override
    public boolean isPartOfTheTown() {
        return false;
    }
}
