package Lab4;


/**
 * The Driver class tests the ArrayProcessor and Menu classes.
 *
 * @author Student
 */
public class Driver {

    /**
     * Main method to execute both exercises.
     *
     * @param args command-line arguments
     */
    public static void main(String[] args) {

        // --------------------------------
        // Exercise 1: ArrayProcessor
        // --------------------------------

        // Create an ArrayProcessor object.
        ArrayProcessor ap = new ArrayProcessor();

        // Create an array of three strings.
        String[] names = {"one", "two", "three"};

        // Calculate and display the array length.
        int len = ap.getArrayLength(names);

        System.out.println("Array length is " + len);


        // --------------------------------
        // Exercise 2: Menu
        // --------------------------------

        // Create a Menu object.
        Menu menu = new Menu();

        // Test valid and invalid menu options.
        int[] options = {1, 2, 3, 4, 0};

        for (int option : options) {

            try {

                // Attempt to display the selected menu option.
                menu.displayMenuOption(option);

            } catch (InvalidOptionException e) {

                // Display the custom exception message.
                System.out.println(e.getMessage());
            }
        }
    }
}

