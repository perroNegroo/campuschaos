package campuschaos.model.session.utils;

import java.util.TreeSet;

/**
 * Provides utility method for managing player IDs.
 * @author uktup
 */
public final class ActivePlayersIds {
    private ActivePlayersIds() { }

    /**
     * Returns an array of player IDs, up to the specified maximum number.
     *
     * @param ids a sorted set of player IDs
     * @param maxNumberOfPLayers the maximum number of player IDs to return
     * @return an array of player IDs
     */
    public static String[] activePlayersIds(TreeSet<String> ids, int maxNumberOfPLayers) {
        int length = Math.min(maxNumberOfPLayers, ids.size());
        String[] playerIds = new String[length];
        int index = 0;
        for (String element : ids) {
            if (index >= length) {
                break;
            }
            playerIds[index] = element;
            index++;
        }
        return playerIds;
    }
}
