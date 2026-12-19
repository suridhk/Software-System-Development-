package Lab9;

/**
 * Represents a person with a height, an age and a gender.
 */
public class Person {

    /** The person's height in centimetres. */
    private int height;

    /** The person's age in years. */
    private int age;

    /** The person's gender: true for male, false for female. */
    private boolean male;

    /**
     * Creates a new Person.
     *
     * @param height the height in cm
     * @param age    the age in years
     * @param male   true if male, false if female
     */
    public Person(int height, int age, boolean male) {
        this.height = height;
        this.age = age;
        this.male = male;
    }

    /**
     * @return the height in cm
     */
    public int getHeight() {
        return height;
    }

    /**
     * @param height the new height in cm
     */
    public void setHeight(int height) {
        this.height = height;
    }

    /**
     * @return the age in years
     */
    public int getAge() {
        return age;
    }

    /**
     * @param age the new age in years
     */
    public void setAge(int age) {
        this.age = age;
    }

    /**
     * @return true if the person is male, false if female
     */
    public boolean isMale() {
        return male;
    }

    /**
     * @param male true if male, false if female
     */
    public void setMale(boolean male) {
        this.male = male;
    }

    /**
     * Returns a readable description of the person.
     *
     * @return the person's details as a String
     */
    @Override
    public String toString() {
        return "Person [height=" + height + "cm, age=" + age
                + ", gender=" + (male ? "Male" : "Female") + "]";
    }
}