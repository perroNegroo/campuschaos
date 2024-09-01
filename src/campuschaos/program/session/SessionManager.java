package campuschaos.program.session;

import java.util.HashMap;


/**
 * Manages sessions in the game.
 * @author uktup
 */
public final class SessionManager {

    private static HashMap<String, Session> sessions = new HashMap<>();
    private static Session activeSession;
    private static int numberOfCreatedSessions = 0;

    private SessionManager() { }

    /**
     * Retrieves the total number of created sessions.
     *
     * @return the number of created sessions
     */
    public static int getNumberOfCreatedSessions() {
        return numberOfCreatedSessions;
    }

    /**
     * Increases the count of created sessions by one.
     */
    public static void increaseByOneNumberOfCreatedSessions() {
        numberOfCreatedSessions += 1;
    }

    /**
     * Retrieves the map of all sessions.
     *
     * @return the map of session IDs to {@code Session} objects
     */
    public static HashMap<String, Session> getSessions() {
        return sessions;
    }

    /**
     * Adds or updates a session in the map.
     *
     * @param key the session ID
     * @param session the {@code Session} object to be added
     */
    public static void setSession(String key, Session session) {
        sessions.put(key, session);
    }

    /**
     * Removes a session from the map.
     *
     * @param key the session ID to be removed
     */
    public static void deleteSession(String key) {
        sessions.remove(key);
    }

    /**
     * Retrieves the currently active session.
     *
     * @return the active {@code Session}, or {@code null} if no session is active
     */
    public static Session getActiveSession() {
        return activeSession;
    }

    /**
     * Sets the currently active session.
     *
     * @param activeSession the {@code Session} to be set as active
     */
    public static void setActiveSession(Session activeSession) {
        SessionManager.activeSession = activeSession;
    }
}

