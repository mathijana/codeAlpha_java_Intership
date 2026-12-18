import java.util.ArrayList;
import java.util.Scanner;

class Student {
    String name;
    int marks;

    Student(String name, int marks) {
        this.name = name;
        this.marks = marks;
    }
}

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<Student> students = new ArrayList<>();

        System.out.println("================================");
        System.out.println("     STUDENT GRADE TRACKER");
        System.out.println("================================");

        System.out.print("Enter number of students: ");
        int n = sc.nextInt();
        sc.nextLine();

        // Input student details

        for (int i = 0; i < n; i++) {

            System.out.println("\nStudent " + (i + 1));

            System.out.print("Enter student name: ");
            String name = sc.nextLine();

            System.out.print("Enter marks (0-100): ");
            int marks = sc.nextInt();
            sc.nextLine();

            if (marks < 0 || marks > 100) {
                System.out.println("Invalid marks! Enter again.");

                i--;
                continue;
            }

            students.add(new Student(name, marks));
        }

        // Calculate total marks

        int total = 0;
        int highest = -1;
        int lowest = 101;

        String topper = "";
        String lowestStudent = "";

        for (Student s : students) {

            total += s.marks;

            if (s.marks > highest) {
                highest = s.marks;
                topper = s.name;
            }

            if (s.marks < lowest) {
                lowest = s.marks;
                lowestStudent = s.name;
            }
        }

        double average = (double) total / students.size();

        // Display student report

        System.out.println("\n================================");
        System.out.println("       STUDENT REPORT");
        System.out.println("================================");

        System.out.println("Name\t\tMarks");

        for (Student s : students) {
            System.out.println(s.name + "\t\t" + s.marks);
        }

        System.out.println("\n================================");
        System.out.println("       PERFORMANCE SUMMARY");
        System.out.println("================================");

        System.out.println("Total Students: " + students.size());

        System.out.println("Average Marks: " + average);

        System.out.println("Highest Marks: " + highest);
        System.out.println("Topper: " + topper);

        System.out.println("Lowest Marks: " + lowest);
        System.out.println("Lowest Student: " + lowestStudent);

        System.out.println("================================");

        sc.close();
    }
}