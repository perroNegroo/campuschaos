package campuschaos.game.pleyer.figure;

/**
 * The {@code Figure} class represents a campuschaos.commandhandler.game piece or figure within the campuschaos.commandhandler.game.
 * Each figure has a unique ID and tracks its current and starting positions
 * on the campuschaos.commandhandler.game board.
 * @author uktup
 */
public class Figure {

    private final String figureId;
    private Integer rowNumberCurrentPosition;
    private Integer columnNumberCurrentPosition;
    private final int rowNumberStartPosition;
    private final int columnNumberStartPosition;

    /**
     * Constructs a new {@code Figure} with the specified ID and starting position.
     *
     * @param id the unique identifier for the figure
     * @param rowNumberStartPosition the starting row number for the figure
     * @param columnNumberStartPosition the starting column number for the figure
     */
    public Figure(String id, int rowNumberStartPosition, int columnNumberStartPosition) {
        this.figureId = id;
        this.rowNumberStartPosition = rowNumberStartPosition;
        this.columnNumberStartPosition = columnNumberStartPosition;
    }

    /**
     * Assigns the current position of the figure on the board.
     *
     * @param rowNumberCurrentPosition the current row number of the figure
     * @param columnNumberCurrentPosition the current column number of the figure
     */
    public void assignRowAndColumnNumber(int rowNumberCurrentPosition, int columnNumberCurrentPosition) {
        this.rowNumberCurrentPosition = rowNumberCurrentPosition;
        this.columnNumberCurrentPosition = columnNumberCurrentPosition;
    }

    /**
     * Returns the unique identifier of the figure.
     *
     * @return the figure's ID
     */
    public String getFigureId() {
        return figureId;
    }

    /**
     * Returns the current row position of the figure.
     *
     * @return the current row number, or {@code null} if the position is not set
     */
    public int getRowNumberCurrentPosition() {
        return rowNumberCurrentPosition;
    }

    /**
     * Returns the current column position of the figure.
     *
     * @return the current column number, or {@code null} if the position is not set
     */
    public int getColumnNumberCurrentPosition() {
        return columnNumberCurrentPosition;
    }

    /**
     * Returns the starting row position of the figure.
     *
     * @return the starting row number
     */
    public int getRowNumberStartPosition() {
        return rowNumberStartPosition;
    }

    /**
     * Returns the starting column position of the figure.
     *
     * @return the starting column number
     */
    public int getColumnNumberStartPosition() {
        return columnNumberStartPosition;
    }
}

