import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public class Grades {

    public static void main(String[] args) {

        Map<String, Double> students = new HashMap<>();

        students.put("Alice", 3.8);
        students.put("Bob", 3.5);
        students.put("Charlie", 3.9);
        students.put("David", 3.2);
        students.put("Emma", 3.9);

        double maxGpa = Collections.max(students.values());

        System.out.println("Highest GPA: " + maxGpa);
        System.out.println("Student(s) with highest GPA:");

        for (Map.Entry<String, Double> entry : students.entrySet()) {
            if (entry.getValue() == maxGpa) {
                System.out.println(entry.getKey());
            }
        }

        double sum = 0;
        for (double gpa : students.values()) {
            sum += gpa;
        }

        double average = sum / students.size();
        System.out.println("Average GPA: " + average);

        int countBelowAverage = 0;
        for (double gpa : students.values()) {
            if (gpa < average) {
                countBelowAverage++;
            }
        }

        System.out.println("Number of students below average: " + countBelowAverage);
    }
} 
