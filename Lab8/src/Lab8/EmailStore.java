package Lab8;

import java.util.HashSet;
import java.util.Set;

/**
 * Stores a collection of unique email addresses.
 * A Set is used so that duplicates are automatically rejected.
 */
public class EmailStore {

    /**
     * The underlying set holding each unique email address.
     */
    private final Set<String> emailAddresses = new HashSet<String>();

    /**
     * Adds an email address to the store.
     *
     * @param email the email address to add
     * @return true if the email was added, false if it was a duplicate
     */
    public boolean addEmail(String email) {
        // Set.add() returns false if the element is already present
        return emailAddresses.add(email);
    }

    /**
     * Checks whether an email address is already stored.
     *
     * @param email the email address to look for
     * @return true if the email is in the store, false otherwise
     */
    public boolean hasEmail(String email) {
        return emailAddresses.contains(email);
    }

    /**
     * Displays every stored email address to the console, one per line.
     */
    public void displayEmails() {
        // Iterate over the set using a for-each loop
        for (String email : emailAddresses) {
            System.out.println(email);
        }
    }
}