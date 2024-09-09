package campuschaos.commandhandler.orders;

import campuschaos.program.session.Session;
import campuschaos.program.session.SessionManager;

/**
 * The {@code Rematch} class implements the {@code GameOrder} interface to handle the
 * rematch functionality within the game. This class is responsible for executing the
 * rematch command, which typically resets the game state for a new a game session
 * with the same players and settings.
 * @author uktup
 */
public class Rematch implements GameOrder {

    private static final String PLAYER_TURN_MESSAGE = "It's player %s's turn.%n";

    @Override
    public void execute(String[] arguments) {
        Session currentSession = SessionManager.getActiveSession();
        Session newSession = createRematchSession(currentSession);

        SessionManager.setSession(newSession.getId(), newSession);
        SessionManager.setActiveSession(newSession);

        newSession.getGame().gameLoop();
        printCurrentPlayerTurn(newSession);
    }


    @Override
    public boolean argumentsTester(String[] arguments) {
        return arguments.length == 0;
    }

    @Override
    public boolean availability() {
        Session currentSession = SessionManager.getActiveSession();
        if (currentSession == null) {
            return false;
        }
        return currentSession.getGame().getTurn().didSomeoneWin();
    }
    private Session createRematchSession(Session currentSession) {
        Session newSession = new Session(
                currentSession.getId(),
                currentSession.getMapPath(),
                currentSession.getNumberOfPlayers()
        );
        newSession.setRematchSessionNumber(currentSession.getSessionNumber());
        newSession.setSeed(currentSession.getSeed());
        newSession.setRandom(currentSession.getRandomGenerator());

        return newSession;
    }
    private void printCurrentPlayerTurn(Session session) {
        String currentPlayerId = session.getGame().getCurrentPlayer().getPlayerId().toUpperCase();
        System.out.printf(PLAYER_TURN_MESSAGE, currentPlayerId);
    }
}
