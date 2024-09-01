package campuschaos.program.orders;

import campuschaos.game.orders.GameOrder;

/**
 * This class implements the order quit, that cuts the campuschaos.commandhandler.game at any moment
 * This class implements the {@code GameOrder} interface.
 * @author uktup
 */
public class Quit implements GameOrder {
    @Override
    public void execute(String[] arguments) { }

    @Override
    public boolean argumentsTester(String[] arguments) {
        return false;
    }

    @Override
    public boolean availability() {
        return false;
    }
}
