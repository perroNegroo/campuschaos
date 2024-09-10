package campuschaos.commandhandler.orders;

import campuschaos.model.game.Game;
import campuschaos.model.game.turn.Turn;
import campuschaos.model.session.Session;
import campuschaos.model.session.SessionManager;

import java.util.Random;

/**
 * The {@code RollDice} class implements the {@code GameOrder} interface to handle
 * the action of rolling a die in the game. This class processes the command to
 * generate a die value either from a provided argument or randomly based on the
 * session's seed, and updates the current turn's state accordingly.
 * @author uktup
 */
public class RollDice implements GameOrder {
    private static final int DIE_MIN_VALUE = 1;
    private static final int DIE_MAX_VALUE = 6;

    @Override
    public void execute(String[] arguments) {
        Turn currentTurn = SessionManager.getActiveSession().getGame().getTurn();
        int dieValue = dieValue(arguments);
        rollDie(currentTurn, dieValue);
    }
    @Override
    public boolean argumentsTester(String[] arguments) {
        Session currentSession = SessionManager.getActiveSession();
        if (arguments.length == 0) {
            return isSeedAvailable(currentSession);
        } else if (arguments.length == 1) {
            return isValidDieValue(arguments[0], currentSession);
        }
        return false;
    }

    @Override
    public boolean availability() {
        Session currentSession = SessionManager.getActiveSession();
        if (currentSession == null) {
            return false;
        }
        Game currentGame = currentSession.getGame();
        if (!currentGame.isThereWinner())  {
            return false;
        }
        Turn currentTurn = currentGame.getTurn();
        return !currentTurn.didTheDieRolled();
    }

    private boolean isValidSingleArgument(String[] arguments) {
        return arguments.length == 1;
    }
    private int dieValue(String[] arguments) {
        Session currentSession = SessionManager.getActiveSession();
        int dieValue;
        if (isValidSingleArgument(arguments)) {
            dieValue = parseInteger(arguments[0]);
        } else {
            dieValue = rollDieWithRandom(currentSession);
        }
        return dieValue;
    }

    private void rollDie(Turn turn, int dieValue) {
        turn.setDieValue(dieValue);
        turn.setDidTheDieRolled(true);
        System.out.println(dieValue);
    }

    private int rollDieWithRandom(Session session) {
        Random random = session.getRandomGenerator();
        return random.nextInt(DIE_MAX_VALUE) + 1;
    }

    private boolean isSeedAvailable(Session session) {
        return session.getSeed() != null;
    }

    private boolean isValidDieValue(String argument, Session session) {
        if (session.getSeed() == null) {
            int dieValue = parseInteger(argument);
            return isDieValueWithinRange(dieValue);
        }
        return false;
    }

    private boolean isDieValueWithinRange(int dieValue) {
        return dieValue >= DIE_MIN_VALUE && dieValue <= DIE_MAX_VALUE;
    }

    private int parseInteger(String input) {
        try {
            return Integer.parseInt(input);
        } catch (NumberFormatException e) {
            return Integer.MIN_VALUE;
        }
    }

}
