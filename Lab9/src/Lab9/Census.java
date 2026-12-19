package Lab9;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/**
 * Maintains a list of people and provides counting and sorting operations.
 */
public class Census {

    /** The people held in this census. */
    private List<Person> people = new ArrayList<Person>();

    /**
     * Adds a person to the census.
     *
     * @param person the person to add
     */
    public void addPerson(Person person) {
        people.add(person);
    }

    /**
     * Removes a person from the census.
     *
     * @param person the person to remove
     * @return true if the person was found and removed, false otherwise
     */
    public boolean removePerson(Person person) {
        return people.remove(person);
    }

    /**
     * Counts all people in the census.
     *
     * @return the total number of people
     */
    public int countPeople() {
        return people.size();
    }

    /**
     * Counts the males in the census.
     *
     * @return the number of males
     */
    public int countMales() {
        int count = 0;
        for (Person p : people) {
            if (p.isMale()) {
                count++;
            }
        }
        return count;
    }

    /**
     * Counts the females in the census.
     *
     * @return the number of females
     */
    public int countFemales() {
        // Everyone who is not male is female
        return countPeople() - countMales();
    }

    /**
     * Sorts the people by age, youngest first.
     */
    public void sortOnAge() {
        Collections.sort(people, new Comparator<Person>() {
            @Override
            public int compare(Person p1, Person p2) {
                return Integer.compare(p1.getAge(), p2.getAge());
            }
        });
    }

    /**
     * Sorts the people by height, shortest first.
     */
    public void sortOnHeight() {
        Collections.sort(people, new Comparator<Person>() {
            @Override
            public int compare(Person p1, Person p2) {
                return Integer.compare(p1.getHeight(), p2.getHeight());
            }
        });
    }

    /**
     * Sorts the people by gender, with males first and then females.
     */
    public void sortOnGender() {
        Collections.sort(people, new Comparator<Person>() {
            @Override
            public int compare(Person p1, Person p2) {
                // Arguments reversed so that true (male) comes before false (female)
                return Boolean.compare(p2.isMale(), p1.isMale());
            }
        });
    }

    /**
     * Returns the details of everyone in the census, one person per line.
     *
     * @return the census details as a String
     */
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (Person p : people) {
            sb.append(p).append("\n");
        }
        return sb.toString();
    }
}