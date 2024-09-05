package campuschaos.program.session;

import campuschaos.game.player.Player;

import java.util.HashMap;
import java.util.Set;

/**
 * Utility class for creating and managing players on a campuschaos.commandhandler.game board.
 * @author uktup
 */
public final class MaxNumberOfPlayersGetter {
    private MaxNumberOfPlayersGetter() { }
    /**
     * Creates a map of players from the campuschaos.commandhandler.game board based on valid player IDs.
     *
     * @param gameBoard a 2D array representing the campuschaos.commandhandler.game board
     * @return a map of player IDs to {@code Player} objects
     */
    public static HashMap<String, Player> playersFiller(String[][] gameBoard) {
        HashMap<String, Player> players = new HashMap<>();

        final Set<String> validAlphabetSet = Set.of(
                "a", "b", "c", "d", "e", "g", "h", "i", "j", "k", "l", "m", "n", "q", "r", "s", "u", "v", "w", "x", "y"
        );

        int rowIndex = 0;
        for (String[] row: gameBoard) {
            int colIndex = 0;
            for (String cell: row) {
                if (validAlphabetSet.contains(cell)) {
                    players.put(cell, new Player(cell, rowIndex, colIndex));
                }
                colIndex++;
            }
            rowIndex++;
        }
        return players;
    }
}
