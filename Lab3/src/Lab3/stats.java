package Lab3;

import java.util.Arrays;

/**
 * The Stats class stores integer values and performs
 * statistical operations such as finding the minimum,
 * maximum, total, and average.
 *
 * @author Student
 */
public class stats {

    /**
     * Array used to store integer values.
     */
    private int[] numbers;

    /**
     * Keeps track of the number of values currently stored.
     */
    private int count;

    /**
     * Creates a Stats object with a specified storage capacity.
     *
     * @param capacity the maximum number of values that can be stored
     */
    public stats(int capacity) {
        // Prevent creating an array with invalid capacity.
        if (capacity < 0) {
            throw new IllegalArgumentException("Capacity cannot be negative.");
        }

        numbers = new int[capacity];
        count = 0;
    }

    /**
     * Adds a new integer value to the array.
     *
     * @param value the integer value to add
     */
    public void addValue(int value) {
        // Check whether the array has space for another value.
        if (count >= numbers.length) {
            throw new IllegalStateException("The array is full.");
        }

        numbers[count] = value;
        count++;
    }

    /**
     * Returns the number of values currently stored.
     *
     * @return the number of stored values
     */
    public int getCount() {
        return count;
    }

    /**
     * Finds and returns the maximum value.
     *
     * @return the largest stored value
     * @throws IllegalStateException if no values are stored
     */
    public int getMaximum() {
        if (count == 0) {
            throw new IllegalStateException("No values available.");
        }

        int maximum = numbers[0];

        // Compare each value to find the largest number.
        for (int index = 1; index < count; index++) {
            if (numbers[index] > maximum) {
                maximum = numbers[index];
            }
        }

        return maximum;
    }

    /**
     * Finds and returns the minimum value.
     *
     * @return the smallest stored value
     * @throws IllegalStateException if no values are stored
     */
    public int getMinimum() {
        if (count == 0) {
            throw new IllegalStateException("No values available.");
        }

        int minimum = numbers[0];

        // Compare each value to find the smallest number.
        for (int index = 1; index < count; index++) {
            if (numbers[index] < minimum) {
                minimum = numbers[index];
            }
        }

        return minimum;
    }

    /**
     * Calculates the sum of all stored values.
     *
     * @return the total of all stored values
     */
    public int getTotal() {
        int total = 0;

        // Add every stored value to the total.
        for (int index = 0; index < count; index++) {
            total += numbers[index];
        }

        return total;
    }

    /**
     * Calculates the average of all stored values.
     *
     * @return the average value
     * @throws IllegalStateException if no values are stored
     */
    public double getAverage() {
        if (count == 0) {
            throw new IllegalStateException("No values available.");
        }

        int total = getTotal();

        // Divide the total by the number of stored values.
        return total / (double) count;
    }

    /**
     * Returns the stored values as a string.
     *
     * @return a string representation of the stored values
     */
    @Override
    public String toString() {
        // Display only values that have actually been stored.
        return Arrays.toString(Arrays.copyOf(numbers, count));
    }
}