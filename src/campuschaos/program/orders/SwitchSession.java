package campuschaos.program.orders;

import campuschaos.game.orders.GameOrder;
import campuschaos.program.session.Session;
import campuschaos.program.session.SessionManager;
/**
 * The {@code SwitchSession} class implements the {@code ProgramOrder} interface
 * and provides functionality to switch between different game sessions.
 * @author uktup
 */
public class SwitchSession implements GameOrder {

    @Override
    public void execute(String[] arguments) {
        sessionSwitcher(arguments);
    }
    @Override
    public boolean argumentsTester(String[] arguments) {
        return argumentstester(arguments);
    }

    @Override
    public boolean availability() {
        return isFuctionAvailable();
    }

    private void sessionSwitcher(String[] arguments) {
        //since the arguments are already testet
        Session newActiveSession = SessionManager.getSessions().get(arguments[0]);
        Session curretActiveSession = SessionManager.getActiveSession();
        if (curretActiveSession != null) {
            SessionManager.setSession(curretActiveSession.getId(), curretActiveSession);
        }
        SessionManager.setActiveSession(newActiveSession);
        System.out.println(newActiveSession.getId());
    }

    private boolean argumentstester(String[] arguments) {
        if (arguments.length != 1) {
            return false;
        }
        if (SessionManager.getActiveSession() == null) {
            return SessionManager.getSessions().containsKey(arguments[0]);
        }
        if (!SessionManager.getActiveSession().getId().equals(arguments[0])) {
            return SessionManager.getSessions().containsKey(arguments[0]);
        }
        return false;
    }

    private boolean isFuctionAvailable() {
        // que la lista de sesiones tenga mas de dos sesiones
        Session currentSession = SessionManager.getActiveSession();
        if (currentSession == null && !SessionManager.getSessions().isEmpty()) {
            return true;
        }
        if (currentSession != null && SessionManager.getSessions().size() >= 2) {
            return true;
        }

        return false;
    }
}
