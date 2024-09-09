package campuschaos.model.gameboard.field;

/**
 * Represents a field on the game board that combines the characteristics of a town field
 * with an obstacle. This field type is used to denote special locations on the game board
 * that are both part of a town and act as obstacles.
 * @author uktup
 */
public class ObstacleTownField extends GameField {
    /**
     * Constructs an {@code ObstacleTownField} instance with the specified visual signature.
     *
     * @param signature a {@code String} representing the visual signature of the obstacle town field
     */
    public ObstacleTownField(String signature) {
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
        return true;
    }
}
