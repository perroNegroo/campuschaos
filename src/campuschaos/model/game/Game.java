package campuschaos.model.game;

import campuschaos.model.game.player.Player;
import campuschaos.model.game.turn.Turn;

import campuschaos.model.gameboard.BoardLauncher;
import campuschaos.model.gameboard.field.EndField;
import campuschaos.model.gameboard.field.Field;
import campuschaos.model.gameboard.field.ObstacleTownField;
import campuschaos.model.gameboard.field.ObstacleField;
import campuschaos.model.gameboard.field.PathField;
import campuschaos.model.gameboard.field.PathTownField;
import campuschaos.model.session.utils.ActivePlayersIds;
import campuschaos.model.session.utils.MaxNumberOfPlayersGetter;

import java.util.HashMap;
import java.util.TreeSet;


/**
 * The {@code Game} class manages the overall state and flow of a game session,
 * including player management, game board state, and turn progression.
 * @author uktup
 */
public class Game {
    private static final String TURN_MESSAGE_FORMAT = "It's player %s's turn.%n";
    private final HashMap<String, Player> players;
    private Field[][] gameBoard;
    private final int numberOfPlayers;
    private final String[] playersId;
    private Player currentPlayer;
    private int currentPlayerIndex = 0;
    private final Turn turn;

    /**
     * Constructs a new {@code Game} instance with the specified ID, map layout, and number of players.
     *
     * @param mapMatrix a 2D array representing the layout of the game board
     * @param numberOfPlayers the number of players in the game
     */
    public Game(String[][] mapMatrix, int numberOfPlayers) {
        this.gameBoard = BoardLauncher.lauchBoard(mapMatrix);
        this.numberOfPlayers = numberOfPlayers;
        this.players = MaxNumberOfPlayersGetter.playersFiller(mapMatrix);
        this.playersId = ActivePlayersIds.activePlayersIds(new TreeSet<>(players.keySet()), numberOfPlayers);
        this.currentPlayer = players.get(playersId[0]);
        this.turn = new Turn();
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
     * Manages the game's main loop, progressing turns and switching players as needed.
     * If the current turn is completed, moves to the next player and resets the turn.
     */
    public void gameLoop() {
        if (isThereWinner() && turn.isTurnCompleted()) {
            increaseCurrentPlayerIndex();
            outputPrinter();
            turn.turnReset();
        }
    }

    /**
     * Checks if there is a winner in the by evaluating the end fields on the game board.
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
     * Returns a copy of the game-board.
     *
     * @return a 2D array representing the game-board
     */
    public Field[][] getGameBoardCopy() {
        Field[][] gridCopy = new Field[gameBoard.length][gameBoard[0].length];
        for (int i = 0; i < gameBoard.length; i++) {
            System.arraycopy(gameBoard[i], 0, gridCopy[i], 0, gameBoard[0].length);
        }
        return gridCopy;
    }

    /**
     * Returns the current state of the game-board.
     *
     * @return a 2D array representing the game-board
     */
    public Field[][] getGameBoard() {
        return gameBoard;
    }

    /**
     *  Given a pair of coordinates, returns a cell from the gameBoard.
     * @param rowPosition of the game-board
     * @param colPosition of the game-board
     * @return return a cell from the gameBoard
     */
    public Field getCell(int rowPosition, int colPosition) {
        //side effect expected
        return gameBoard[rowPosition][colPosition];
    }

    /**
     * Changes the cell type to and obstacle-cell-type according if the cell is in the town of not.
     * @param rowPosition row Position on the game-board
     * @param colPosition column position on the game-board
     */
    public void setObstacle(int rowPosition, int colPosition) {
        if (gameBoard[rowPosition][colPosition].isPartOfTheTown()) {
            gameBoard[rowPosition][colPosition] = new ObstacleTownField("o");
        } else {
            gameBoard[rowPosition][colPosition] = new ObstacleField("O");
        }
    }
    /**
     * Changes the cell type to and path-cell-type according if the cell is in the town of not.
     * @param rowPosition row Position on the game-board
     * @param colPosition column position on the game-board
     */
    public void removeObstacle(int rowPosition, int colPosition) {
        if (gameBoard[rowPosition][colPosition].isPartOfTheTown()) {
            gameBoard[rowPosition][colPosition] = new PathTownField("p");
        } else {
            gameBoard[rowPosition][colPosition] = new PathField("P");
        }
    }



    /**
     * Sets the game board to a new state.
     *
     * @param gameBoard a 2D array representing the new state of the game board
     */

    public void setGameBoard(Field[][] gameBoard) {
        //borrar no tiene usos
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
     * Returns the current player whose turn it is.
     *
     * @return the current player
     */
    public Player getCurrentPlayer() {
        return currentPlayer;
    }

    private void outputPrinter() {
        String currentPlayerId = playersId[currentPlayerIndex % players.size()].toUpperCase();
        System.out.printf(TURN_MESSAGE_FORMAT, currentPlayerId);
    }

}

