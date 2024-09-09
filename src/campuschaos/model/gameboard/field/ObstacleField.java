package campuschaos.model.gameboard.field;

/**
 * Represents a field on the game board that acts as an obstacle.
 * This type of field is not jumpable but is accessible by players.
 * @author uktup
 */
public class ObstacleField extends GameField {
    /**
     * Constructs an {@code ObstacleField} instance with the specified visual signature.
     *
     * @param signature a {@code String} representing the visual signature of the obstacle field
     */
    public ObstacleField(String signature) {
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

    @Override
    public boolean canObstacleorOrPlayerBePLaced() {
        return false;
    }

    @Override
    public boolean isPartOfTheTown() {
        return false;
    }
}
