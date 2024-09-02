package campuschaos.game.orders;

import campuschaos.program.session.Session;
import campuschaos.program.session.SessionManager;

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
        int numberOfPlayers = currentSession.getNumberOfPlayers();
        int sessionNumber = currentSession.getSessionNumber();
        Session newSession = new Session(sessionId, mapPath, numberOfPlayers);
        newSession.setRematchSessionNumber(sessionNumber);

        SessionManager.setSession(sessionId, newSession);
        SessionManager.setActiveSession(newSession);
        Show show = new Show();
        show.execute(null);

        System.out.println(sessionId);

        newSession.getGame().gameLoop();
        String currentPlayerId = SessionManager.getActiveSession().getGame().getCurrentPlayer().getPlayerId().toUpperCase();
        System.out.println("It's player " + currentPlayerId + "'s turn.");
    }

    @Override
    public boolean argumentsTester(String[] arguments) {
        return false;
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

        return false;
    }
}
