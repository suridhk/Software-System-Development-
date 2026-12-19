package Lab9_AC;

/**
 * Displays a grid of numbers.
 */
public class NumberGrid {

    /**
     * Outputs a square grid with 'range' rows and 'range' columns, where
     * every value in a row is that row's number.
     * <p>
     * Complexity: the outer loop runs n times and, for each pass, the inner
     * loop also runs n times, so the print statement executes n * n times
     * (plus n line breaks). The growth function is f(n) = n^2 + n, whose
     * dominant term gives an order of O(n^2), i.e. quadratic time.
     *
     * @param range the number of rows and columns
     */
    public void output(int range) {
        for (int row = 1; row <= range; row++) {          // n iterations
            for (int col = 1; col <= range; col++) {      // n iterations each
                System.out.print(row);
                if (col < range) {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }
}
