package campuschaos.program.orders;

import campuschaos.game.orders.GameOrder;
import campuschaos.program.session.Session;
import campuschaos.program.session.SessionManager;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;


/**
 * Command for displaying information about the sessions.
 * This class implements the {@code ProgramOrder} interface and provides functionality
 * to show details about the active session.
 * @author uktup
 */
public class ShowSession implements GameOrder {

    @Override
    public void execute(String[] arguments) {
        if (arguments.length != 0) {
            showSession(arguments[0]);
        } else {
            List<Session> sortedSessions = sessionOrganizer(SessionManager.getSessions());
            for (Session session: sortedSessions) {
                showSession(session.getId());
            }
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
        //TO-DO tener cuidado al mostrart los players
        String players = String.join(",", session.getPlayersId()).toUpperCase();
        String mapPath = session.getMapPath();
        Long seed = session.getSeed();

        // mirar que la sesion no sea la activa o si no poner un * al lado del nombres

        if (session.equals(SessionManager.getActiveSession())) {
            System.out.print(id + "* -> Players: " + players + " | Map: " + mapPath);
        } else {
            System.out.print(id + " -> Players: " + players + " | Map: " + mapPath);
        }

        if (seed == null) {
            System.out.println();
        } else {
            System.out.println(" | Seed: " + seed);
        }
    }

    private List<Session> sessionOrganizer(HashMap<String, Session> sessions) {
        List<Session> sortedSessions = new ArrayList<>(sessions.values());
        sortedSessions.sort((s1, s2) -> Integer.compare(s1.getSessionNumber(), s2.getSessionNumber()));
        return sortedSessions;
        /*
        List<Session> sortedSessions = new ArrayList<>(sessions.values());
        sortedSessions.sort(Comparator.comparingInt(Session::getSessionNumber));
        return sortedSessions;

         */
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
