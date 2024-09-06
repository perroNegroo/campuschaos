package campuschaos;

import campuschaos.commandhandler.SupplementCommandHandler;

/**
 * The main class of the application, which starts the user interface.
 *
 * @author uktup
 */
public final class Main {
    private static final String WELCOME_MESSAGE = "Welcome to CampusChaos 2024. Enter 'help' for more details.";
    private static final String ERR_MESSAGE = "Error, the program contains arguments";
    private Main() { }

    /**
     * The main method of the application.
     *
     * @param args command line arguments are ignored.
     */
    public static void main(String[] args) {
        if (args.length != 0) {
            System.err.println(ERR_MESSAGE);
            return;
        }
        SupplementCommandHandler supplementCommandHandler = new SupplementCommandHandler();
        System.out.println(WELCOME_MESSAGE);
        supplementCommandHandler.start();
    }
}