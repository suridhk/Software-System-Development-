package Lab4;
/**
 * The ArrayProcessor class provides methods
 * for processing arrays.
 *
 * @author Student
 */
public class ArrayProcessor {

    /**
     * Calculates the length of an array by accessing
     * its elements until an exception occurs.
     *
     * @param a the array whose length is required
     * @return the number of elements in the array
     */
    public int getArrayLength(Object[] a) {

        int count = 0;

        // Continue accessing elements until the array ends.
        while (true) {

            try {

                Object element = a[count];

                // Increase count after successfully accessing an element.
                count++;

            } catch (ArrayIndexOutOfBoundsException e) {

                // Stop when the array index goes out of bounds.
                break;
            }
        }

        return count;
    }
}
