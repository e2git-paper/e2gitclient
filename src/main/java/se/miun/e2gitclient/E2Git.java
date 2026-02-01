package se.miun.e2gitclient;

import se.miun.e2gitclient.menu.MainMenu;
import se.miun.e2gitclient.menu.MenuTerminal;
import se.miun.e2gitclient.logger.E2GitLogger;
import se.miun.e2gitclient.support.MenuItems;

import org.jline.reader.UserInterruptException;

import java.util.logging.Logger;

/**
 * The {@code E2Git} class is the entry point for the E2Git Client application.
 * It initializes and runs the main menu, handles user input, and manages the flow of the program.
 * @author Leif Rogell
 */
public final class E2Git {

    private static final Logger LOGGER = E2GitLogger.getLogger(E2Git.class);

    /**
     * Private constructor to prevent instantiation.
     */
    private E2Git() { }

    /**
     * The main method that starts the E2Git Client, initializes the main menu,
     * and handles user input for navigating through the menu options.
     * @param args Command-line arguments (not used in this implementation).
     */
    public static void main(final String[] args) {

        LOGGER.info("Starting E2it Client...");

        try {
            MainMenu.INSTANCE.displayHeader();
            MainMenu.INSTANCE.displayStatus();

            while (true) {
                MainMenu.INSTANCE.displayMenu();

                String choice = null;
                try {
                    choice = MenuTerminal.INSTANCE.getLineReader().readLine();
                } catch (UserInterruptException e) {
                    MainMenu.INSTANCE.performAction(MenuItems.CHOICE_E);
                }

                MainMenu.INSTANCE.performAction(choice);
            }
        } catch (Exception e) {
            LOGGER.severe(e.getMessage());
        }
    }
}
