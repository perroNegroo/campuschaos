package campuschaos.commandhandler.programorders;

import campuschaos.commandhandler.orders.GameOrder;
import campuschaos.program.session.Session;
import campuschaos.program.session.SessionManager;
/**
 * The {@code SwitchSession} class implements the {@code GameOrder} interface
 * and provides functionality to switch between different game sessions.
 * @author uktup
 */
public class SwitchSession implements GameOrder {

    @Override
    public void execute(String[] arguments) {
        String sessionId = arguments[0];
        Session newActiveSession = SessionManager.getSessions().get(sessionId);
        Session curretActiveSession = SessionManager.getActiveSession();
        if (curretActiveSession != null) {
            SessionManager.setSession(curretActiveSession.getId(), curretActiveSession);
        }
        SessionManager.setActiveSession(newActiveSession);
        System.out.println(newActiveSession.getId());
    }
    @Override
    public boolean argumentsTester(String[] arguments) {
        if (arguments.length != 1) {
            return false;
        }
        String sessionId = arguments[0];
        if (SessionManager.getActiveSession() == null) {
            return SessionManager.getSessions().containsKey(sessionId);
        }
        if (!SessionManager.getActiveSession().getId().equals(sessionId)) {
            return SessionManager.getSessions().containsKey(sessionId);
        }
        return false;
    }

    @Override
    public boolean availability() {
        Session currentSession = SessionManager.getActiveSession();
        if (currentSession == null && !SessionManager.getSessions().isEmpty()) {
            return true;
        }
        return currentSession != null && SessionManager.getSessions().size() >= 2;
    }

}
