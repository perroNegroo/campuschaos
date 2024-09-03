package campuschaos.game.orders;

import campuschaos.program.session.Session;
import campuschaos.program.session.SessionManager;

/**
 * The {@code SkipTurn} class implements the {@code GameOrder} interface to handle
 * the action of skipping the current player's turn in the campuschaos.commandhandler.game. This class is responsible
 * for invoking the campuschaos.commandhandler.game loop, which processes the end of the current turn and advances
 * to the next player's turn.
 * @author uktup
 */
public class SkipTurn implements GameOrder {
    @Override
    public void execute(String[] arguments) {
        SessionManager.getActiveSession().getGame().getTurn().setDidTheDieRolled(true);
        SessionManager.getActiveSession().getGame().getTurn().setDidThePlayerMoved(true);
        SessionManager.getActiveSession().getGame().getTurn().setObstacleDoesNotNeedToBeMoved(true);
        SessionManager.getActiveSession().getGame().gameLoop();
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
        if (currentSession.getGame().getTurn().isDidSomeoneWin()) {
            return false;
        }
        if (!currentSession.getGame().getTurn().isDidTheDieRolled()) {
            return false;
        }
        if (currentSession.getGame().getTurn().isDidThePlayerMoved()) {
            return false;
        }

        return true;
    }
}
