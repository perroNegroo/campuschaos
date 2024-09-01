package campuschaos.game;

import campuschaos.game.pleyer.Player;
import campuschaos.game.turn.Turn;
import campuschaos.gameboard.field.EndField;
import campuschaos.gameboard.field.Field;
import campuschaos.gameboard.fieldmanager.BoardLauncher;
import campuschaos.program.session.ActivePlayersIds;
import campuschaos.program.session.MaxNumberOfPlayersGetter;

import java.util.HashMap;
import java.util.TreeSet;


/**
 * The {@code Game} class manages the overall state and flow of a campuschaos.commandhandler.game session,
 * including player management, campuschaos.commandhandler.game board state, and turn progression.
 * @author uktup
 */
public class Game {

    private HashMap<String, Player> players;
    private Field[][] gameBoard;
    private int numberOfPlayers;
    private final String[] playersId;
    private final String id;
    private Player currentPlayer;
    private int currentPlayerIndex = 0;
    private Turn turn;

    /**
     * Constructs a new {@code Game} instance with the specified ID, map layout, and number of players.
     *
     * @param id the unique identifier for the campuschaos.commandhandler.game
     * @param mapMatrix a 2D array representing the layout of the campuschaos.commandhandler.game board
     * @param numberOfPlayers the number of players in the campuschaos.commandhandler.game
     */
    public Game(String id, String[][] mapMatrix, int numberOfPlayers) {
        this.id = id;
        this.gameBoard = BoardLauncher.lauchBoard(mapMatrix);
        this.numberOfPlayers = numberOfPlayers;
        this.players = MaxNumberOfPlayersGetter.playersFiller(mapMatrix);
        this.playersId = ActivePlayersIds.activePlayersIds(new TreeSet<>(players.keySet()), numberOfPlayers);
        this.currentPlayer = players.get(playersId[0]);
        this.turn = new Turn();
    }

    /**
     * Returns the current player's index.
     *
     * @return the current player's index
     */
    public int getCurrentPlayerIndex() {
        return currentPlayerIndex;
    }

    /**
     * Increases the current player index to move to the next player.
     * Wraps around to the first player when the end of the list is reached.
     */
    public void increaseCurrentPlayerIndex() {
        this.currentPlayerIndex++;
        this.currentPlayerIndex %= numberOfPlayers;
        this.currentPlayer = players.get(playersId[currentPlayerIndex]);
    }

    /**
     * Manages the campuschaos.commandhandler.game's main loop, progressing turns and switching players as needed.
     * If the current turn is completed, moves to the next player and resets the turn.
     */
    public void gameLoop() {
        System.out.println(turn.isTurnCompleted());
        if (isThereWinner() && turn.isTurnCompleted()) {
            increaseCurrentPlayerIndex();
            System.out.println("It’s player " + playersId[currentPlayerIndex % players.size()].toUpperCase() + "'s turn.");
            turn.turnReset();
        }
    }

    /**
     * Checks if there is a winner in the  by evaluating the end fields on the game board.
     *
     * @return {@code true} if a player has won, {@code false} otherwise
     */
    public boolean isThereWinner() {
        for (Field[] row : gameBoard) {
            for (Field cell : row) {
                if (cell instanceof EndField) {
                    return !((EndField) cell).isItAWinner();
                }
            }
        }
        return false;
    }

    /**
     * Returns the IDs of all players in the game.
     *
     * @return an array of player IDs
     */
    public String[] getPlayersId() {
        return playersId;
    }

    /**
     * Returns the current state of the campuschaos.commandhandler.game board.
     *
     * @return a 2D array representing the campuschaos.commandhandler.game board
     */
    public Field[][] getGameBoard() {
        return gameBoard;
    }

    /**
     * Sets the campuschaos.commandhandler.game board to a new state.
     *
     * @param gameBoard a 2D array representing the new state of the campuschaos.commandhandler.game board
     */
    public void setGameBoard(Field[][] gameBoard) {
        this.gameBoard = gameBoard;
    }

    /**
     * Returns the current turn object, managing turn-specific state.
     *
     * @return the current turn object
     */
    public Turn getTurn() {
        return turn;
    }

    /**
     * Sets the turn object to a new instance.
     *
     * @param turn the new turn object to use
     */
    public void setTurn(Turn turn) {
        this.turn = turn;
    }

    /**
     * Returns the current player whose turn it is.
     *
     * @return the current player
     */
    public Player getCurrentPlayer() {
        return currentPlayer;
    }

    /**
     * Sets the current player to a specific player.
     *
     * @param currentPlayer the player to set as the current player
     */
    public void setCurrentPlayer(Player currentPlayer) {
        this.currentPlayer = currentPlayer;
    }
}

