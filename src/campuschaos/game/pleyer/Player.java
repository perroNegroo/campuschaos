package campuschaos.game.pleyer;

import campuschaos.game.pleyer.figure.Figure;

import java.util.ArrayList;



/**
 * The {@code Player} class represents a player in the campuschaos.commandhandler.game, managing their figures, actions,
 * and the last die roll. Each player is identified by a unique player ID.
 * @author uktup
 */
public class Player {

    private final String playerId;
    private Integer lastDieRolled = null;
    private ArrayList<Figure> figures = new ArrayList<>();
    private ArrayList<Figure> figuresOnAction = new ArrayList<>();
    private final int startRowNumber;
    private final int startColNumber;

    /**
     * Constructs a new {@code Player} with the specified ID and starting position for their figures.
     *
     * @param playerId the unique identifier for the player
     * @param startRowNumber the starting row number for the player's figures
     * @param startColumnNumber the starting column number for the player's figures
     */
    public Player(String playerId, int startRowNumber, int startColumnNumber) {
        this.playerId = playerId;
        figuresCreator(playerId, startRowNumber, startColumnNumber);
        this.startRowNumber = startRowNumber;
        this.startColNumber = startColumnNumber;

    }

    /**
     * Returns the value of the last die rolled by this player.
     *
     * @return the last die roll value, or {@code null} if the die has not been rolled
     */
    public Integer getLastDieRolled() {
        return lastDieRolled;
    }

    /**
     * Sets the value of the last die rolled by this player.
     *
     * @param lastDieRolled the new die roll value
     */
    public void setLastDieRolled(Integer lastDieRolled) {
        this.lastDieRolled = lastDieRolled;
    }

    /**
     * Returns the unique identifier of this player.
     *
     * @return the player's ID
     */
    public String getPlayerId() {
        return playerId;
    }

    /**
     * Returns the list of figures belonging to this player.
     *
     * @return an {@code ArrayList} of the player's figures
     */
    public ArrayList<Figure> getFigures() {
        return figures;
    }

    /**
     * Removes a figure from the player's list of figures at the specified index.
     *
     * @param index the index of the figure to be removed
     */
    public void removeFigure(int index) {
        figures.remove(index);
    }

    /**
     * Retrieves a specific figure that is currently in action, identified by its ID.
     *
     * @param id the ID of the figure to retrieve
     * @return the {@code Figure} with the specified ID, or {@code null} if no such figure is found
     */
    public Figure getSpecificFigureOnAction(String id) {
        for (Figure figure : figuresOnAction) {
            if (figure.getFigureId().equalsIgnoreCase(id)) {
                return figure;
            }
        }
        return null;
    }

    /**
     * Returns the list of figures that are currently in action for this player.
     *
     * @return an {@code ArrayList} of the player's figures that are in action
     */
    public ArrayList<Figure> getFiguresOnAction() {
        return figuresOnAction;
    }

    /**
     * Sets the list of figures that are currently in action for this player.
     *
     * @param figuresOnAction the new list of figures in action
     */
    public void setFiguresOnAction(ArrayList<Figure> figuresOnAction) {
        this.figuresOnAction = figuresOnAction;
    }
    /**
     * Returns the start position of the player.
     *
     * @return start Position Column
     */
    public int getStartColNumber() {
        return startColNumber;
    }

    /**
     * Returns the start position of the player.
     *
     * @return start Position Row
     */
    public int getStartRowNumber() {
        return startRowNumber;
    }

    /**
     * Creates the player's figures based on the provided starting position.
     * Each player has a set of figures identified by the player ID followed by a number.
     *
     * @param playerId the unique identifier of the player
     * @param startRowNumber the starting row number for the figures
     * @param startColumnNumber the starting column number for the figures
     */
    private void figuresCreator(String playerId, int startRowNumber, int startColumnNumber) {
        for (int i = 1; i < 6; i++) {
            figures.add(new Figure((playerId + i), startRowNumber, startColumnNumber));
        }
    }
}

