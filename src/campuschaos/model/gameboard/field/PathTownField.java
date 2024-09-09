package campuschaos.model.gameboard.field;

/**
 * Represents a field on the game-board that combines the characteristics of a town field
 * with a path. This field type is used to denote locations that are part of a town.
 * @author uktup
 */
public class PathTownField extends GameField {
    /**
     * Constructs a {@code PathTownField} instance with the specified visual signature.
     *
     * @param signature a {@code String} representing the visual signature of the path town field
     */
    public PathTownField(String signature) {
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
        return true;
    }
}
