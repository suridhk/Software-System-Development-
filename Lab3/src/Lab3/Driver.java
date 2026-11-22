package Lab3;

import java.util.Random;

/**
 * The Driver class tests the functionality of the Stats class.
 *
 * @author Student
 */
public class Driver {

    /**
     * Main method that executes the program.
     *
     * @param args command-line arguments
     */
    public static void main(String[] args) {
        // Define the number of random values to generate.
        final int VALUES = 10;

        // Create a Stats object with capacity for 10 values.
        stats stats = new stats(VALUES);

        // Create a Random object to generate random numbers.
        Random random = new Random();

        // Generate and store 10 random numbers.
        for (int index = 0; index < VALUES; index++) {
            stats.addValue(random.nextInt(100));
        }

        // Display all stored numbers.
        System.out.println("Numbers stored: ");
        System.out.println(stats);

        // Display statistical calculations.
        System.out.println("Average = " + stats.getAverage());
        System.out.println("Count = " + stats.getCount());
        System.out.println("Total = " + stats.getTotal());
        System.out.println("Minimum value = " + stats.getMinimum());
        System.out.println("Maximum value = " + stats.getMaximum());
    }
}