package campuschaos.game.orders;

import campuschaos.program.session.Session;
import campuschaos.program.session.SessionManager;

import java.util.Random;

/**
 * The {@code Rematch} class implements the {@code GameOrder} interface to handle the
 * rematch functionality within the campuschaos.commandhandler.game. This class is responsible for executing the
 * rematch command, which typically resets the campuschaos.commandhandler.game state for a new campuschaos.commandhandler.game session
 * with the same players and settings.
 * @author uktup
 */
public class Rematch implements GameOrder {

    @Override
    public void execute(String[] arguments) {
        Session currentSession = SessionManager.getActiveSession();
        String sessionId = currentSession.getId();
        String mapPath = currentSession.getMapPath();
        Long seed = currentSession.getSeed();
        Random randomgenerator = currentSession.getRandomGenerator();

        int numberOfPlayers = currentSession.getNumberOfPlayers();
        int sessionNumber = currentSession.getSessionNumber();
        Session newSession = new Session(sessionId, mapPath, numberOfPlayers);
        newSession.setRematchSessionNumber(sessionNumber);
        newSession.setSeed(seed);
        newSession.setRandom(randomgenerator);

        SessionManager.setSession(sessionId, newSession);
        SessionManager.setActiveSession(newSession);
        newSession.getGame().gameLoop();
        String currentPlayerId = SessionManager.getActiveSession().getGame().getCurrentPlayer().getPlayerId().toUpperCase();
        System.out.println("It's player " + currentPlayerId + "'s turn.");
    }

    @Override
    public boolean argumentsTester(String[] arguments) {
        return true;
    }

    @Override
    public boolean availability() {
        Session currentSession = SessionManager.getActiveSession();
        if (currentSession == null) {
            return false;
        }
        if (!currentSession.getGame().getTurn().isDidSomeoneWin()) {
            return false;
        }

        return true;
    }
}
