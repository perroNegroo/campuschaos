package campuschaos.game.turn;



/**
 * The {@code Turn} class represents a single turn in the campuschaos.commandhandler.game, managing the state of
 * various actions such as rolling the die, moving the player, and handling obstacles.
 * It determines when a turn is completed based on these actions.
 * @author uktup
 */
public class Turn {

    private boolean didSomeoneWin = false;
    private boolean isTurnCompleted = false;
    private boolean obstacleDoesNotNeedToBeMoved = true;
    private boolean didTheDieRolled = false;
    private boolean didThePlayerMoved = false;
    private Integer dieValue = null;
    private Integer[] obstaclePosition = new Integer[] {null, null};

    /**
     * Retrieves the current position of the obstacle.
     *
     * @return an array with two elements representing the row and column of the obstacle
     */
    public Integer[] getObstaclePosition() {
        return obstaclePosition;
    }

    /**
     * Sets the position of the obstacle on the board.
     *
     * @param rowPosition the row position of the obstacle
     * @param colPosition the column position of the obstacle
     */
    public void setObstaclePosition(Integer rowPosition, Integer colPosition) {
        obstaclePosition[0] = rowPosition;
        obstaclePosition[1] = colPosition;
        obstacleDoesNotNeedToBeMoved = false;
    }

    /**
     * Checks if the current turn is completed. A turn is considered completed if
     * the die has been rolled, the player has moved, and there is no obstacle
     * that needs to be moved.
     *
     * @return {@code true} if the turn is completed, {@code false} otherwise
     */
    public boolean isTurnCompleted() {
        //System.out.println("didTheDieRolled: " + didTheDieRolled);
        //System.out.println("didThePlayerMoved: " + didThePlayerMoved);
        //System.out.println("obstacleDoesNotNeedToBeMoved: " + obstacleDoesNotNeedToBeMoved);
        if (didTheDieRolled && didThePlayerMoved && obstacleDoesNotNeedToBeMoved) {
            isTurnCompleted = true;
            return true;
        }
        return false;
    }

    /**
     * Resets the turn state, clearing the die value, player move, and obstacle position.
     * Marks the turn as not completed and ready for the next turn.
     */
    public void turnReset() {
        this.dieValue = null;
        this.isTurnCompleted = false;
        this.obstacleDoesNotNeedToBeMoved = true;
        this.didTheDieRolled = false;
        this.didThePlayerMoved = false;
        this.obstaclePosition = new Integer[] {null, null};
    }

    /**
     * Returns whether the turn is completed.
     *
     * @return {@code true} if the turn is completed, {@code false} otherwise
     */
    public boolean isIsTurnCompleted() {
        return isTurnCompleted;
    }

    /**
     * Sets the turn completion status.
     *
     * @param isTurnCompleted the new turn completion status
     */
    public void setIsTurnCompleted(boolean isTurnCompleted) {
        this.isTurnCompleted = isTurnCompleted;
    }

    /**
     * Returns whether the die has been rolled.
     *
     * @return {@code true} if the die has been rolled, {@code false} otherwise
     */
    public boolean isDidTheDieRolled() {
        return didTheDieRolled;
    }

    /**
     * Sets whether the die has been rolled.
     *
     * @param didTheDieRolled the new die rolled status
     */
    public void setDidTheDieRolled(boolean didTheDieRolled) {
        this.didTheDieRolled = didTheDieRolled;
    }

    /**
     * Returns whether the player has moved.
     *
     * @return {@code true} if the player has moved, {@code false} otherwise
     */
    public boolean isDidThePlayerMoved() {
        return didThePlayerMoved;
    }

    /**
     * Sets whether the player has moved.
     *
     * @param didThePlayerMoved the new player moved status
     */
    public void setDidThePlayerMoved(boolean didThePlayerMoved) {
        this.didThePlayerMoved = didThePlayerMoved;
    }

    /**
     * Returns whether the obstacle does not need to be moved.
     *
     * @return {@code true} if the obstacle does not need to be moved, {@code false} otherwise
     */
    public boolean isObstacleDoesNotNeedToBeMoved() {
        return obstacleDoesNotNeedToBeMoved;
    }

    /**
     * Sets whether the obstacle needs to be moved.
     *
     * @param obstacleDoesNotNeedToBeMoved the new obstacle movement status
     */
    public void setObstacleDoesNotNeedToBeMoved(boolean obstacleDoesNotNeedToBeMoved) {
        this.obstacleDoesNotNeedToBeMoved = obstacleDoesNotNeedToBeMoved;
    }

    /**
     * Returns the current value of the die roll.
     *
     * @return the die roll value, or {@code null} if the die has not been rolled
     */
    public Integer getDieValue() {
        return dieValue;
    }

    /**
     * Sets the value of the die roll.
     *
     * @param dieValue the new die roll value
     */
    public void setDieValue(Integer dieValue) {
        this.dieValue = dieValue;
    }

    /**
     * Returns whether someone has won the campuschaos.commandhandler.game during this turn.
     *
     * @return {@code true} if someone has won, {@code false} otherwise
     */
    public boolean isDidSomeoneWin() {
        return didSomeoneWin;
    }

    /**
     * Sets whether someone has won the campuschaos.commandhandler.game during this turn.
     *
     * @param didSomeoneWin the new winner status
     */
    public void setDidSomeoneWin(boolean didSomeoneWin) {
        this.didSomeoneWin = didSomeoneWin;
    }
}

