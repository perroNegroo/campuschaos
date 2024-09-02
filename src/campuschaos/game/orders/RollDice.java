package campuschaos.game.orders;

import campuschaos.game.turn.Turn;
import campuschaos.program.session.Session;
import campuschaos.program.session.SessionManager;

import java.util.Random;

/**
 * The {@code RollDice} class implements the {@code GameOrder} interface to handle
 * the action of rolling a die in the campuschaos.commandhandler.game. This class processes the command to
 * generate a die value either from a provided argument or randomly based on the
 * session's seed, and updates the current turn's state accordingly.
 * @author uktup
 */
public class RollDice implements GameOrder {
    @Override
    public void execute(String[] arguments) {
        Session currentSession = SessionManager.getActiveSession();
        Turn currentTurn = currentSession.getGame().getTurn();

        if (arguments.length == 1) {
            int dieValue = parseInteger(arguments[0]);
            currentTurn.setDieValue(dieValue);
            currentTurn.setDidTheDieRolled(true);
            System.out.println(dieValue);

        } else {
            Random random = currentSession.getRandomGenerator();
            int dieValue = random.nextInt(6) + 1;
            currentTurn.setDieValue(dieValue);
            currentTurn.setDidTheDieRolled(true);
            System.out.println(dieValue);

        }
    }
    @Override
    public boolean argumentsTester(String[] arguments) {
        Session currentSession = SessionManager.getActiveSession();
        if (arguments.length == 0) {
            if (currentSession.getSeed() != null) {
                return true;
            }
        }
        if (arguments.length == 1) {
            if (currentSession.getSeed() == null) {
                int possibleDieValue = parseInteger(arguments[0]);
                return possibleDieValue >= 1 && possibleDieValue <= 6;
            }
        }
        return false;
    }
    @Override
    public boolean availability() {
        Session currentSession = SessionManager.getActiveSession();
        if (currentSession == null) {
            return false;
        }
        Turn currentTurn = currentSession.getGame().getTurn();
        if (!currentSession.getGame().isThereWinner())  {
            return false;
        }

        return !currentTurn.isDidTheDieRolled();
    }
    private int parseInteger(String input) {
        try {
            // Attempt to parse the input string to an integer
            return Integer.parseInt(input);
        } catch (NumberFormatException e) {
            // Handle the case where the string is not a valid integer
            System.out.println("Invalid input: '" + input + "' is not a valid integer.");
            return Integer.MIN_VALUE; // Return null or handle the error as needed
        }
    }
}
