package campuschaos.program.orders;

/**
 * Command for displaying help information.
 * This class implements the {@code ProgramOrder} interface.
 * @author uktup
 */
public class Help implements ProgramOrder {
    @Override
    public void execute(String[] arguments) {
    }

    @Override
    public boolean argumentsTester(String[] arguments) {
        return false;
    }

    @Override
    public boolean availability() {
        return false;
    }
}
