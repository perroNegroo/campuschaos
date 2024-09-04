package campuschaos.gameboard.field;

import campuschaos.game.pleyer.figure.Figure;

import java.util.ArrayList;
import java.util.Objects;

/**
 * The {@code ForestField} class implements the {@code Field} interface to represent a
 * special type of field on the campuschaos.commandhandler.game board that is categorized as a forest field.
 * This field can have its own visual signature and provides information about its
 * properties, such as whether it is jumpable or accessible.
 * @author uktup
 */
public class ForestField implements Field {
    private final String signature;

    private ArrayList<Figure> figuresInTheForest = new ArrayList<>();
    /**
     * Constructs a {@code ForestField} with the specified signature.
     *
     * @param signature a {@code String} representing the visual signature of the forest field
     */
    public ForestField(String signature) {
        this.signature = signature;
    }

    @Override
    public String signatureDisplay() {
        if (figuresInTheForest.isEmpty()) {
            //System.out.print(signature);
            return signature;
        } else {
            //System.out.print(signature.toUpperCase());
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
     * Sets the list of figures that are currently located in the forest.
     *
     * @param figuresInTheForest an {@code ArrayList<Figure>} containing the figures to be set
     *                           in the forest
     */
    public void setFiguresInTheForest(ArrayList<Figure> figuresInTheForest) {
        this.figuresInTheForest = figuresInTheForest;
    }

    /**
     * remove  a figure on the list by a given figure Id.
     * @param figureId
     */
    public void removeFigureinTheForest(String figureId) {
        figuresInTheForest.removeIf(figure -> Objects.equals(figure.getFigureId(), figureId));
    }
}
