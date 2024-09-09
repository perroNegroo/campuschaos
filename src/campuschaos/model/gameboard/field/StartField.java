package campuschaos.model.gameboard.field;

/**
 * Represents a starting field in the game board.
 * This field may contain a player or a figure and has specific attributes related to its role in the game.
 * It implements the {@link Field} interface, providing functionality to display its signature and check its properties.
 * @author uktup
 */
public class StartField extends GameField {

    /**
     * Constructs a {@code StartField} instance with the specified visual signature.
     *
     * @param signature a {@code String} representing the visual signature of the start field
     */
    public StartField(String signature) {
        this.signature = signature;
    }


    @Override
    public boolean isItJumpable() {
        return true;
    }


    @Override
    public boolean isItAccessible() {
        return false;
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
