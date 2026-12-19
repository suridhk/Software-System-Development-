package Lab9_AC;

/**
 * Provides methods for checking arrays of numbers.
 */
public class NumberChecker {

    /**
     * Finds the largest number in the given array.
     * <p>
     * Complexity: the loop visits each of the n elements once, making one
     * comparison per element, so the growth function is roughly
     * f(n) = n + c (a constant amount of setup plus one step per element).
     * The order of the algorithm is O(n), i.e. linear time.
     *
     * @param numbers the array to search (must not be null or empty)
     * @return the largest value in the array
     * @throws IllegalArgumentException if the array is null or empty
     */
    public int findMax(Integer[] numbers) {
        if (numbers == null || numbers.length == 0) {
            throw new IllegalArgumentException("Array must contain at least one number");
        }

        int max = numbers[0];             // constant time
        for (int i = 1; i < numbers.length; i++) {   // runs n - 1 times
            if (numbers[i] > max) {       // one comparison per iteration
                max = numbers[i];
            }
        }
        return max;
    }
}


