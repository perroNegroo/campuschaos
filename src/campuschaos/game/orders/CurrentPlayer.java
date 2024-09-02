package campuschaos.game.orders;

import campuschaos.game.pleyer.Player;
import campuschaos.program.session.Session;
import campuschaos.program.session.SessionManager;

/**
 * The {@code CurrentPlayer} class implements the {@code GameOrder} interface,
 * executing the current player's turn in the game.
 * @author uktup
 */
public class CurrentPlayer implements GameOrder {

    /**
     * Executes the current player's turn by displaying the player's ID and dice roll value.
     *
     * @param arguments the command-line arguments passed to the execution method (unused in this implementation)
     */
    @Override
    public void execute(String[] arguments) {
        Player currentplayer = SessionManager.getActiveSession().getGame().getCurrentPlayer();
        String dieValue = dieValue();

        System.out.println("It's player " + currentplayer.getPlayerId().toUpperCase() + "'s turn. Dice Roll: " + dieValue);
    }

    /**
     * Retrieves the dice roll value for the current turn.
     *
     * @return the dice roll value as a String, or "?" if the value is not set
     */
    private String dieValue() {
        Integer dieValue = SessionManager.getActiveSession().getGame().getTurn().getDieValue();
        return dieValue == null ? "?" : dieValue.toString();
    }

    /**
     * Tests the validity of the provided arguments (currently always returns {@code false}).
     *
     * @param arguments the command-line arguments to be tested
     * @return {@code false}, indicating that argument validation is not implemented
     */
    @Override
    public boolean argumentsTester(String[] arguments) {
        return arguments.length == 0;
    }

    /**
     * Checks the availability of the current player's turn (currently always returns {@code false}).
     *
     * @return {@code false}, indicating that availability is not implemented
     */
    @Override
    public boolean availability() {
        Session currentsession = SessionManager.getActiveSession();
        if (currentsession == null || SessionManager.getActiveSession().getGame().getTurn().isDidSomeoneWin()) {
            return false;
        }
        return true;
    }
}

