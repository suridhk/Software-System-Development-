package Lab4;

/**
 * The Menu class displays selected menu options
 * and checks whether the selected option is valid.
 *
 * @author Student
 */
public class Menu {

    /**
     * Displays a selected menu option.
     *
     * @param opt the menu option selected
     * @throws InvalidOptionException if the option is not between 1 and 3
     */
    public void displayMenuOption(int opt)
            throws InvalidOptionException {

        // Check whether the selected option is valid.
        if (opt < 1 || opt > 3) {

            // Throw a custom exception for an invalid option.
            throw new InvalidOptionException(
                "Invalid option " + opt + ". Please select between 1 and 3."
            );
        }

        // Display the selected valid option.
        System.out.println("Menu option " + opt + " selected");
    }
}
	