package campuschaos.model.game.player;

import campuschaos.model.game.player.figure.Figure;

import java.util.ArrayList;



/**
 * The {@code Player} class represents a player in the game, managing their figures and actions.
 * Each player is identified by a unique player ID.
 * @author uktup
 */
public class Player {
    private static final int MAX_BOUND_NUMBER_OF_PLAYERS = 6;
    private final String playerId;
    private final ArrayList<Figure> figures = new ArrayList<>();
    private final ArrayList<Figure> figuresOnAction = new ArrayList<>();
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
        return new ArrayList<>(this.figures);
    }
    /**
     * removes the first figure on figure.
     * @return deletes and return the first figure in figures
     */
    public Figure removeTheFirstFigureInFigures() {
        return this.figures.remove(0);
    }
    /**
     * adds a figure in the list figures.
     * @param figure that is going to be added in the list figures
     */
    public void addFigureInFigures(Figure figure) {
        this.figures.add(figure);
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
        return new ArrayList<>(this.figuresOnAction);
        //return figuresOnAction;
    }

    /**
     * adds a figure in the list figuresOnAction.
     * @param figure that is going to be added in the list figures
     */
    public void addFigureInFiguresOnAction(Figure figure) {
        this.figuresOnAction.add(figure);
    }
    /**
     * removes a figure in the list figuresOnAction.
     * @param figure that is going to be removed in the list figures
     */
    public void removeFigureInFiguresOnAction(Figure figure) {
        this.figuresOnAction.remove(figure);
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
        for (int figureId = 1; figureId < MAX_BOUND_NUMBER_OF_PLAYERS; figureId++) {
            figures.add(new Figure((playerId + figureId), startRowNumber, startColumnNumber));
        }
    }
}

