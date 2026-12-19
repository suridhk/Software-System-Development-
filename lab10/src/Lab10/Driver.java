package Lab10;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

/**
 * Demonstrates the Java Streams API using a list of students
 * and some generated streams.
 */
public class Driver {

    /**
     * Program entry point.
     *
     * @param args command line arguments (not used)
     */
    public static void main(String[] args) {
        List<Student> students = new ArrayList<Student>();
        students.add(new Student(1, "JJ. Jognson", 38));
        students.add(new Student(2, "P. Tibbs", 48));
        students.add(new Student(3, "W. Major", 28));
        students.add(new Student(4, "P. Turner", 60));
        students.add(new Student(5, "A. Ball", 20));
        students.add(new Student(6, "B. Smithy", 90));
        students.add(new Student(7, "R. Jules", 71));
        students.add(new Student(8, "T. Verne", 97));

        // ================= Part 1: A Student Stream =================

        // 1.1 Print every student
        System.out.println("--- 1.1 All students ---");
        students.stream().forEach(s -> System.out.println(s));

        // 1.2 Only students with a grade over 70%
        System.out.println("\n--- 1.2 Students with grade over 70 ---");
        students.stream()
                .filter(s -> s.getGrade() > 70)
                .forEach(s -> System.out.println(s));

        // 1.3 Names in uppercase, sorted alphabetically, collected into an array
        System.out.println("\n--- 1.3 Uppercase names, sorted ---");
        Object[] studentArray = students.stream()
                .map(s -> s.getName().toUpperCase())
                .sorted()
                .toArray();
        System.out.println(Arrays.toString(studentArray));

        // 1.4 Average grade using a DoubleStream
        System.out.println("\n--- 1.4 Average grade ---");
        double aveGrade = students.stream()
                .mapToDouble(s -> s.getGrade())
                .average()
                .getAsDouble();
        System.out.println("Average grade: " + aveGrade);

        // ================= Part 2: Generated Streams =================

        // 2.1 Cubes of the numbers 90 to 100 (range() excludes its end value, so use 101)
        System.out.println("\n--- 2.1 Cubes of 90 to 100 ---");
        IntStream.range(90, 101)
                .map(n -> n * n * n)
                .forEach(n -> System.out.println(n));

        // 2.2 Ten random integers, collected into a List
        System.out.println("\n--- 2.2 Ten random integers ---");
        List<Integer> numList = Stream.generate(Math::random)   // infinite stream of doubles from 0.0 to 1.0
                .map(n -> (int) (n * 5 + 1))                     // convert to an integer from 1 to 5
                .limit(10)                                       // stop after 10 values
                .collect(Collectors.toList());
        for (int next : numList)
            System.out.println("Next value is : " + next);

        // 2.3 Remove duplicates with distinct()
        System.out.println("\n--- 2.3 Ten random integers, duplicates removed ---");
        List<Integer> uniqueList = Stream.generate(Math::random)
                .map(n -> (int) (n * 5 + 1))
                .limit(10)
                .distinct()      // placed AFTER limit(): see note in the explanation
                .collect(Collectors.toList());
        for (int next : uniqueList)
            System.out.println("Next value is : " + next);
    }
}