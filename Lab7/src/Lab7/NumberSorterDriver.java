package Lab7;

/**
 * Driver class used to test the NumberSorter class.
 */
public class NumberSorterDriver {

    /**
     * Entry point: runs the sorter on several arrays in both directions.
     *
     * @param args command line arguments (not used)
     */
    public static void main(String[] args) {
        NumberSorter sorter = new NumberSorter();

        int[][] tests = {
            {1, 9, 2, 3, 10, 8, 12, 1, 99, 2, 43, 68, 109, 0},
            {1, 2, 3, 4},
            {4, 3, 2, 1},
            {}   // edge case: empty array
        };

        for (int[] test : tests) {
            sorter.sort(test, true);
            sorter.sort(test, false);
            System.out.println("-----");
        }
    }
}