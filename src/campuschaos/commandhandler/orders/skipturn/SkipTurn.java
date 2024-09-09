package campuschaos.commandhandler.orders.skipturn;

import campuschaos.commandhandler.orders.GameOrder;
import campuschaos.model.game.player.Player;
import campuschaos.model.game.player.figure.Figure;
import campuschaos.model.session.Session;
import campuschaos.model.session.SessionManager;

import static campuschaos.commandhandler.orders.skipturn.GameMoveChecker.canMoveWithBFS;

/**
 * The {@code SkipTurn} class implements the {@code GameOrder} interface to handle
 * the action of skipping the current player's turn in the game. This class is responsible
 * for invoking the game loop, which processes the end of the current turn and advances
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
        Player currentPlayer = SessionManager.getActiveSession().getGame().getCurrentPlayer();
        if (currentPlayer.getFiguresOnAction().isEmpty()) {
            int startRow = currentPlayer.getStartRowNumber();
            int startCol = currentPlayer.getStartColNumber();
            if (canMoveWithBFS(null, startRow, startCol)) {
                return false;
            }
        }
        for (Figure figure: currentPlayer.getFiguresOnAction()) {
            int startRow = figure.getRowNumberCurrentPosition();
            int startCol = figure.getColumnNumberCurrentPosition();
            if (canMoveWithBFS(figure, startRow, startCol)) {
                return false;
            }
        }
        return arguments.length == 0;
    }

    @Override
    public boolean availability() {
        Session currentSession = SessionManager.getActiveSession();
        if (currentSession == null) {
            return false;
        }
        if (currentSession.getGame().getTurn().didSomeoneWin()) {
            return false;
        }
        return currentSession.getGame().getTurn().didTheDieRolled();
    }
}
