package Lab7;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/**
 * Manages a list of names, allowing names to be added, printed,
 * and removed when they are too long.
 */
public class NameManager {

    /** The maximum allowed length for a name before it is removed. */
    private static final int MAX_NAME_LENGTH = 15;

    /** The list of names being managed. */
    private List<String> names = new ArrayList<String>();

    /**
     * Adds a name to the list.
     *
     * @param name the name to add
     */
    public void addName(String name) {
        names.add(name);
    }

    /**
     * Prints every name in the list to the console, one per line.
     */
    public void printNames() {
        Iterator<String> iterator = names.iterator();
        while (iterator.hasNext()) {
            System.out.println(iterator.next());
        }
        System.out.println("-----");
    }

    /**
     * Removes any names longer than 15 characters.
     * An explicit Iterator is used because removing items from a list
     * while looping over it with a for-each loop would throw a
     * ConcurrentModificationException.
     */
    public void removeLongNames() {
        Iterator<String> iterator = names.iterator();
        while (iterator.hasNext()) {
            String name = iterator.next();
            if (name.length() > MAX_NAME_LENGTH) {
                iterator.remove(); // safe removal of the current element
            }
        }
    }
}