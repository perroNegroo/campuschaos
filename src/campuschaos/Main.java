package campuschaos;

import campuschaos.commandhandler.SupplementCommandHandler;

/**
 * The main class of the application, which starts the user interface.
 *
 * @author uktup
 */
public final class Main {
    private Main() { }

    /**
     * The main method of the application.
     *
     * @param args command line arguments are ignored.
     */
    public static void main(String[] args) {
        if (args.length == 0) {
            SupplementCommandHandler supplementCommandHandler = new SupplementCommandHandler();
            System.out.println("Welcome to CampusChaos 2024. Enter 'help' for more details.");
            supplementCommandHandler.start();
        } else {
            System.out.println("Error, the program contain arguments");
        }


    }
}