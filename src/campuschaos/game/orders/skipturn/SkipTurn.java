package campuschaos.game.orders.skipturn;

import campuschaos.game.orders.GameOrder;
import campuschaos.game.pleyer.Player;
import campuschaos.game.pleyer.figure.Figure;
import campuschaos.program.session.Session;
import campuschaos.program.session.SessionManager;

import static campuschaos.game.orders.skipturn.GameMoveChecker.canMoveWithBFS;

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
        if (currentSession.getGame().getTurn().isDidSomeoneWin()) {
            return false;
        }
        if (!currentSession.getGame().getTurn().isDidTheDieRolled()) {
            return false;
        }
        /*
        if (currentSession.getGame().getTurn().isDidThePlayerMoved()) {
            return false;
        }

         */
        return true;
    }
}
