package campuschaos.model.gameboard.field;

import campuschaos.model.game.player.figure.Figure;

import java.util.ArrayList;
import java.util.Objects;

/**
 * The {@code ForestField} class implements the {@code Field} interface to represent a
 * special type of field on the game board that is categorized as a forest field.
 * This field can have its own visual signature and provides information about its
 * properties, such as whether it is jumpable or accessible.
 * @author uktup
 */
public class ForestField implements Field {
    private final String signature = "f";

    private ArrayList<Figure> figuresInTheForest = new ArrayList<>();
    /**
     * Constructs a {@code ForestField} with the specified signature.
     */
    public ForestField() { }

    @Override
    public String signatureDisplay() {
        if (figuresInTheForest.isEmpty()) {
            return signature;
        } else {
            return signature.toUpperCase();
        }

    }

    @Override
    public boolean isItJumpable() {
        return false;
    }

    @Override
    public boolean isItAccessible() {
        return false;
    }

    /**
     * Retrieves the list of figures currently located in the forest.
     *
     * @return an {@code ArrayList<Figure>} containing the figures in the forest
     */
    public ArrayList<Figure> getFiguresInTheForest() {
        return figuresInTheForest;
    }

    /**
     * remove a figure on the list by a given figure id.
     * @param figureId unique identifier from a figure
     */
    public void removeFigureInTheForest(String figureId) {
        figuresInTheForest.removeIf(figure -> Objects.equals(figure.getFigureId(), figureId));
    }
}
