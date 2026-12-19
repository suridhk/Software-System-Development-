package Lab9_AC;

/**
 * Test driver for the NumberChecker and NumberGrid classes.
 */
public class Driver {

    /**
     * Program entry point.
     *
     * @param args command line arguments (not used)
     */
    public static void main(String[] args) {
        NumberChecker numChecker = new NumberChecker();
        int max = numChecker.findMax(new Integer[] {5, 2, 7, 9, 10, 1, 2});
        System.out.println("Max number is " + max);

        NumberGrid grid = new NumberGrid();
        System.out.println("\nGrid of 2:");
        grid.output(2);
        System.out.println("\nGrid of 5:");
        grid.output(5);
    }
}
