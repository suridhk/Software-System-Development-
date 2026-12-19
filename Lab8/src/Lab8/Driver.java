package Lab8;

/**
 * Test driver for the EmailStore and WordCounter classes.
 */
public class Driver {

    /**
     * Program entry point. Exercises EmailStore and then WordCounter.
     *
     * @param args command line arguments (not used)
     */
    public static void main(String[] args) {
        // ---------- Part 1: EmailStore ----------
        EmailStore store = new EmailStore();

        System.out.println("Adding alice@example.com: " + store.addEmail("alice@example.com")); // true
        System.out.println("Adding bob@example.com: " + store.addEmail("bob@example.com"));     // true
        System.out.println("Adding alice@example.com again: " + store.addEmail("alice@example.com")); // false (duplicate)
        System.out.println("Adding bob@example.com again: " + store.addEmail("bob@example.com"));     // false (duplicate)

        System.out.println("Has bob@example.com? " + store.hasEmail("bob@example.com"));       // true
        System.out.println("Has carol@example.com? " + store.hasEmail("carol@example.com"));   // false

        System.out.println("Stored emails:");
        store.displayEmails();

        // ---------- Part 2: WordCounter ----------
        System.out.println();
        WordCounter wc = new WordCounter();
        wc.addSentence("This sentence has the word has in it twice");
        wc.outputResults();
    }
}