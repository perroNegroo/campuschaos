package campuschaos.model.session;

import campuschaos.model.game.Game;
import campuschaos.model.game.player.Player;
import campuschaos.model.session.utils.ActivePlayersIds;
import campuschaos.model.session.utils.MaxNumberOfPlayersGetter;
import campuschaos.model.txtmanager.MatrixFromFile;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Random;
import java.util.TreeSet;

/**
 * Represents a game session, managing game setup and player information.
 * @author uktup
 */
public class Session {
    private final String id;
    private final String mapPath;
    private final int numberOfPlayers;
    private int sessionNumber;
    private Long seed;
    private Random randomGenerator;
    private Game game;
    private final String[] playersId;

    /**
     * Constructs a {@code Session} with the specified parameters.
     *
     * @param id the unique identifier for the session
     * @param mapPath the path to the file containing the game map
     * @param numberOfPlayers the number of players in the session
     */
    public Session(String id, String mapPath, int numberOfPlayers) {
        this.id = id;
        this.mapPath = mapPath;
        this.numberOfPlayers = numberOfPlayers;
        String[][] mapMatrix = MatrixFromFile.matrixGenerator(mapPath);
        HashMap<String, Player> players = MaxNumberOfPlayersGetter.playersFiller(mapMatrix);
        this.playersId = ActivePlayersIds.activePlayersIds(new TreeSet<>(players.keySet()), numberOfPlayers);
        this.game = new Game(mapMatrix, numberOfPlayers);
        this.seed = null;
    }

    /**
     * Retrieves the {@code Game} instance associated with this session.
     *
     * @return the {@code Game} object
     */
    public Game getGame() {
        return game;
    }

    /**
     * Sets the {@code Game} instance for this session.
     *
     * @param game the {@code Game} object to set
     */
    public void setGame(Game game) {
        this.game = game;
    }

    /**
     * Retrieves the unique identifier for this session.
     *
     * @return the session ID
     */
    public String getId() {
        return id;
    }

    /**
     * Sets the session number, incrementing it by the given value.
     *
     * @param sessionNumber the number to add to the current session number
     */
    public void setSessionNumber(int sessionNumber) {
        this.sessionNumber = sessionNumber + 1;
    }

    /**
     * Retrieves the current session number.
     *
     * @return the session number
     */
    public int getSessionNumber() {
        return sessionNumber;
    }
    /**
     * Sets the session number, incrementing it by the given value.
     *
     * @param sessionNumber the number to add to the current session number
     */
    public void setRematchSessionNumber(int sessionNumber) {
        this.sessionNumber = sessionNumber;
    }
    /**
     * Retrieves the path to the game map file.
     *
     * @return the map file path
     */
    public String getMapPath() {
        return mapPath;
    }

    /**
     * Retrieves the IDs of the players in the session.
     *
     * @return an array of player IDs
     */
    public String[] getPlayersId() {
        return Arrays.copyOf(playersId, playersId.length);
        //return playersId;
    }

    /**
     * Retrieves the seed for randomization, if set.
     *
     * @return the seed value, or {@code null} if not set
     */
    public Long getSeed() {
        return seed;
    }

    /**
     * Sets the seed for randomization.
     *
     * @param seed the seed value to set
     */
    public void setSeed(long seed) {
        this.seed = seed;
        this.randomGenerator = new Random(seed);
    }
    /**
     * Sets the random generator for rematch.
     *
     * @param random random value from the current session
     */
    public void setRandom(Random random) {
        this.randomGenerator = random;
    }

    /**
     * Retrieves the random for randomization, if set.
     *
     * @return random generated number, or {@code null} if not set
     */
    public Random getRandomGenerator() {
        return randomGenerator;
    }
    /**
     * Retrieves numberOfPlayers.
     *
     * @return the numberOfPlayers value
     */
    public int getNumberOfPlayers() {
        return numberOfPlayers;
    }

}
