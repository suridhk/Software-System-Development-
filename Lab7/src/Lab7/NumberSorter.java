package Lab7;

import java.util.Stack;

/**
 * Sorts numbers using two stacks (a simple but inefficient algorithm).
 */
public class NumberSorter {

    /**
     * Sorts the given numbers using two stacks and prints the result.
     *
     * @param numbers   the numbers to sort
     * @param ascending true to sort smallest-to-largest,
     *                  false to sort largest-to-smallest
     */
    public void sort(int[] numbers, boolean ascending) {
        // The source stack, from which the numbers are popped
        Stack<Integer> srcStack = new Stack<Integer>();
        // The dest stack, to which the numbers are pushed
        Stack<Integer> destStack = new Stack<Integer>();

        // Add the initial array of numbers to the source stack.
        for (int number : numbers)
            srcStack.push(number);

        // Outer loop: keep going until every number has been moved
        while (srcStack.size() > 0) {
            int next = srcStack.pop();

            // Inner loop: move items from dest back to src while they are
            // in the wrong place relative to 'next'. For ascending order the
            // top of dest must be <= next; for descending it must be >= next.
            while (destStack.size() > 0 && shouldMoveBack(destStack.peek(), next, ascending)) {
                srcStack.push(destStack.pop());
            }

            destStack.push(next);
        }

        // destStack is now ordered from bottom to top in the requested order,
        // so iterating over it (bottom to top) prints in that order.
        System.out.print(ascending ? "Ascending:  " : "Descending: ");
        for (int number : destStack)
            System.out.print(number + " ");
        System.out.println();
    }

    /**
     * Convenience version of sort that sorts in ascending order.
     *
     * @param numbers the numbers to sort
     */
    public void sort(int[] numbers) {
        sort(numbers, true);
    }

    /**
     * Decides whether the top item of the dest stack must be moved back to
     * the source stack so that 'next' can be placed beneath it.
     *
     * @param top       the item currently on top of the dest stack
     * @param next      the item about to be placed
     * @param ascending the requested sort direction
     * @return true if 'top' should be moved back
     */
    private boolean shouldMoveBack(int top, int next, boolean ascending) {
        return ascending ? top > next : top < next;
    }
}