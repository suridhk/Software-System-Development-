package Lab7;

public class Driver {
    public static void main(String[] args) {
        StudentGradeManager manager = new StudentGradeManager();

        // Add student grades
        manager.addGrade("S101", 85.5f);
        manager.addGrade("S102", 92.0f);
        manager.addGrade("S103", 78.25f);

        // Retrieve a specific student's grade
        System.out.println("Grade for S102: " + manager.getGrade("S102"));
        System.out.println();

        // Print all grades
        manager.printAllGrades();
    }
}