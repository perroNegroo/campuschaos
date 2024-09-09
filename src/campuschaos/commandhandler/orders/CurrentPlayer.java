package campuschaos.commandhandler.orders;

import campuschaos.model.game.player.Player;
import campuschaos.model.session.Session;
import campuschaos.model.session.SessionManager;

/**
 * The {@code CurrentPlayer} class implements the {@code GameOrder} interface,
 * executing the current player's turn in the game.
 * @author uktup
 */
public class CurrentPlayer implements GameOrder {
    private static final String UNKNOWN_DIE_VALUE = "?";
    private static final String PLAYER_TURN_MESSAGE = "It's player %s's turn. Dice Roll: %s";
    @Override
    public void execute(String[] arguments) {
        Player currentPlayer = SessionManager.getActiveSession().getGame().getCurrentPlayer();
        String dieValue = getDieValue();
        System.out.println(String.format(PLAYER_TURN_MESSAGE, currentPlayer.getPlayerId().toUpperCase(), dieValue));
    }
    @Override
    public boolean argumentsTester(String[] arguments) {
        return arguments.length == 0;
    }
    @Override
    public boolean availability() {
        Session currentsession = SessionManager.getActiveSession();
        return currentsession != null && !SessionManager.getActiveSession().getGame().getTurn().didSomeoneWin();
    }
    private String getDieValue() {
        Integer dieValue = SessionManager.getActiveSession().getGame().getTurn().getDieValue();
        return dieValue == null ? UNKNOWN_DIE_VALUE : dieValue.toString();
    }
}

