package Lab7;

import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;
public class StudentGradeManager {
	private Map<String, Float> moduleMarks= new HashMap<String, Float>();
	void addGrade(String studentID, float grade) {
		moduleMarks.put(studentID, grade);
	}
	float getGrade(String studentID) {
		return moduleMarks.get(studentID);
	}
	void printAllGrades() {
		System.out.println("The student grades are as follows-");
		
		for (Entry<String, Float> entry: moduleMarks.entrySet()) {
			String studentID = entry.getKey();
			float grade = entry.getValue();
			
			System.out.println(studentID + " : " +grade);
		}
	}
}         	