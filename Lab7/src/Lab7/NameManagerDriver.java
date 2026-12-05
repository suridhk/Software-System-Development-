package Lab7;

/**
 * Driver class used to test the NameManager class.
 */
public class NameManagerDriver {

    /**
     * Entry point: adds some names, prints them, removes the long
     * ones, then prints again.
     *
     * @param args command line arguments (not used)
     */
    public static void main(String[] args) {
        NameManager manager = new NameManager();
        manager.addName("M.Mickleson");
        manager.addName("Johnua Taylor Biggs");
        manager.addName("P.Smith");
        manager.addName("Peter Jonathan Smythton");
        manager.addName("P.Thompson");

        manager.printNames();       // should print all names
        manager.removeLongNames();
        manager.printNames();       // should now have longer names removed
    }
}