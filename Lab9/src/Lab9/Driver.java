package Lab9;

/**
 * Test driver for the Person and Census classes.
 */
public class Driver {

    /**
     * Program entry point.
     *
     * @param args command line arguments (not used)
     */
    public static void main(String[] args) {
        Census census = new Census();

        Person p1 = new Person(180, 34, true);
        Person p2 = new Person(165, 28, false);
        Person p3 = new Person(172, 45, true);
        Person p4 = new Person(158, 19, false);
        Person p5 = new Person(190, 52, true);

        census.addPerson(p1);
        census.addPerson(p2);
        census.addPerson(p3);
        census.addPerson(p4);
        census.addPerson(p5);

        System.out.println("--- Original census ---");
        System.out.println(census);
        System.out.println("People: " + census.countPeople()
                + ", Males: " + census.countMales()
                + ", Females: " + census.countFemales());

        // Test removal
        System.out.println("\nRemoving p3: " + census.removePerson(p3));
        System.out.println("Removing p3 again: " + census.removePerson(p3));
        System.out.println("People: " + census.countPeople()
                + ", Males: " + census.countMales()
                + ", Females: " + census.countFemales());

        // Test sorting
        census.sortOnAge();
        System.out.println("\n--- Sorted on age ---");
        System.out.println(census);

        census.sortOnHeight();
        System.out.println("--- Sorted on height ---");
        System.out.println(census);

        census.sortOnGender();
        System.out.println("--- Sorted on gender (males first) ---");
        System.out.println(census);
    }
}
