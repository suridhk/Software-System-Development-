package Lab10;

/**
 * A student class for storing overall grades.
 */
public class Student {

    /**
     * The student ID
     */
    private int id;

    /**
     * The student's name
     */
    private String name;

    /**
     * The student's overall grade.
     */
    private float grade;

    /**
     * @return the student ID
     */
    public int getID() {
        return id;
    }

    /**
     * @return the student's name
     */
    public String getName() {
        return name;
    }

    /**
     * @return the student's overall grade.
     */
    public float getGrade() {
        return grade;
    }

    public String toString() {
        return id + " Name : '" + name + "' Grade: " + grade;
    }

    /**
     * Constructor
     * @param id the student ID
     * @param name the student's name
     * @param grade the student's overall grade
     */
    public Student(int id, String name, float grade) {
        this.id = id;
        this.name = name;
        this.grade = grade;
    }
}