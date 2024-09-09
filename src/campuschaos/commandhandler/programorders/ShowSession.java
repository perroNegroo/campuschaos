package campuschaos.commandhandler.programorders;

import campuschaos.commandhandler.orders.GameOrder;
import campuschaos.program.session.Session;
import campuschaos.program.session.SessionManager;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;


/**
 * Command for displaying information about the sessions.
 * This class implements the {@code GameOrder} interface and provides functionality
 * to show details about the active session.
 * @author uktup
 */
public class ShowSession implements GameOrder {
    private static final String ACTIVE_SESSION_INDICATOR = "*";
    private static final String INACTIVE_SESSION_INDICATOR = "";
    private static final String FORMAT = "%s%s -> Players: %s | Map: %s%s%n";
    private static final String SEED = " | Seed: ";
    private static final String DELIMITER = ",";
    private static final String ERR_MESSAGE = "Error, there are more give arguments than allowed";

    @Override
    public void execute(String[] arguments) {
        switch (arguments.length) {
            case 0 -> sessionsPrinter();
            case 1 -> showSession(arguments[0]);
            default -> System.err.println(ERR_MESSAGE);
        }
    }
    @Override
    public boolean argumentsTester(String[] arguments) {
        return areArgumentsCorrect(arguments);
    }

    @Override
    public boolean availability() {
        return !SessionManager.getSessions().isEmpty();
    }

    private void showSession(String id) {
        Session session = SessionManager.getSessions().get(id);
        String players = String.join(DELIMITER, session.getPlayersId()).toUpperCase();
        String mapPath = session.getMapPath();
        Long seed = session.getSeed();
        boolean isActiveSession = session.equals(SessionManager.getActiveSession());

        System.out.printf(FORMAT,
                id,
                isActiveSession ? ACTIVE_SESSION_INDICATOR : INACTIVE_SESSION_INDICATOR,
                players,
                mapPath,
                seed != null ? SEED + seed : INACTIVE_SESSION_INDICATOR);
    }
    private void sessionsPrinter() {
        List<Session> sortedSessions = sessionOrganizer(SessionManager.getSessions());
        for (Session session: sortedSessions) {
            showSession(session.getId());
        }
    }

    private List<Session> sessionOrganizer(HashMap<String, Session> sessions) {
        List<Session> sortedSessions = new ArrayList<>(sessions.values());
        sortedSessions.sort((s1, s2) -> Integer.compare(s1.getSessionNumber(), s2.getSessionNumber()));
        return sortedSessions;
    }

    private boolean areArgumentsCorrect(String[] arguments) {
        if (arguments.length == 0) {
            return true;
        }
        if (arguments.length != 1) {
            return false;
        }
        String possibleId = arguments[0];
        return SessionManager.getSessions().containsKey(possibleId);
    }
}
