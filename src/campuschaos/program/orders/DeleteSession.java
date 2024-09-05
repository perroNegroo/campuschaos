package campuschaos.program.orders;

import campuschaos.game.orders.GameOrder;
import campuschaos.program.session.SessionManager;

/**
 * Command for deleting a session from the session manager.
 * This class implements the {@code ProgramOrder} interface to perform
 * the deletion of a session based on the provided session ID.
 * @author uktup
 */
public class DeleteSession implements GameOrder {

    @Override
    public void execute(String[] arguments) {
        String id = arguments[0];
        if (SessionManager.getActiveSession().getId().equals(id)) {
            SessionManager.setActiveSession(null);
        }
        SessionManager.deleteSession(id);
        System.out.println(id);
    }

    @Override
    public boolean argumentsTester(String[] arguments) {
        return correctArguments(arguments);
    }

    @Override
    public boolean availability() {
        return isAvailable();
    }

    private boolean correctArguments(String[] arguments) {
        return arguments.length == 1 && SessionManager.getSessions().containsKey(arguments[0]);
    }
    private boolean isAvailable() {
        return !SessionManager.getSessions().isEmpty();
    }
}
